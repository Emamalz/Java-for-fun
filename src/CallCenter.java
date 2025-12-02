
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
public class CallCenter {
    private static final ExecutorService reps = Executors.newFixedThreadPool(3);

        public static void handleCall(String callerName, String issue) {
            
            reps.submit(()-> {
                
                 String repName = "Representative-" + Thread.currentThread().getId();
                
            try{
                System.out.println(repName + " Call from " + callerName + " is being handled. The issue which is about the " + issue + " is being resolved.");
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Call completed");
            }
            });}
        
        public static void main(String[] args) throws InterruptedException {
            
            System.out.println("Call center is open and only has 3 reps working today");
            
            handleCall("Alice", "paying for the lights");
            handleCall("Silus", "paying the gas");
            handleCall("Ben", "being too cunt");
            handleCall("Ali", "paying the water");
            handleCall("Belice", "paying the phone bill");
            handleCall("Alice", "Billing issue babe");
            handleCall("Belice", "paying the phone bill");
            handleCall("Alice", "Billing issue babe");
            
            Thread.sleep(10000);
            reps.shutdown();
            System.out.println("Call center closed now thanks folks see ya tomorrow!");
    }
}
