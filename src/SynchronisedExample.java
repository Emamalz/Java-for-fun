/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
public class SynchronisedExample {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        
        // Create two threads that will increment the counter
        Thread thread1 = new Thread(new CounterTask(counter, "Thread-1"));
        Thread thread2 = new Thread(new CounterTask(counter, "Thread-2"));
        
        thread1.start();
        thread2.start();
        
        // Wait for both threads to complete
        thread1.join();
        thread2.join();
        
        System.out.println("Final count: " + counter.getCount());
        System.out.println("Expected: 20000");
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
}

class CounterTask implements Runnable {
    private Counter counter;
    private String threadName;
    
    public CounterTask(Counter counter, String threadName) {
        this.counter = counter;
        this.threadName = threadName;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < 10000; i++) {
            counter.increment();
        }
        System.out.println(threadName + " completed");
    }
}