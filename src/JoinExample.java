/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
public class JoinExample {
    public static void main(String[] args) throws InterruptedException {
        Thread worker1 = new Thread (()-> {
            for (int i = 1; i < 3; i++) {
                System.out.println("worker1 is working");
            }
        });
        
        Thread worker2 = new Thread (()-> {
            for (int i = 1; i < 3; i++) {
                System.out.println("worker2 is working");
                try{
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        worker1.start();
        worker2.start();
        
        worker1.join();
        worker2.join();
        System.out.println("All workers finished");
    }
}
