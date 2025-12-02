
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
public class WebServer {
    private Semaphore workers = new Semaphore(3);
    
    public void handleRequest(String requestName) { 
        boolean acquired = false;
        
        try { 
            System.out.println("System is trying to connect you to server");
            System.out.println("Available workers: " + workers.availablePermits());
            
            acquired = workers.tryAcquire(3, TimeUnit.SECONDS);
            
            if (acquired) {
                System.out.println(requestName + " is being processed.");
                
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
