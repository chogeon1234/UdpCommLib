/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

/**
 *
 * @author edkjd
 */
public class Utils {
    public static void sleep(int time){
        try{
            Thread.sleep(time);
        }catch(InterruptedException ie){
            
        }
    }
    public static byte[] getRandomBytes(int size){
        byte[] bytes=new byte[size];
        for(int a=0; a<size; a++){
            bytes[a]=(byte)(Math.random()*256-128);
            
        }
        return bytes;
    }
}
