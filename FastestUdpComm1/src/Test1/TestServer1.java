/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test1;

import Test.*;
import FastestServer.Server;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Arrays;
import java.util.HashMap;

/**
 *
 * @author edkjd
 */
public class TestServer1 {

    static int port = 1002;

    public static void main(String[] args) {
        HashMap<String, Void> check = new HashMap<String, Void>();
        try {
            ServerSocket ss = new ServerSocket(port);
            for (;;) {
                Socket sc = ss.accept();
                ObjectInputStream is = new ObjectInputStream(sc.getInputStream());
                new Thread() {
                    @Override
                    public void run() {

                        for (int a = 0; a < 1000; a++) {
                            try {
                                byte[] datas = (byte[])is.readObject();
                                System.out.println(datas.length+" "+a+" "+datas[0]);
                            } catch (Exception e) {

                            }
                        }
                        try {
                            sc.close();
                        } catch (Exception e) {

                        }
                    }
                }.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
