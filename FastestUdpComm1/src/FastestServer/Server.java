/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FastestServer;

import FastestUdpComm1.UdpAcceptProc;
import FastestUdpComm1.UdpAccepter;
import FastestUdpComm1.UdpSendProc;
import FastestUdpComm1.UdpSender;
import java.net.InetAddress;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author edkjd
 */
public class Server {

    UdpSendProc sendProc;
    UdpAcceptProc acceptProc;
    UdpAccepter accpeter = new UdpAccepter();
    ConcurrentHashMap<String, Integer> nums = new ConcurrentHashMap<String, Integer>();

    public Server(int toServerPort, int toClientPort) throws Exception {
        sendProc = new UdpSendProc(toClientPort);
        acceptProc = new UdpAcceptProc(toServerPort);
        new Thread() {
            @Override
            public void run() {
                accpeter.acceptStart(sendProc, acceptProc);
            }
        }.start();
        new Thread() {
            @Override
            public void run() {
                while (true) {
                    String[] ids = accpeter.getIds();
                    for (String id : ids) {
                        if (nums.get(id) != null) {
                            continue;
                        }
                        Object[] datas = accpeter.get(id);
                        if ((byte) datas[2]==UdpSender.conn) {
                            nums.put(id, 0);
                        }
                    }
                    Utils.Utils.sleep(20);
                }
            }
        }.start();
    }

    public String[] getIds() {
        return nums.keySet().toArray(new String[0]);
    }

    public void send(String id, byte[] bytes) throws Exception {
        while (nums.get(id) == null) {
            Utils.Utils.sleep(1);
        }
        Object[] datas = accpeter.get(id);
        if ((byte) datas[2]==UdpSender.close) {
            accpeter.remove(id);
            nums.remove(id);
            return;
        }
        UdpSender.send(id, nums.get(id), bytes, sendProc, acceptProc, (InetAddress) datas[1], UdpSender.send);
        nums.put(id, nums.get(id) + 1);
    }

    public byte[] accept(String id) throws Exception {
        while (nums.get(id) == null) {
            Utils.Utils.sleep(1);
        }
        Object[] datas = accpeter.get(id);
        if ((byte) datas[2]==UdpSender.close) {
            accpeter.remove(id);
            nums.remove(id);
            return null;
        }
        return (byte[]) datas[0];
    }

    public void close(String id) {
        if (nums.get(id) == null) {
            return;
        }
        Object[] datas = accpeter.get(id);
        if ((byte) datas[2]==UdpSender.close) {
            accpeter.remove(id);
            nums.remove(id);
        }
    }
}
