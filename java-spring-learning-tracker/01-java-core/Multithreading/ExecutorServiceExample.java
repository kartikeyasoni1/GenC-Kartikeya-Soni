import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ExecutorServiceExample {
    public static void main(String[] args) {
        demonstrateFixedThreadPool();
        demonstrateCachedThreadPool();
        demonstrateScheduledExecutor();
        demonstrateFutureAndCallable();
        demonstrateCompletableFuture();
    }
    
    public static void demonstrateFixedThreadPool() {
        System.out.println("=== Fixed Thread Pool ===");
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        for (int i = 1; i <= 6; i++) {
            final int taskId = i;
            executor.submit(() -> {
                System.out.println("Task " + taskId + " started by " + Thread.currentThread().getName());
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Task " + taskId + " completed by " + Thread.currentThread().getName());
            });
        }
        
        executor.shutdown();
        try {
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        
        System.out.println("All tasks completed\n");
    }
    
    public static void demonstrateCachedThreadPool() {
        System.out.println("=== Cached Thread Pool ===");
        
        ExecutorService executor = Executors.newCachedThreadPool();
        AtomicInteger taskCounter = new AtomicInteger(0);
        
        for (int i = 0; i < 5; i++) {
            executor.submit(() -> {
                int taskNum = taskCounter.incrementAndGet();
                System.out.println("Cached task " + taskNum + " by " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        
        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Cached thread pool tasks completed\n");
    }
    
    public static void demonstrateScheduledExecutor() {
        System.out.println("=== Scheduled Executor ===");
        
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
        
        scheduler.schedule(() -> {
            System.out.println("One-time task executed after 2 seconds");
        }, 2, TimeUnit.SECONDS);
        
        ScheduledFuture<?> periodicTask = scheduler.scheduleAtFixedRate(() -> {
            System.out.println("Periodic task executed at: " + System.currentTimeMillis());
        }, 1, 3, TimeUnit.SECONDS);
        
        scheduler.schedule(() -> {
            periodicTask.cancel(false);
            System.out.println("Periodic task cancelled");
        }, 10, TimeUnit.SECONDS);
        
        scheduler.schedule(() -> {
            scheduler.shutdown();
        }, 12, TimeUnit.SECONDS);
        
        try {
            scheduler.awaitTermination(15, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Scheduled tasks completed\n");
    }
    
    public static void demonstrateFutureAndCallable() {
        System.out.println("=== Future and Callable ===");
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        List<Future<Integer>> futures = new ArrayList<>();
        
        for (int i = 1; i <= 5; i++) {
            final int num = i;
            Callable<Integer> task = () -> {
                Thread.sleep(1000);
                int result = num * num;
                System.out.println("Calculated " + num + "^2 = " + result);
                return result;
            };
            
            Future<Integer> future = executor.submit(task);
            futures.add(future);
        }
        
        int sum = 0;
        for (Future<Integer> future : futures) {
            try {
                sum += future.get();
            } catch (InterruptedException | ExecutionException e) {
                System.out.println("Task execution failed: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }
        
        System.out.println("Sum of squares: " + sum);
        
        executor.shutdown();
        try {
            executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println();
    }
    
    public static void demonstrateCompletableFuture() {
        System.out.println("=== CompletableFuture ===");
        
        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Hello";
        });
        
        CompletableFuture<String> future2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "World";
        });
        
        CompletableFuture<String> combinedFuture = future1.thenCombine(future2, (s1, s2) -> s1 + " " + s2);
        
        combinedFuture.thenAccept(result -> {
            System.out.println("Combined result: " + result);
        });
        
        CompletableFuture<Integer> chainedFuture = CompletableFuture
            .supplyAsync(() -> 10)
            .thenApply(x -> x * 2)
            .thenApply(x -> x + 5)
            .thenCompose(x -> CompletableFuture.supplyAsync(() -> x * 3));
        
        try {
            System.out.println("Chained result: " + chainedFuture.get());
        } catch (InterruptedException | ExecutionException e) {
            System.out.println("Chain execution failed: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
        
        try {
            combinedFuture.get();
        } catch (InterruptedException | ExecutionException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("CompletableFuture examples completed\n");
    }
} 