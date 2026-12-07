/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;

/**
 *
 * @author WINDOWS 11
 */
public class sistem5  {
    public static void main(String[] args) {
      // 1. Buat Nasabah (parameter PIN di Nasabah sudah dihapus)
        Nasabah1 budi = new Nasabah1("Budi", 2);
        
        // Rekening Tabungan Budi dengan PIN "1234"
        Rekeningtab tabunganBudi = new Rekeningtab("001", "Budi", 1300000, "1234", 2.5);
        budi.tambahRekening(tabunganBudi);

        // 2. Buat Nasabah Sari
        Nasabah1 sari = new Nasabah1("Sari", 2);
        
        // Rekening Giro Sari dengan PIN "5678" (Bisa beda PIN dari tabungannya!)
        Rekeninggiro giroSari = new Rekeninggiro("002", "Sari", 2000000, "5678", 5000000);
        sari.tambahRekening(giroSari);

        // 3. Masukkan ke database ATM
        Nasabah1[] databaseBank = new Nasabah1[2];
        databaseBank[0] = budi;
        databaseBank[1] = sari;

        // 4. Jalankan ATM
        ATM1 mesinAtm = new ATM1(databaseBank);
        mesinAtm.mulai();
    }
}


