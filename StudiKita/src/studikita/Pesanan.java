/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studikita;

/**
 *
 * @author Lab Informatika
 */
public class Pesanan {
    private Peserta peserta;
    private PaketKursus paket;
    
    public Pesanan(Peserta peserta, PaketKursus paket){
        this.peserta = peserta;
        this.paket = paket;
    }
    public void tampilkan(){
        System.out.println("Nama Peserta : " + peserta.getnama());
        System.out.println("Paket Kursus : " + paket.getNamaPaket());
        System.out.println("Total Biaya  : " + paket.HitungTotal());
        
        if(paket instanceof Perpanjang){
            ((Perpanjang)paket).cetakInfoPerpanjang();
        }
        System.out.println("-----------------------------");
    }
}
