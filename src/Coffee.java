/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */

class CoffeeMachine implements Runnable {
    @Override
        public void run() {
    for (int i =1; i <= 3; i++) {
        System.out.println("Coffee ready!");
    }
        }
}
public class Coffee {
    public static void main(String[] args) {
        Thread t = new Thread(new CoffeeMachine());
        t.start();
    }
}
