/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studikita;

/**
 *
 * @author Lab Informatika
 */
public class Peserta {
    private static int counter = 1;
    private String id;
    private String nama;
    private String telp;
    
    public Peserta(String nama, String telp){
        this.id = String.format("S%03d", counter++);
        this.nama = nama;
        this.telp = telp;
    }
    
    public String getidpeserta(){
        return id;
    }
    public String getnama(){
        return nama;
    }
    public String gettelp(){
        return telp;
    }
}
