import java.util.*;
import java.lang.annotation.*;
import java.lang.reflect.*;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@interface Inject {
}

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@interface Component {
    String value() default "";
}

interface Repository<T> {
    void save(T entity);
    T findById(Long id);
    List<T> findAll();
    void delete(Long id);
}

class User {
    private Long id;
    private String username;
    private String email;
    
    public User() {}
    
    public User(Long id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    @Override
    public String toString() {
        return String.format("User{id=%d, username='%s', email='%s'}", id, username, email);
    }
}

@Component("userRepository")
class UserRepository implements Repository<User> {
    private Map<Long, User> users = new HashMap<>();
    private Long nextId = 1L;
    
    @Override
    public void save(User user) {
        if (user.getId() == null) {
            user.setId(nextId++);
        }
        users.put(user.getId(), user);
        System.out.println("User saved: " + user);
    }
    
    @Override
    public User findById(Long id) {
        User user = users.get(id);
        System.out.println("User found: " + user);
        return user;
    }
    
    @Override
    public List<User> findAll() {
        List<User> allUsers = new ArrayList<>(users.values());
        System.out.println("Found " + allUsers.size() + " users");
        return allUsers;
    }
    
    @Override
    public void delete(Long id) {
        User removed = users.remove(id);
        System.out.println("User deleted: " + removed);
    }
}

interface NotificationService {
    void sendNotification(String message, String recipient);
}

@Component("emailNotification")
class EmailNotificationService implements NotificationService {
    @Override
    public void sendNotification(String message, String recipient) {
        System.out.println("Email notification sent to " + recipient + ": " + message);
    }
}

@Component("userService")
class UserService {
    @Inject
    private Repository<User> userRepository;
    
    @Inject
    private NotificationService notificationService;
    
    public UserService() {}
    
    public UserService(Repository<User> userRepository, NotificationService notificationService) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }
    
    public void setUserRepository(Repository<User> userRepository) {
        this.userRepository = userRepository;
    }
    
    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    
    public User createUser(String username, String email) {
        User user = new User(null, username, email);
        userRepository.save(user);
        notificationService.sendNotification("Welcome to our platform!", email);
        return user;
    }
    
    public User getUserById(Long id) {
        return userRepository.findById(id);
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public void deleteUser(Long id) {
        User user = userRepository.findById(id);
        if (user != null) {
            userRepository.delete(id);
            notificationService.sendNotification("Account deleted", user.getEmail());
        }
    }
}

class SimpleDIContainer {
    private Map<String, Object> beans = new HashMap<>();
    private Map<Class<?>, String> typeToName = new HashMap<>();
    
    public void registerBean(String name, Object bean) {
        beans.put(name, bean);
        typeToName.put(bean.getClass(), name);
        
        for (Class<?> interfaceType : bean.getClass().getInterfaces()) {
            typeToName.put(interfaceType, name);
        }
    }
    
    public void scanAndRegister(String packageName) {
        try {
            Class<?>[] classes = {
                UserRepository.class,
                EmailNotificationService.class,
                UserService.class
            };
            
            for (Class<?> clazz : classes) {
                if (clazz.isAnnotationPresent(Component.class)) {
                    Component component = clazz.getAnnotation(Component.class);
                    String beanName = component.value().isEmpty() ? 
                        clazz.getSimpleName().toLowerCase() : component.value();
                    
                    Object instance = clazz.getDeclaredConstructor().newInstance();
                    registerBean(beanName, instance);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to scan components", e);
        }
    }
    
    public void injectDependencies() {
        for (Object bean : beans.values()) {
            Field[] fields = bean.getClass().getDeclaredFields();
            for (Field field : fields) {
                if (field.isAnnotationPresent(Inject.class)) {
                    try {
                        field.setAccessible(true);
                        String dependencyName = typeToName.get(field.getType());
                        if (dependencyName != null) {
                            Object dependency = beans.get(dependencyName);
                            field.set(bean, dependency);
                        }
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException("Failed to inject dependency", e);
                    }
                }
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    public <T> T getBean(String name, Class<T> type) {
        Object bean = beans.get(name);
        if (bean != null && type.isInstance(bean)) {
            return (T) bean;
        }
        throw new IllegalArgumentException("Bean not found: " + name);
    }
    
    @SuppressWarnings("unchecked")
    public <T> T getBean(Class<T> type) {
        String name = typeToName.get(type);
        if (name != null) {
            return getBean(name, type);
        }
        throw new IllegalArgumentException("Bean not found for type: " + type.getName());
    }
}

public class DependencyInjectionExample {
    public static void main(String[] args) {
        demonstrateConstructorInjection();
        demonstrateSetterInjection();
        demonstrateFieldInjection();
        demonstrateDIContainer();
    }
    
    public static void demonstrateConstructorInjection() {
        System.out.println("=== Constructor Injection ===");
        
        Repository<User> userRepo = new UserRepository();
        NotificationService emailService = new EmailNotificationService();
        
        UserService userService = new UserService(userRepo, emailService);
        
        User user = userService.createUser("john_doe", "john@example.com");
        userService.getUserById(user.getId());
        
        System.out.println("Constructor injection provides immutable dependencies");
        System.out.println("Dependencies are required and available immediately\n");
    }
    
    public static void demonstrateSetterInjection() {
        System.out.println("=== Setter Injection ===");
        
        Repository<User> userRepo = new UserRepository();
        NotificationService emailService = new EmailNotificationService();
        
        UserService userService = new UserService();
        userService.setUserRepository(userRepo);
        userService.setNotificationService(emailService);
        
        User user = userService.createUser("jane_doe", "jane@example.com");
        userService.getAllUsers();
        
        System.out.println("Setter injection allows optional dependencies");
        System.out.println("Dependencies can be changed after object creation\n");
    }
    
    public static void demonstrateFieldInjection() {
        System.out.println("=== Field Injection (Manual) ===");
        
        Repository<User> userRepo = new UserRepository();
        NotificationService emailService = new EmailNotificationService();
        
        UserService userService = new UserService();
        
        try {
            Field repoField = UserService.class.getDeclaredField("userRepository");
            repoField.setAccessible(true);
            repoField.set(userService, userRepo);
            
            Field notificationField = UserService.class.getDeclaredField("notificationService");
            notificationField.setAccessible(true);
            notificationField.set(userService, emailService);
            
            User user = userService.createUser("bob_smith", "bob@example.com");
            userService.deleteUser(user.getId());
            
        } catch (Exception e) {
            System.out.println("Field injection failed: " + e.getMessage());
        }
        
        System.out.println("Field injection uses reflection to set private fields");
        System.out.println("Provides clean code but breaks encapsulation\n");
    }
    
    public static void demonstrateDIContainer() {
        System.out.println("=== Dependency Injection Container ===");
        
        SimpleDIContainer container = new SimpleDIContainer();
        
        System.out.println("Scanning and registering components...");
        container.scanAndRegister("com.example");
        
        System.out.println("Injecting dependencies...");
        container.injectDependencies();
        
        System.out.println("Using container-managed beans:");
        UserService userService = container.getBean("userService", UserService.class);
        
        User user1 = userService.createUser("alice_johnson", "alice@example.com");
        User user2 = userService.createUser("charlie_brown", "charlie@example.com");
        
        List<User> allUsers = userService.getAllUsers();
        System.out.println("Total users: " + allUsers.size());
        
        userService.deleteUser(user1.getId());
        
        System.out.println("Container automatically manages object creation and dependency injection");
        System.out.println("Supports component scanning and automatic wiring");
    }
} 