// Mock fetch for testing
global.fetch = jest.fn();

const { UserApiClient, UserManager } = require('../user-api');

describe('UserApiClient', () => {
    let apiClient;

    beforeEach(() => {
        apiClient = new UserApiClient('http://localhost:8080/api');
        fetch.mockClear();
    });

    afterEach(() => {
        jest.resetAllMocks();
    });

    describe('getAllUsers', () => {
        it('should fetch all users successfully', async () => {
            const mockUsers = [
                { id: 1, username: 'john', email: 'john@example.com' },
                { id: 2, username: 'jane', email: 'jane@example.com' }
            ];

            const mockResponse = {
                success: true,
                data: mockUsers,
                message: 'Success',
                status: 200
            };

            fetch.mockResolvedValueOnce({
                ok: true,
                json: async () => mockResponse
            });

            const result = await apiClient.getAllUsers();

            expect(fetch).toHaveBeenCalledWith(
                'http://localhost:8080/api/users',
                expect.objectContaining({
                    method: 'GET',
                    headers: expect.objectContaining({
                        'Content-Type': 'application/json'
                    })
                })
            );

            expect(result).toEqual(mockResponse);
        });

        it('should handle API errors', async () => {
            fetch.mockResolvedValueOnce({
                ok: false,
                status: 500,
                statusText: 'Internal Server Error'
            });

            await expect(apiClient.getAllUsers()).rejects.toThrow('HTTP 500: Internal Server Error');
        });

        it('should handle network errors', async () => {
            fetch.mockRejectedValueOnce(new Error('Network error'));

            await expect(apiClient.getAllUsers()).rejects.toThrow('Network error');
        });
    });

    describe('createUser', () => {
        it('should create a user successfully', async () => {
            const userData = {
                username: 'newuser',
                email: 'newuser@example.com',
                firstName: 'New',
                lastName: 'User'
            };

            const mockResponse = {
                success: true,
                data: { id: 3, ...userData },
                message: 'User created',
                status: 201
            };

            fetch.mockResolvedValueOnce({
                ok: true,
                json: async () => mockResponse
            });

            const result = await apiClient.createUser(userData);

            expect(fetch).toHaveBeenCalledWith(
                'http://localhost:8080/api/users',
                expect.objectContaining({
                    method: 'POST',
                    headers: expect.objectContaining({
                        'Content-Type': 'application/json'
                    }),
                    body: JSON.stringify(userData)
                })
            );

            expect(result).toEqual(mockResponse);
        });
    });

    describe('searchUsers', () => {
        it('should search users with proper encoding', async () => {
            const query = 'john doe';
            const mockResponse = {
                success: true,
                data: [{ id: 1, username: 'john_doe' }],
                message: 'Search completed',
                status: 200
            };

            fetch.mockResolvedValueOnce({
                ok: true,
                json: async () => mockResponse
            });

            const result = await apiClient.searchUsers(query);

            expect(fetch).toHaveBeenCalledWith(
                'http://localhost:8080/api/users/search?q=john%20doe',
                expect.any(Object)
            );

            expect(result).toEqual(mockResponse);
        });
    });
});

