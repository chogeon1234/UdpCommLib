/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FastestUdpComm1;

import Storage.BytesStorage;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentHashMap;

/**
 *
 * @author edkjd
 */
public class UdpAccepter {

    public Object[] get(String id) {
        while (storages.get(id) == null) {
            Utils.Utils.sleep(1);
        }
        return storages.get(id).pickDatas();
    }

    public void close() {
        end = true;
    }

    public String[] getIds() {
        return storages.keySet().toArray(new String[0]);
    }

    public void remove(String id) {
        storages.remove(id);
    }

    private boolean end;

    public void acceptStart(UdpSendProc sendProc, UdpAcceptProc acceptProc) {
        while (end == false) {
            try {
                while (end == false) {
                    accept(sendProc, acceptProc);
                }
            } catch (Exception e) {

            }
        }
    }

    ConcurrentHashMap<String, BytesStorage> storages = new ConcurrentHashMap<String, BytesStorage>();

    private void accept(UdpSendProc sendProc, UdpAcceptProc acceptProc) throws Exception {

        String id;
        int order, idSize, num;
        Object[] accept;
        byte[] acceptPart;
        byte[] order1 = new byte[4], num1 = new byte[4], answer = new byte[8];
        boolean last;
        byte[] idSizeBytes = new byte[4], idBytes;
        accept = acceptProc.simpleAccept();
        if (accept == null) {
            return;
        }
        acceptPart = (byte[]) accept[0];
        System.arraycopy(acceptPart, 0, order1, 0, 4);
        order = ByteBuffer.wrap(order1).getInt();
        last = acceptPart[4] == 1;

        System.arraycopy(acceptPart, 5, idSizeBytes, 0, 4);
        idSize = ByteBuffer.wrap(idSizeBytes).getInt();
        idBytes = new byte[idSize];
        System.arraycopy(acceptPart, 9, idBytes, 0, idSize);
        id = new String(idBytes);

        System.arraycopy(acceptPart, 9 + idSize, num1, 0, 4);
        num = ByteBuffer.wrap(num1).getInt();
        System.arraycopy(acceptPart, 0, answer, 0, 4);
        System.arraycopy(acceptPart, 9 + idSize, answer, 4, 4);
        sendProc.simpleSend(answer, (InetAddress) accept[1]);

        byte[] part = new byte[acceptPart.length - (14 + idSize)];
        System.arraycopy(acceptPart, 14 + idSize, part, 0, part.length);
        BytesStorage bs = storages.get(id);
        if (bs == null) {
            storages.put(id, bs = new BytesStorage());
        }
        bs.setBytes(num, order, part, last, (InetAddress) accept[1], acceptPart[13 + idSize]);
    }
}
