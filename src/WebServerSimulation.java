import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class WebServerSimulation {

    // ================================
    // WebServer Class (6 Marks)
    // ================================
    static class WebServer {

        // Only 3 worker threads can process requests at a time
        private final Semaphore workers = new Semaphore(3);

        public void handleRequest(String requestName) {
            boolean acquired = false;

            try {
                System.out.println(requestName + " is trying to connect...");
                System.out.println("Workers available: " + workers.availablePermits());

                // Try to acquire a worker for up to 3 seconds
                acquired = workers.tryAcquire(3, TimeUnit.SECONDS);

                if (acquired) {
                    System.out.println(requestName + " is being processed.");

                    // Simulate processing time 1–3 seconds
                    Thread.sleep((long)(1000 + Math.random() * 2000));

                    System.out.println(requestName + " has been processed.");
                } else {
                    System.out.println(requestName + " was rejected (server busy).");
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(requestName + " was interrupted.");
            } finally {
                if (acquired) {
                    workers.release();
                }
            }
        }
    }

    // ================================
    // RequestHandler Class (6 Marks)
    // ================================
    static class RequestHandler extends Thread {

        private WebServer server;
        private String requestName;

        public RequestHandler(WebServer server, String requestName) {
            this.server = server;
            this.requestName = requestName;
        }

        @Override
        public void run() {
            server.handleRequest(requestName);
        }
    }

    // ================================
    // Main Method (3 Marks)
    // ================================
    public static void main(String[] args) throws InterruptedException {

        WebServer server = new WebServer();

        // Simulate 10 incoming requests
        for (int i = 1; i <= 10; i++) {
            new RequestHandler(server, "Request-" + i).start();
            Thread.sleep(1000);  // small delay between requests
        }
    }
}


