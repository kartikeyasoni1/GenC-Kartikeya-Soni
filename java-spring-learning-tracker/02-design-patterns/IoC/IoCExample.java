import java.util.HashMap;
import java.util.Map;

interface MessageService {
    void sendMessage(String message, String recipient);
}

class EmailService implements MessageService {
    @Override
    public void sendMessage(String message, String recipient) {
        System.out.println("Email sent to " + recipient + ": " + message);
    }
}

class SMSService implements MessageService {
    @Override
    public void sendMessage(String message, String recipient) {
        System.out.println("SMS sent to " + recipient + ": " + message);
    }
}

class PushNotificationService implements MessageService {
    @Override
    public void sendMessage(String message, String recipient) {
        System.out.println("Push notification sent to " + recipient + ": " + message);
    }
}

class TraditionalNotificationManager {
    private EmailService emailService;
    private SMSService smsService;
    
    public TraditionalNotificationManager() {
        this.emailService = new EmailService();
        this.smsService = new SMSService();
    }
    
    public void sendEmailNotification(String message, String recipient) {
        emailService.sendMessage(message, recipient);
    }
    
    public void sendSMSNotification(String message, String recipient) {
        smsService.sendMessage(message, recipient);
    }
}

class IoCNotificationManager {
    private MessageService messageService;
    
    public IoCNotificationManager(MessageService messageService) {
        this.messageService = messageService;
    }
    
    public void sendNotification(String message, String recipient) {
        messageService.sendMessage(message, recipient);
    }
    
    public void setMessageService(MessageService messageService) {
        this.messageService = messageService;
    }
}

class SimpleIoCContainer {
    private Map<String, Object> beans = new HashMap<>();
    
    public void registerBean(String name, Object bean) {
        beans.put(name, bean);
    }
    
    @SuppressWarnings("unchecked")
    public <T> T getBean(String name, Class<T> type) {
        Object bean = beans.get(name);
        if (bean != null && type.isInstance(bean)) {
            return (T) bean;
        }
        throw new IllegalArgumentException("Bean not found or wrong type: " + name);
    }
    
    public boolean hasBean(String name) {
        return beans.containsKey(name);
    }
}

interface Logger {
    void log(String message);
}

class ConsoleLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println("[CONSOLE] " + message);
    }
}

class FileLogger implements Logger {
    private String filename;
    
    public FileLogger(String filename) {
        this.filename = filename;
    }
    
    @Override
    public void log(String message) {
        System.out.println("[FILE:" + filename + "] " + message);
    }
}

class BusinessService {
    private Logger logger;
    
    public BusinessService(Logger logger) {
        this.logger = logger;
    }
    
    public void performBusinessOperation(String operation) {
        logger.log("Starting operation: " + operation);
        
        System.out.println("Executing business logic for: " + operation);
        
        logger.log("Completed operation: " + operation);
    }
}

public class IoCExample {
    public static void main(String[] args) {
        demonstrateTraditionalApproach();
        demonstrateIoCApproach();
        demonstrateSimpleContainer();
        demonstrateConstructorInjection();
    }
    
    public static void demonstrateTraditionalApproach() {
        System.out.println("=== Traditional Approach (Tight Coupling) ===");
        
        TraditionalNotificationManager manager = new TraditionalNotificationManager();
        
        manager.sendEmailNotification("Welcome!", "user@example.com");
        manager.sendSMSNotification("OTP: 123456", "+1234567890");
        
        System.out.println("Problem: Manager is tightly coupled to specific implementations");
        System.out.println("Cannot easily switch or add new notification types\n");
    }
    
    public static void demonstrateIoCApproach() {
        System.out.println("=== IoC Approach (Loose Coupling) ===");
        
        MessageService emailService = new EmailService();
        IoCNotificationManager emailManager = new IoCNotificationManager(emailService);
        emailManager.sendNotification("Welcome via Email!", "user@example.com");
        
        MessageService smsService = new SMSService();
        IoCNotificationManager smsManager = new IoCNotificationManager(smsService);
        smsManager.sendNotification("Welcome via SMS!", "+1234567890");
        
        MessageService pushService = new PushNotificationService();
        IoCNotificationManager pushManager = new IoCNotificationManager(pushService);
        pushManager.sendNotification("Welcome via Push!", "device123");
        
        System.out.println("Benefit: Manager is loosely coupled to MessageService interface");
        System.out.println("Can easily switch implementations at runtime\n");
        
        System.out.println("Runtime switching:");
        IoCNotificationManager flexibleManager = new IoCNotificationManager(emailService);
        flexibleManager.sendNotification("Initial message", "user@example.com");
        
        flexibleManager.setMessageService(smsService);
        flexibleManager.sendNotification("Switched to SMS", "+1234567890");
        
        flexibleManager.setMessageService(pushService);
        flexibleManager.sendNotification("Switched to Push", "device123");
        
        System.out.println();
    }
    
    public static void demonstrateSimpleContainer() {
        System.out.println("=== Simple IoC Container ===");
        
        SimpleIoCContainer container = new SimpleIoCContainer();
        
        container.registerBean("emailService", new EmailService());
        container.registerBean("smsService", new SMSService());
        container.registerBean("pushService", new PushNotificationService());
        
        MessageService email = container.getBean("emailService", MessageService.class);
        MessageService sms = container.getBean("smsService", MessageService.class);
        MessageService push = container.getBean("pushService", MessageService.class);
        
        System.out.println("Retrieved beans from container:");
        email.sendMessage("Container email", "user@example.com");
        sms.sendMessage("Container SMS", "+1234567890");
        push.sendMessage("Container push", "device123");
        
        System.out.println("Container manages object lifecycle and provides instances\n");
    }
    
    public static void demonstrateConstructorInjection() {
        System.out.println("=== Constructor Injection ===");
        
        Logger consoleLogger = new ConsoleLogger();
        Logger fileLogger = new FileLogger("application.log");
        
        BusinessService service1 = new BusinessService(consoleLogger);
        service1.performBusinessOperation("Create User Account");
        
        System.out.println();
        
        BusinessService service2 = new BusinessService(fileLogger);
        service2.performBusinessOperation("Process Payment");
        
        System.out.println("Dependencies injected through constructor");
        System.out.println("Business service doesn't know about concrete logger implementations");
    }
} 