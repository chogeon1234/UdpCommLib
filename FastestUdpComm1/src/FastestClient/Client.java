/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FastestClient;

import FastestUdpComm1.UdpAcceptProc;
import FastestUdpComm1.UdpAccepter;
import FastestUdpComm1.UdpSendProc;
import FastestUdpComm1.UdpSender;
import java.net.InetAddress;

/**
 *
 * @author edkjd
 */
public class Client {

    UdpSendProc sendProc;
    UdpAcceptProc acceptProc;
    UdpAccepter accpeter = new UdpAccepter();
    int num;
    InetAddress addr;

    public Client(int toServerPort, int toClientPort, String ip) throws Exception {
        this.addr = InetAddress.getByName(ip);
        sendProc = new UdpSendProc(toServerPort);
        acceptProc = new UdpAcceptProc(toClientPort);
        new Thread() {
            @Override
            public void run() {
                accpeter.acceptStart(sendProc, acceptProc);
            }
        }.start();
    }
    public void connect(String id) throws Exception {
        UdpSender.send(id, num, new byte[0], sendProc, acceptProc, addr, UdpSender.conn);
        num++;
    }
    public void close(String id) throws Exception {
        UdpSender.send(id, num, new byte[0], sendProc, acceptProc, addr, UdpSender.close);
        accpeter.close();
    }

    public void send(String id, byte[] bytes) throws Exception {
        UdpSender.send(id, num, bytes, sendProc, acceptProc, addr, UdpSender.send);
        num++;
    }

    public byte[] accept(String id) throws Exception {
        UdpSender.send(id, num, new byte[0], sendProc, acceptProc, addr, UdpSender.accept);
        num++;
        Object[] datas = accpeter.get(id);
        return (byte[]) datas[0];
    }
}
