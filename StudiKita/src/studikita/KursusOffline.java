/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studikita;

/**
 *
 * @author Lab Informatika
 */
public class KursusOffline extends PaketKursus implements Perpanjang{
    private static int day = 30;
    public KursusOffline(double hargaAwal) throws DataKursusTidakValidException{
    super(hargaAwal);
    this.namaPaket = "Kursus Offline";
    }
    @Override
    public double HitungTotal(){
        return hargaAwal + 50000;
    }
    @Override
    public void cetakInfoPerpanjang(){
        System.out.println("Opsi Perpanjang : ");
        System.out.println("Bayar " + hargaAwal*0.1*day);
    } 
}
