/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studikita;

/**
 *
 * @author Lab Informatika
 */
public class KursusOnline extends PaketKursus {
    public KursusOnline(double hargaAwal) throws DataKursusTidakValidException{
        super(hargaAwal);
        this.namaPaket = "Kursus Online";
    }
    @Override
    public double HitungTotal(){
        return hargaAwal;
    }
}
