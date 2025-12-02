/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
/*
 * Example: Using Thread.join() to control thread execution order
 */

public class BankingSystem {
    public static void main(String[] args) {
        // Thread A - Handles deposits
        Thread threadA = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Deposit: " + i);
                try {
                    Thread.sleep(1000); // simulate time delay between deposits
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("All deposits completed.");
        });

        // Thread B - Handles interest calculation (should start after deposits)
        Thread threadB = new Thread(() -> {
            for (int i = 4; i <= 6; i++) {
                System.out.println("Interest: " + i);
                try {
                    Thread.sleep(1000); // simulate time delay between calculations
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            System.out.println("All interest calculations completed.");
        });

        // Start threadA first (deposit processing)
        threadA.start();

        try {
            // Wait for threadA to finish before starting threadB
            threadA.join();  
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Start threadB only after deposits are done
        threadB.start();

        try {
            // Wait for threadB to finish before main thread ends
            threadB.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Banking process completed successfully.");
    }
}
