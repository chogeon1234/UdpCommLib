/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Storage;

import java.net.InetAddress;
import java.util.Arrays;

/**
 *
 * @author edkjd
 */
public class BytesStorage {

    private byte[][][] totalBytes = new byte[0][][];
    private byte[] acceptedTypes = new byte[0];
    private boolean[] containsLast = new boolean[0];
    private InetAddress[] addrs = new InetAddress[0];
    private int position = 0;

    private void setBytes1(int num1, int num2, byte[] bytes, boolean last, InetAddress addr, 
            byte acceptedType) {
        num1 -= position;
        if(num1<0){
            return;
        }
        if (totalBytes.length <= num1) {
            totalBytes = Arrays.copyOf(totalBytes, (num1 + 1) * 2);
            containsLast = Arrays.copyOf(containsLast, (num1 + 1) * 2);
            addrs = Arrays.copyOf(addrs, (num1 + 1) * 2);
            acceptedTypes = Arrays.copyOf(acceptedTypes, (num1 + 1) * 2);
        }
        if (totalBytes[num1] == null) {
            totalBytes[num1] = new byte[0][];
        }
        if (totalBytes[num1].length <= num2) {
            totalBytes[num1] = Arrays.copyOf(totalBytes[num1], (num2 + 1) * 2);
        }
        addrs[num1] = addr;
        acceptedTypes[num1] = acceptedType;
        totalBytes[num1][num2] = bytes;
        if (last) {
            containsLast[num1] = true;
        }
    }

    private Object[] pickBytes1() {
        if (totalBytes.length == 0
                || totalBytes[0] == null
                || containsLast[0] == false) {
            return new Object[2];
        }
        int totalSize = 0, lastPos = 0;
        boolean consecutive = true;
        for (int a = 0; a < totalBytes[0].length; a++) {
            if (totalBytes[0][a] != null) {
                totalSize += totalBytes[0][a].length;
                lastPos = a;
                if (consecutive == false) {
                    return new Object[2];
                }
            } else {
                consecutive = false;
            }
        }
        byte[] total = new byte[totalSize];
        int pos = 0;
        for (int a = 0; a <= lastPos; a++) {
            for (int b = 0; b < totalBytes[0][a].length; b++) {
                total[pos] = totalBytes[0][a][b];
                pos++;
            }
        }
        InetAddress addr = addrs[0];
        byte acceptedType=acceptedTypes[0];
        position++;
        for (int a = 0; a < totalBytes.length - 1; a++) {
            totalBytes[a] = totalBytes[a + 1];
            containsLast[a] = containsLast[a + 1];
            addrs[a] = addrs[a + 1];
            acceptedTypes[a] = acceptedTypes[a + 1];
        }
        containsLast[containsLast.length - 1]=false;
//        totalBytes=Arrays.copyOf(totalBytes, totalBytes.length - 1);
//        containsLast=Arrays.copyOf(containsLast, containsLast.length - 1);
//        addrs=Arrays.copyOf(addrs, addrs.length - 1);
        return new Object[]{total, addr, acceptedType};
    }
    private final static int setType = 0, getType = 1;

    private synchronized Object[] proc(int type, int num1, int num2, byte[] bytes, boolean last, InetAddress addr, 
            byte acceptedType) {
        if (type == setType) {
            setBytes1(num1, num2, bytes, last, addr, acceptedType);
            return null;
        }
        return pickBytes1();
    }

    public void setBytes(int num1, int num2, byte[] bytes, boolean last, InetAddress addr, 
            byte acceptedType) {
        proc(setType, num1, num2, bytes, last, addr, acceptedType);
    }

    public Object[] pickDatas() {
        Object[] res;
        int time=0;
        while (true) {
            res = proc(getType, 0, 0, null, false, null, (byte)0);
            if(res[0]!=null){
                return res;
            }
            if(time>10){
                Utils.Utils.sleep(1);
                time=0;
            }
            time++;
        }
    }
}
