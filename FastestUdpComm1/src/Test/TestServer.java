/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Test;

import FastestServer.Server;
import java.util.Arrays;
import java.util.HashMap;

/**
 *
 * @author edkjd
 */
public class TestServer {

    static int toServerPort = 1000, toClientPort = 1001;

    public static void main(String[] args) {
        HashMap<String, Void> check = new HashMap<String, Void>();
        try {
            Server sv = new Server(toServerPort, toClientPort);
            for (;;) {
                while (sv.getIds().length == 0) {
                    Utils.Utils.sleep(20);
                }
                String[] ids = sv.getIds();
                String id = ids[ids.length - 1];
                if (check.containsKey(id)) {
                    Utils.Utils.sleep(20);
                    continue;
                }
                check.put(id, null);
                System.out.println(id);
                new Thread() {
                    @Override
                    public void run() {

                        for (int a = 0; a < 1000; a++) {
                            try {
                                byte[] datas = sv.accept(id);
                                System.out.println(datas.length+" "+a+" "+datas[0]);
                            } catch (Exception e) {

                            }
                        }
//                        byte[] bytes = new byte[1000000000];
//                        for (int a = 0; a < 1; a++) {
//                            try {
//                                sv.send(id, bytes);
//                            } catch (Exception e) {
//
//                            }
//                        }
                        sv.close(id);
                    }
                }.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