describe('UserManager', () => {
    let userManager;
    let mockApiClient;

    beforeEach(() => {
        userManager = new UserManager();
        
        // Mock the API client
        mockApiClient = {
            getAllUsers: jest.fn(),
            createUser: jest.fn(),
            updateUser: jest.fn(),
            deleteUser: jest.fn(),
            searchUsers: jest.fn()
        };
        
        userManager.api = mockApiClient;
        
        // Mock DOM methods
        global.document = {
            getElementById: jest.fn(() => ({
                innerHTML: '',
                style: { display: 'none' }
            })),
            createElement: jest.fn(() => ({
                className: '',
                textContent: ''
            })),
            body: {
                appendChild: jest.fn(),
                removeChild: jest.fn()
            }
        };
        
        global.confirm = jest.fn(() => true);
    });

    describe('loadUsers', () => {
        it('should load users successfully', async () => {
            const mockUsers = [
                { id: 1, username: 'john', email: 'john@example.com' },
                { id: 2, username: 'jane', email: 'jane@example.com' }
            ];

            mockApiClient.getAllUsers.mockResolvedValueOnce({
                success: true,
                data: mockUsers
            });

            await userManager.loadUsers();

            expect(mockApiClient.getAllUsers).toHaveBeenCalled();
            expect(userManager.users).toEqual(mockUsers);
            expect(userManager.loading).toBe(false);
        });

        it('should handle loading errors', async () => {
            mockApiClient.getAllUsers.mockRejectedValueOnce(new Error('API Error'));

            await userManager.loadUsers();

            expect(userManager.loading).toBe(false);
        });
    });

    describe('createUser', () => {
        it('should create user and update local state', async () => {
            const userData = {
                username: 'newuser',
                email: 'newuser@example.com',
                firstName: 'New',
                lastName: 'User'
            };

            const newUser = { id: 3, ...userData };

            mockApiClient.createUser.mockResolvedValueOnce({
                success: true,
                data: newUser
            });

            const result = await userManager.createUser(userData);

            expect(mockApiClient.createUser).toHaveBeenCalledWith(userData);
            expect(userManager.users).toContain(newUser);
            expect(result).toEqual(newUser);
        });

        it('should handle creation errors', async () => {
            const userData = { username: 'test' };

            mockApiClient.createUser.mockResolvedValueOnce({
                success: false,
                message: 'Validation error'
            });

            const result = await userManager.createUser(userData);

            expect(result).toBeNull();
        });
    });

    describe('deleteUser', () => {
        beforeEach(() => {
            userManager.users = [
                { id: 1, username: 'john' },
                { id: 2, username: 'jane' }
            ];
        });

        it('should delete user and update local state', async () => {
            mockApiClient.deleteUser.mockResolvedValueOnce({
                success: true
            });

            const result = await userManager.deleteUser(1);

            expect(mockApiClient.deleteUser).toHaveBeenCalledWith(1);
            expect(userManager.users).toHaveLength(1);
            expect(userManager.users[0].id).toBe(2);
            expect(result).toBe(true);
        });

        it('should not delete if user cancels confirmation', async () => {
            global.confirm.mockReturnValueOnce(false);

            const result = await userManager.deleteUser(1);

            expect(mockApiClient.deleteUser).not.toHaveBeenCalled();
            expect(userManager.users).toHaveLength(2);
            expect(result).toBe(false);
        });
    });

    describe('searchUsers', () => {
        it('should search users and update state', async () => {
            const searchResults = [{ id: 1, username: 'john' }];

            mockApiClient.searchUsers.mockResolvedValueOnce({
                success: true,
                data: searchResults
            });

            await userManager.searchUsers('john');

            expect(mockApiClient.searchUsers).toHaveBeenCalledWith('john');
            expect(userManager.users).toEqual(searchResults);
        });

        it('should load all users when search query is empty', async () => {
            const allUsers = [
                { id: 1, username: 'john' },
                { id: 2, username: 'jane' }
            ];

            mockApiClient.getAllUsers.mockResolvedValueOnce({
                success: true,
                data: allUsers
            });

            await userManager.searchUsers('   ');

            expect(mockApiClient.getAllUsers).toHaveBeenCalled();
            expect(mockApiClient.searchUsers).not.toHaveBeenCalled();
        });
    });
});

describe('Integration Tests', () => {
    it('should demonstrate complete user workflow', async () => {
        const userManager = new UserManager();
        
        // Mock successful API responses
        userManager.api = {
            getAllUsers: jest.fn().mockResolvedValue({
                success: true,
                data: []
            }),
            createUser: jest.fn().mockResolvedValue({
                success: true,
                data: { id: 1, username: 'testuser', email: 'test@example.com' }
            }),
            updateUser: jest.fn().mockResolvedValue({
                success: true,
                data: { id: 1, username: 'updateduser', email: 'updated@example.com' }
            }),
            deleteUser: jest.fn().mockResolvedValue({
                success: true
            })
        };

        // Mock DOM
        global.document = {
            getElementById: jest.fn(() => ({ innerHTML: '' }))
        };
        global.confirm = jest.fn(() => true);

        // Load initial users
        await userManager.loadUsers();
        expect(userManager.users).toHaveLength(0);

        // Create a user
        const newUser = await userManager.createUser({
            username: 'testuser',
            email: 'test@example.com',
            firstName: 'Test',
            lastName: 'User'
        });
        expect(newUser).toBeTruthy();
        expect(userManager.users).toHaveLength(1);

        // Update the user
        const updatedUser = await userManager.updateUser(1, {
            username: 'updateduser',
            email: 'updated@example.com',
            firstName: 'Updated',
            lastName: 'User'
        });
        expect(updatedUser).toBeTruthy();
        expect(userManager.users[0].username).toBe('updateduser');

        // Delete the user
        const deleted = await userManager.deleteUser(1);
        expect(deleted).toBe(true);
        expect(userManager.users).toHaveLength(0);
    });
}); 