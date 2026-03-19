/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FastestUdpComm1;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;

/**
 *
 * @author edkjd
 */
public class UdpAcceptProc {

    public int acPort;
    DatagramSocket acSocket = null;
    int timeOut = 1;
    public final static int efficientBytesCount = 63000;
    byte[] bytes = new byte[efficientBytesCount + 500];
//    public final static int efficientBytesCount = 10000;

    public UdpAcceptProc(int acPort) throws Exception {
        this.acPort = acPort;
        acSocket = new DatagramSocket(acPort);
        acSocket.setSoTimeout(timeOut);
    }

    public synchronized Object[] simpleAccept() {
        DatagramPacket receivePacket;
        InetAddress addr;
        try {
            receivePacket = new DatagramPacket(bytes, bytes.length);
            acSocket.receive(receivePacket);
            addr = receivePacket.getAddress();
            byte[] accept;
            if (receivePacket.getData().length
                    == receivePacket.getLength()) {
                accept = receivePacket.getData();
            } else {
                accept = Arrays.copyOf(receivePacket.getData(), receivePacket.getLength());
            }
            return new Object[]{accept, addr};
        } catch (Exception e) {
            
        }
        return null;
    }

}
