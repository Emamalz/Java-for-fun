
import java.util.concurrent.CountDownLatch;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
public class RaceStart {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch run = new CountDownLatch(1);
        int numberOfRunners = 5;
        
        
        for (int i = 1; i <= numberOfRunners; i++) {
            final int runnerNo = i;
            new Thread(()-> {
                try {
                    System.out.println("Runner" + runnerNo + " ready at start. ");
                    run.await();
                    System.out.println("Runner" + runnerNo + " is running. ");
                    Thread.sleep((long)(Math.random() * 1000));
                    System.out.println("Runner" + runnerNo + " finished! ");
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }, "Runner-" + i).start();
        }
        Thread.sleep(2000);
        
        System.out.println("\nRace Official: On your mark... Get set... GO!");
        run.countDown();
    }
}
