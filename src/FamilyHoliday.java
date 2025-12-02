
import java.util.concurrent.CountDownLatch;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
public class FamilyHoliday {
    public static void main(String[] args) throws InterruptedException {
        int tasksComplete = 4;
        CountDownLatch fam = new CountDownLatch(tasksComplete);
        
        new Thread(() -> packBags(fam), "mum").start();
        new Thread(() -> packFood(fam), "son").start();
        new Thread(() -> packCar(fam), "dad").start();
        new Thread(() -> packClothes(fam), "daughter").start();
        
        System.out.println("dad is waiting for everyone to complete their tasks...");
        
        fam.await(); //waits for all 4 tasks to complete
        
        System.out.println("All tasks complete! Family is now ready for the trip. Lets goooooooooooooooo dad cheated on mum");
    }
    private static void packBags(CountDownLatch fam) {
        try { 
            System.out.println("Mum has started packing the bags");
            Thread.sleep(2000);
            System.out.println("Mum has finished packing the bags");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            fam.countDown();
        }
    }
    
     private static void packFood(CountDownLatch fam) {
        try { 
            System.out.println("Son has started packing the food");
            Thread.sleep(2000);
            System.out.println("Son has finished packing the food");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            fam.countDown();
        }
     }
     
      private static void packCar(CountDownLatch fam) {
        try { 
            System.out.println("Dad has started packing the car");
            Thread.sleep(2000);
            System.out.println("Dad has finished packing the car");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            fam.countDown();
        }
      }
      
      private static void packClothes(CountDownLatch fam) {
        try { 
            System.out.println("Daughter has started packing the clothes");
            Thread.sleep(2000);
            System.out.println("Daughter has finished packing the clothes");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            fam.countDown();
        }
      }
    
    }

