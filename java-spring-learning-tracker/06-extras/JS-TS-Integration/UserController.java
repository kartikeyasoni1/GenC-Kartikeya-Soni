import java.util.*;

class User {
    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private Date createdAt;
    
    public User() {}
    
    public User(Long id, String username, String email, String firstName, String lastName) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.createdAt = new Date();
    }
    
    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    
    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}

class CreateUserRequest {
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    
    public CreateUserRequest() {}
    
    public CreateUserRequest(String username, String email, String firstName, String lastName) {
        this.username = username;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    // Getters and setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
}

class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private int status;
    
    public ApiResponse(boolean success, String message, T data, int status) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.status = status;
    }
    
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "Success", data, 200);
    }
    
    public static <T> ApiResponse<T> error(String message, int status) {
        return new ApiResponse<>(false, message, null, status);
    }
    
    // Getters and setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
    
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
}

class UserService {
    private Map<Long, User> users = new HashMap<>();
    private Long nextId = 1L;
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
    
    public User getUserById(Long id) {
        return users.get(id);
    }
    
    public User createUser(CreateUserRequest request) {
        User user = new User(nextId++, request.getUsername(), request.getEmail(), 
                           request.getFirstName(), request.getLastName());
        users.put(user.getId(), user);
        return user;
    }
    
    public User updateUser(Long id, CreateUserRequest request) {
        User user = users.get(id);
        if (user != null) {
            user.setUsername(request.getUsername());
            user.setEmail(request.getEmail());
            user.setFirstName(request.getFirstName());
            user.setLastName(request.getLastName());
        }
        return user;
    }
    
    public boolean deleteUser(Long id) {
        return users.remove(id) != null;
    }
    
    public List<User> searchUsers(String query) {
        return users.values().stream()
            .filter(user -> user.getUsername().toLowerCase().contains(query.toLowerCase()) ||
                          user.getEmail().toLowerCase().contains(query.toLowerCase()) ||
                          user.getFirstName().toLowerCase().contains(query.toLowerCase()) ||
                          user.getLastName().toLowerCase().contains(query.toLowerCase()))
            .collect(java.util.stream.Collectors.toList());
    }
}

public class UserController {
    private UserService userService = new UserService();
    
    public ApiResponse<List<User>> getAllUsers() {
        try {
            List<User> users = userService.getAllUsers();
            return ApiResponse.success(users);
        } catch (Exception e) {
            return ApiResponse.error("Failed to fetch users", 500);
        }
    }
    
    public ApiResponse<User> getUserById(Long id) {
        try {
            User user = userService.getUserById(id);
            if (user != null) {
                return ApiResponse.success(user);
            } else {
                return ApiResponse.error("User not found", 404);
            }
        } catch (Exception e) {
            return ApiResponse.error("Failed to fetch user", 500);
        }
    }
    
    public ApiResponse<User> createUser(CreateUserRequest request) {
        try {
            if (request.getUsername() == null || request.getUsername().isEmpty()) {
                return ApiResponse.error("Username is required", 400);
            }
            if (request.getEmail() == null || request.getEmail().isEmpty()) {
                return ApiResponse.error("Email is required", 400);
            }
            
            User user = userService.createUser(request);
            return ApiResponse.success(user);
        } catch (Exception e) {
            return ApiResponse.error("Failed to create user", 500);
        }
    }
    
    public ApiResponse<User> updateUser(Long id, CreateUserRequest request) {
        try {
            User user = userService.updateUser(id, request);
            if (user != null) {
                return ApiResponse.success(user);
            } else {
                return ApiResponse.error("User not found", 404);
            }
        } catch (Exception e) {
            return ApiResponse.error("Failed to update user", 500);
        }
    }
    
    public ApiResponse<Void> deleteUser(Long id) {
        try {
            boolean deleted = userService.deleteUser(id);
            if (deleted) {
                return ApiResponse.success(null);
            } else {
                return ApiResponse.error("User not found", 404);
            }
        } catch (Exception e) {
            return ApiResponse.error("Failed to delete user", 500);
        }
    }
    
    public ApiResponse<List<User>> searchUsers(String query) {
        try {
            if (query == null || query.trim().isEmpty()) {
                return ApiResponse.error("Search query is required", 400);
            }
            
            List<User> users = userService.searchUsers(query);
            return ApiResponse.success(users);
        } catch (Exception e) {
            return ApiResponse.error("Failed to search users", 500);
        }
    }
    
    // Simulate REST endpoints for demonstration
    public static void main(String[] args) {
        UserController controller = new UserController();
        
        System.out.println("=== Spring Boot REST API for JS/TS Frontend ===");
        
        // Create users
        CreateUserRequest user1 = new CreateUserRequest("john_doe", "john@example.com", "John", "Doe");
        CreateUserRequest user2 = new CreateUserRequest("jane_smith", "jane@example.com", "Jane", "Smith");
        
        System.out.println("Creating users...");
        ApiResponse<User> createResponse1 = controller.createUser(user1);
        ApiResponse<User> createResponse2 = controller.createUser(user2);
        
        System.out.println("User 1 created: " + createResponse1.isSuccess());
        System.out.println("User 2 created: " + createResponse2.isSuccess());
        
        // Get all users
        System.out.println("\nFetching all users...");
        ApiResponse<List<User>> allUsersResponse = controller.getAllUsers();
        System.out.println("Users count: " + allUsersResponse.getData().size());
        
        // Get user by ID
        System.out.println("\nFetching user by ID...");
        ApiResponse<User> userResponse = controller.getUserById(1L);
        if (userResponse.isSuccess()) {
            User user = userResponse.getData();
            System.out.println("Found user: " + user.getUsername() + " (" + user.getEmail() + ")");
        }
        
        // Search users
        System.out.println("\nSearching users...");
        ApiResponse<List<User>> searchResponse = controller.searchUsers("jane");
        System.out.println("Search results: " + searchResponse.getData().size());
        
        // Update user
        System.out.println("\nUpdating user...");
        CreateUserRequest updateRequest = new CreateUserRequest("jane_doe", "jane.doe@example.com", "Jane", "Doe");
        ApiResponse<User> updateResponse = controller.updateUser(2L, updateRequest);
        System.out.println("User updated: " + updateResponse.isSuccess());
        
        // Delete user
        System.out.println("\nDeleting user...");
        ApiResponse<Void> deleteResponse = controller.deleteUser(1L);
        System.out.println("User deleted: " + deleteResponse.isSuccess());
        
        // Final count
        ApiResponse<List<User>> finalResponse = controller.getAllUsers();
        System.out.println("Final users count: " + finalResponse.getData().size());
    }
} 