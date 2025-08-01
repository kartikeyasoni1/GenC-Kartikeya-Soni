class MyThread extends Thread {
    private String threadName;
    
    public MyThread(String name) {
        this.threadName = name;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " - Count: " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted");
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println(threadName + " finished");
    }
}

class MyRunnable implements Runnable {
    private String taskName;
    
    public MyRunnable(String name) {
        this.taskName = name;
    }
    
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(taskName + " executing step " + i);
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                System.out.println(taskName + " interrupted");
                Thread.currentThread().interrupt();
                return;
            }
        }
        System.out.println(taskName + " completed");
    }
}

class Counter {
    private int count = 0;
    
    public synchronized void increment() {
        count++;
    }
    
    public synchronized int getCount() {
        return count;
    }
    
    public void incrementUnsafe() {
        count++;
    }
}

public class BasicThreading {
    public static void main(String[] args) {
        demonstrateThreadCreation();
        demonstrateRunnableInterface();
        demonstrateSynchronization();
        demonstrateThreadMethods();
    }
    
    public static void demonstrateThreadCreation() {
        System.out.println("=== Thread Creation ===");
        
        MyThread thread1 = new MyThread("Thread-1");
        MyThread thread2 = new MyThread("Thread-2");
        
        thread1.start();
        thread2.start();
        
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Both threads completed\n");
    }
    
    public static void demonstrateRunnableInterface() {
        System.out.println("=== Runnable Interface ===");
        
        Thread task1 = new Thread(new MyRunnable("Task-A"));
        Thread task2 = new Thread(new MyRunnable("Task-B"));
        
        Thread lambdaTask = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Lambda task step " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });
        
        task1.start();
        task2.start();
        lambdaTask.start();
        
        try {
            task1.join();
            task2.join();
            lambdaTask.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("All tasks completed\n");
    }
    
    public static void demonstrateSynchronization() {
        System.out.println("=== Synchronization ===");
        
        Counter counter = new Counter();
        
        Runnable incrementTask = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        };
        
        Thread t1 = new Thread(incrementTask);
        Thread t2 = new Thread(incrementTask);
        Thread t3 = new Thread(incrementTask);
        
        t1.start();
        t2.start();
        t3.start();
        
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Final count (synchronized): " + counter.getCount());
        System.out.println();
    }
    
    public static void demonstrateThreadMethods() {
        System.out.println("=== Thread Methods ===");
        
        Thread workerThread = new Thread(() -> {
            System.out.println("Worker thread started");
            System.out.println("Worker thread name: " + Thread.currentThread().getName());
            System.out.println("Worker thread priority: " + Thread.currentThread().getPriority());
            System.out.println("Worker thread state: " + Thread.currentThread().getState());
            
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println("Worker thread interrupted");
                Thread.currentThread().interrupt();
            }
            
            System.out.println("Worker thread ending");
        });
        
        workerThread.setName("CustomWorker");
        workerThread.setPriority(Thread.MAX_PRIORITY);
        
        System.out.println("Main thread: " + Thread.currentThread().getName());
        System.out.println("Worker thread state before start: " + workerThread.getState());
        
        workerThread.start();
        
        System.out.println("Worker thread state after start: " + workerThread.getState());
        System.out.println("Worker is alive: " + workerThread.isAlive());
        
        try {
            workerThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Worker thread state after completion: " + workerThread.getState());
        System.out.println("Worker is alive: " + workerThread.isAlive());
    }
} 