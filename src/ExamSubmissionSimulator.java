import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class ExamSubmissionSimulator {

    public static void main(String[] args) throws InterruptedException {

        int numberOfStudents = 100000;

        System.out.println("Eastminster University Exam Submission System");
        System.out.println("Simulating " + numberOfStudents + " student submissions");

        System.out.println("\nRunning new submission system...");

        NewSubmissionSystem system = new NewSubmissionSystem(numberOfStudents);

        system.processSubmissions();

        System.out.println("\nSubmissions Finished!");
    }
}


class Student {

    private final int studentId;
    private final String name;
    private final Random random = new Random();

    public Student(int studentId) {
        this.studentId = studentId;
        this.name = "Student" + studentId;
    }

    public String submitExam() throws InterruptedException {

        Thread.sleep(2000 + (int) (Math.random() * 3000));

        int chance = random.nextInt(100);

        if (chance < 3) {
            throw new RuntimeException("Network failure during submission");
        }

        return name + " submitted successfully!";
    }

    public String getName() {
        return name;
    }
}


class NewSubmissionSystem {

    private final int numberOfStudents;
    private final SubmissionStats stats;

    public NewSubmissionSystem(int numberOfStudents) {

        if (numberOfStudents <= 0) {
            throw new IllegalArgumentException("Number of students must be > 0");
        }

        this.numberOfStudents = numberOfStudents;
        this.stats = new SubmissionStats();
    }

    public void processSubmissions() throws InterruptedException {

        System.out.println("Number of students: " + numberOfStudents);

        long startTime = System.currentTimeMillis();

        Thread[] threads = new Thread[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {

            int studentId = i + 1;

            Runnable task = () -> {

                Student student = new Student(studentId);

                try {
                    String result = student.submitExam();
                    System.out.println( result);
                    stats.recordSuccess();

                } catch (RuntimeException e) {
                    System.out.println(
                            student.getName() + " submission failed."
                    );
                    stats.recordFailure();

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println(
                            "New result interrupted for " + student.getName()
                    );
                    stats.recordFailure();
                }
            };

            threads[i] = Thread.ofVirtual().start(task);
        }

        for (int i = 0; i < numberOfStudents; i++) {
            threads[i].join();
        }

        long endTime = System.currentTimeMillis();
        long totalTime = endTime - startTime;

        stats.printResults(
                "New virtual threads (" + numberOfStudents + " tasks)",
                totalTime
        );
    }

    public SubmissionStats getStats() {
        return stats;
    }
}


class SubmissionStats {

    private final AtomicInteger successful = new AtomicInteger();
    private final AtomicInteger failed = new AtomicInteger();

    public void recordSuccess() {
        successful.incrementAndGet();
    }

    public void recordFailure() {
        failed.incrementAndGet();
    }

    public void printResults(String systemName, long totalTimeMs) {

        int totalStudents = successful.get() + failed.get();

        double successRate;

        if (totalStudents == 0) {
            successRate = 0;
        } else {
            successRate = (successful.get() * 100.0) / totalStudents;
        }

        System.out.println("Results for: " + systemName);
        System.out.println("Total time: " + (totalTimeMs / 1000.0) + " seconds");
        System.out.println("Total students: " + totalStudents);
        System.out.println("Successful: " + successful.get());
        System.out.println("Failed: " + failed.get());
        System.out.printf("Success rate: %.1f%%\n", successRate);
    }
}
