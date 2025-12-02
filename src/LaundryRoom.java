/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class LaundryRoom {
    private static final int TOTAL_MACHINES = 2;

    // TODO: Create semaphore for washing machines
    private static Semaphore washingMachines = new Semaphore(TOTAL_MACHINES);
    
    public static void doLaundry(String residentName) {

        boolean acquired = false;  // IMPORTANT: track if we got a machine

        try {
            System.out.println(residentName + " needs to do laundry");
            System.out.println("Machines available: " + 
                             washingMachines.availablePermits() + "/" + TOTAL_MACHINES);
            
            // TODO: Try to acquire machine with 5-second timeout
            acquired = washingMachines.tryAcquire(5, TimeUnit.SECONDS);

            if (acquired) {
                System.out.println(residentName + " got a washing machine!");
                System.out.println("Machines in use: " + 
                                 (TOTAL_MACHINES - washingMachines.availablePermits()) +
                                 "/" + TOTAL_MACHINES);
                
                // TODO: Simulate washing cycle (3-5 seconds)
                Thread.sleep((long)(3000 + Math.random() * 2000));
                
                System.out.println(residentName + " finished washing");
            } else {
                // TODO: Handle timeout case
                System.out.println(residentName + " waited 5 seconds but no machine became free");
            }
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(residentName + " was interrupted");
        } finally {
            // TODO: Release machine only if we acquired it
            if (acquired) {
                washingMachines.release();
            }
        }
    }
    
    public static void main(String[] args) throws InterruptedException {
        String[] residents = {"Alice-2A", "Bob-1B", "Charlie-3C", 
                             "Diana-2B", "Eve-1A", "Frank-3A"};
        
        for (String resident : residents) {

            // TODO: Create and start thread for each resident
            new Thread(() -> doLaundry(resident)).start();
            
            // TODO: Add small delay between residents arriving
            Thread.sleep(500);
        }
    }
}
