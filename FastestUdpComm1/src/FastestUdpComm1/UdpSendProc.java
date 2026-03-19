/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FastestUdpComm1;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

/**
 *
 * @author edkjd
 */
public class UdpSendProc {
    public int sdPort;
    DatagramSocket sdSocket = null;

    public UdpSendProc(int sdPort) throws Exception {
        this.sdPort = sdPort;
        sdSocket = new DatagramSocket();
    }
    
    public void simpleSend(byte[] bytes, InetAddress addr) {
        try {
            DatagramPacket sendPacket = new DatagramPacket(
                    bytes,
                    bytes.length,
                    addr,
                    sdPort
            );

            sdSocket.send(sendPacket);
        } catch (Exception e) {

        }
    }
}
