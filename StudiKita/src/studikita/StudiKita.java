package studikita;
import java.util.Scanner;
import java.util.AbstractList;
import java.util.ArrayList;

public class StudiKita {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        ArrayList<Peserta> daftarPeserta = new ArrayList<>();
    while(true){
        System.out.println("=== Sistem Khusus - StudiKita ===");
        System.out.println("1. Daftar Peserta");
        System.out.println("2. Keluar");
        System.out.println("Pilih : ");
        int pilih = input.nextInt();
        input.nextLine();
        
        if(pilih == 2){
            break;
        }
        try{
            System.out.println("Nama Pelanggan : ");
            String nama = input.nextLine();
            System.out.println("No Telp : ");
            String telp = input.nextLine();
            
            if(!telp.matches("\\d+")){
                throw new Exception("Nomor Harus Angka");
            }
            Peserta peserta = new Peserta(nama, telp);
            System.out.println("Harga Awal : ");
            double harga = input.nextDouble();
            System.out.println("Jenis Paket (1. Kursus Online (2. Kursus Offline (3. Kursus Bundle");
            int jenis = input.nextInt();
            input.nextLine();
            
            PaketKursus paket;
            
            if(jenis == 1){
                paket = new KursusOnline(harga);  
            } else if(jenis == 2){
                paket = new KursusOffline(harga);
            } else if(jenis == 3){
                paket = new KursusBundle(harga);
            } else{
                throw new Exception("Jenis Paket Tidak Valid");
            }
            daftarPeserta.add(new Peserta(nama, paket));
            System.out.println("Peserta ditambahkan");
        }
        catch(DataKursusTidakValidException e){
            System.out.println("Error" + e.getMessage());
        } catch (Exception e){
            System.out.println("Input Tidak Valid" + e.getMessage());
        }
        
     }  
        System.out.println("Rekap Pendaftaran");
        for(Peserta p : daftarPeserta)
            p.tampilkan();
  }
}