/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studikita;

/**
 *
 * @author Lab Informatika
 */
abstract class PaketKursus {
    protected String namaPaket;
    protected double hargaAwal;
    
    public PaketKursus(double hargaAwal) throws DataKursusTidakValidException{
        if(hargaAwal <= 0){
            throw new DataKursusTidakValidException("Harga awal tidak boleh 0 atau negatif");
        }
        this.hargaAwal = hargaAwal;
    }
    public String getNamaPaket(){
        return namaPaket;
    }
    public abstract double HitungTotal();
}
