/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
class TruckThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Truck: " + i);
            try {
                Thread.sleep(1000); // pause 1 second
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class SafeStopThread {
    public static void main(String[] args) {
        Thread t1 = new TruckThread(); // create new TruckThread
        t1.start(); // start the thread
    }
}
