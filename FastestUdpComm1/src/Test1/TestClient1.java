/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test1;

import Test.*;
import FastestClient.Client;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Arrays;
import java.util.UUID;

/**
 *
 * @author edkjd
 */
public class TestClient1 {

    static int port = 1002;

    public static void main(String[] args) {
        try {
            long time=System.currentTimeMillis();
            Socket sc=new Socket("127.0.0.1", port);
            ObjectOutputStream os=new ObjectOutputStream(sc.getOutputStream());
            for (int a = 0; a < 100; a++) {
                os.writeObject(Utils.Utils.getRandomBytes(1000000));
                os.flush();
            }
            sc.close();
            System.out.println("tcp "+(System.currentTimeMillis()-time));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
