/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        WebServer server = new WebServer();
        
        for (int i =1; i <= 10; i++) {
            
            RequestHandler handler = new RequestHandler(server, "REQUEST- " + i);
            handler.start();
            
            Thread.sleep(1000);
        }
        
    }
}
