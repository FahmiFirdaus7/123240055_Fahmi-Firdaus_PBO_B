/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studikita;

/**
 *
 * @author Lab Informatika
 */
public class KursusBundle extends PaketKursus implements Perpanjang{
    private static int day = 30;
        public KursusBundle(double hargaAwal) throws DataKursusTidakValidException{
        super(hargaAwal);
        this.namaPaket = "Kursus Bundle";
    }
    @Override
    public double HitungTotal(){
        return hargaAwal + 150000;
    }
    @Override
    public void cetakInfoPerpanjang(){
        System.out.println("Opsi Perpanjang : ");
        System.out.println("Bayar " + hargaAwal*0.05*day);
    } 
}
