/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan4;

/**
 *
 * @author WINDOWS 11
 */
public class Sistemmain {
    public static void main(String[] args) {
        NasabahE Aril = new NasabahE("Aril", "221045", 2);
        RekeningE rekBcaAril = new RekeningE("BCA-100022456", 1500000);
        Aril.tambahRekening(rekBcaAril);

        // 2. Buat Nasabah 2 (Ani)
        NasabahE Anji = new NasabahE("Anji", "5678", 2);
        RekeningE rekMandiriAnji = new RekeningE("Mandiri-200099734", 2000000);
        Anji.tambahRekening(rekMandiriAnji);
        
        
        NasabahE Aswin = new NasabahE ("Aswin", "2392", 2);
        RekeningE rekBriAswin = new RekeningE ("BRI-1252287", 250000);
        Aswin.tambahRekening(rekBriAswin);
        
        // 3. Masukkan semua nasabah ke dalam array database ATM
        NasabahE[] databaseBank = new NasabahE[10];
        databaseBank[0] = Aril;
        databaseBank[1] = Anji;
        databaseBank[2] = Aswin;
        
        // 4. Buat SATU mesin ATM untuk melayani seluruh database tersebut
        ATME mesinAtmPusat = new ATME(databaseBank);
        
        // Jalankan mesin ATM-nya sekali saja
        mesinAtmPusat.mulai();
    }
} 

