/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;

import FastestClient.Client;
import java.util.Arrays;
import java.util.UUID;

/**
 *
 * @author edkjd
 */
public class TestClient {

    static int toServerPort = 1000, toClientPort = 1001;

    public static void main(String[] args) {
        try {
            long time=System.currentTimeMillis();
            Client cl = new Client(toServerPort, toClientPort, "127.0.0.1");
            String id = UUID.randomUUID().toString();
            cl.connect(id);
            for (int a = 0; a < 100; a++) {
                cl.send(id, Utils.Utils.getRandomBytes(1000000));
            }
            cl.close(id);
            System.out.println("udp "+(System.currentTimeMillis()-time));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
