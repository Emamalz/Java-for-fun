import java.util.concurrent.*;

public class RunnableVsCallable {

    // Runnable: does NOT return anything
    static class MyRunnable implements Runnable {
        @Override
        public void run() {
            System.out.println("Runnable is running...");
        }
    }

    // Callable: RETURNS something
    static class MyCallable implements Callable<String> {
        @Override
        public String call() throws Exception {
            System.out.println("Callable is running...");   
            return "Callable result";
        }
    }

    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // --- Runnable example ---
        executor.execute(new MyRunnable());  // no result returned

        // --- Callable example ---
        Future<String> future = executor.submit(new MyCallable());
        String result = future.get();        // waits + returns value

        System.out.println("Callable returned: " + result);

        executor.shutdown();
    }
}
