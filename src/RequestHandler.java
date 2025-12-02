/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author emaam
 */
public class RequestHandler extends Thread {
    private WebServer server;
    private String requestName;
    
    public RequestHandler(WebServer server, String requestName) {
        this.server = server;
        this.requestName = requestName;
    }
    
    @Override
    public void run() {
        server.handleRequest(requestName);
    }


}
