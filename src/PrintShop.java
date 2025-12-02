/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PrintShop {
    public static void main(String[] args) {
        // Create pool with 2 threads (2 printers)
        ExecutorService pool = Executors.newFixedThreadPool(2);
        
        // Submit 5 print jobs
        pool.submit(() -> System.out.println("Printing job 1"));
        pool.submit(() -> System.out.println("Printing job 2"));
        pool.submit(() -> System.out.println("Printing job 3"));
        pool.submit(() -> System.out.println("Printing job 4"));
        pool.submit(() -> System.out.println("Printing job 5"));
        
        // Always shutdown
        pool.shutdown();
    }
}