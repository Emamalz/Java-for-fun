/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
public class ThreadCount {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            final int threadId = i;
            Thread t = new Thread(() -> {
                for (int j = 1; j <= 3; j++) {
                    System.out.println("Thread-" + threadId + " count: " + j);
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            });
            t.start();
        }
    }
}
