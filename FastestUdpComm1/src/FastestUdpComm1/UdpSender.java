/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FastestUdpComm1;

import static FastestUdpComm1.UdpAcceptProc.efficientBytesCount;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

/**
 *
 * @author edkjd
 */
public class UdpSender {

    public static void send(String id, int num, byte[] bytes, UdpSendProc sendProc, UdpAcceptProc acceptProc, InetAddress addr, byte type) throws Exception {
        int size;
        if (bytes.length % efficientBytesCount == 0) {
            size = bytes.length / efficientBytesCount;
        } else {
            size = bytes.length / efficientBytesCount + 1;
        }
        List<Integer> check1 = Collections.synchronizedList(new ArrayList<Integer>(size));
        List<byte[]> bytes1 = Collections.synchronizedList(new ArrayList<byte[]>(size));
        for (int order = 0; order < size; order++) {
            check1.add(order);
            byte[] partBytes = getPartBytes(bytes, order, id, num, type);
            bytes1.add(partBytes);
        }
        if(size==0){
            check1.add(0);
            byte[] partBytes = getEmptyPartBytes(0, id, num, type);
            bytes1.add(partBytes);
            
        }
//        int size1 = check1.size();
//        IntStream.range(0, size1).parallel().forEach(b -> {
        for (; check1.isEmpty() == false;) {
//                if (check1.contains(b)==false) {
//                    return;
//                }
            for (int b = 0; b < check1.size(); b++) {
                byte[] partBytes = bytes1.get(check1.get(b));
                if (partBytes == null) {
                    continue;
                }
                sendProc.simpleSend(partBytes, addr);
                Object[] accept1 = acceptProc.simpleAccept();
                if (accept1 == null) {
                    continue;
                }
                byte[] accept = (byte[]) accept1[0];
                byte[] num1 = new byte[4];
                System.arraycopy(accept, 4, num1, 0, 4);
                int num2 = ByteBuffer.wrap(num1).getInt();
                if (num2 != num) {
                    continue;
                }
                byte[] order = new byte[4];
                System.arraycopy(accept, 0, order, 0, 4);
                int del = ByteBuffer.wrap(order).getInt();
                if (del <= b) {
                    b--;
                }
//                bytes1.remove(check1.indexOf((Integer) del));
                check1.remove((Integer) del);

            }
        }
//        });

    }

    public final static byte conn = 0, close = 1, send = 2, accept = 3;

    private static byte[] getPartBytes(byte[] bytes, int order, String id, int num, byte type) {
        if (order * efficientBytesCount >= bytes.length) {
            return null;
        }
        byte[] partBytes;
        if (bytes.length - order * efficientBytesCount >= efficientBytesCount) {
            partBytes = new byte[efficientBytesCount + 4 + 1 + 4 + id.getBytes().length + 4 + 1];
        } else {
            partBytes = new byte[bytes.length % efficientBytesCount + 4 + 1 + 4 + id.getBytes().length + 4 + 1];
        }
        System.arraycopy(bytes, order * efficientBytesCount, partBytes, 4 + 1 + 4 + id.getBytes().length + 4 + 1, partBytes.length - (4 + 1 + 4 + id.getBytes().length + 4 + 1));
        byte[] orderBytes = ByteBuffer.allocate(4).putInt(order).array();
        for (int a = 0; a < 4; a++) {
            partBytes[a] = orderBytes[a];
        }
        if ((order + 1) * efficientBytesCount >= bytes.length) {
            partBytes[4] = 1;
        }
        byte[] idSizeBytes = ByteBuffer.allocate(4).putInt(id.getBytes().length).array();
        for (int a = 0; a < 4; a++) {
            partBytes[a + 5] = idSizeBytes[a];
        }
        byte[] idBytes = id.getBytes();
        for (int a = 0; a < idBytes.length; a++) {
            partBytes[a + 9] = idBytes[a];
        }
        byte[] numBytes = ByteBuffer.allocate(4).putInt(num).array();
        for (int a = 0; a < numBytes.length; a++) {
            partBytes[a + 9 + idBytes.length] = numBytes[a];
        }
        partBytes[numBytes.length + 9 + idBytes.length] = type;

        return partBytes;
    }
    private static byte[] getEmptyPartBytes(int order, String id, int num, byte type) {
        byte[] partBytes;
        partBytes = new byte[efficientBytesCount + 4 + 1 + 4 + id.getBytes().length + 4 + 1];
        byte[] orderBytes = ByteBuffer.allocate(4).putInt(order).array();
        for (int a = 0; a < 4; a++) {
            partBytes[a] = orderBytes[a];
        }
        partBytes[4] = 1;
        
        byte[] idSizeBytes = ByteBuffer.allocate(4).putInt(id.getBytes().length).array();
        for (int a = 0; a < 4; a++) {
            partBytes[a + 5] = idSizeBytes[a];
        }
        byte[] idBytes = id.getBytes();
        for (int a = 0; a < idBytes.length; a++) {
            partBytes[a + 9] = idBytes[a];
        }
        byte[] numBytes = ByteBuffer.allocate(4).putInt(num).array();
        for (int a = 0; a < numBytes.length; a++) {
            partBytes[a + 9 + idBytes.length] = numBytes[a];
        }
        partBytes[numBytes.length + 9 + idBytes.length] = type;

        return partBytes;
    }
}
