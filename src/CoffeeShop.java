/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
import java.util.concurrent.Semaphore;

public class CoffeeShop {
    private static final Semaphore tables = new Semaphore(4);
    
    public static void main(String customer) {
        try { 
            System.out.println(customer + "has visited the coffee shop " + tables.availablePermits());
            tables.acquire();
            System.out.println(customer + " has sat down at a table and has ordered coffee " + tables.availablePermits());
            Thread.sleep(2000 + (int)(Math.random() * 1000));
            System.out.println(customer + " has finished their coffee " + tables.availablePermits());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            tables.release();
            System.out.println(customer + " is finally leaving god bless " + tables.availablePermits());
        }
    }
    
    public static void main(String[] args) {
        String[] customers = {"alice","ben","howl","liak","ken","barbie","nen","quen"};
        
    for (String customer : customers) {
        new Thread(()-> main(customer)).start();
    }
    }
 
}
