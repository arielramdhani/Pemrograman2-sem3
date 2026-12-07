/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;

/**
 *
 * @author WINDOWS 11
 */
public class Nasabah1 {
    private String nama;
    // PIN sudah dihapus dari sini karena melekat di Rekening
    private Rekening1[] daftarRekening;
    private int jumlahRekening = 0;

    public Nasabah1(String nama, int kapasitas) {
        this.nama = nama;
        this.daftarRekening = new Rekening1[kapasitas];
    }

    public void tambahRekening(Rekening1 rek) {
        if (jumlahRekening < daftarRekening.length) {
            daftarRekening[jumlahRekening] = rek;
            jumlahRekening++;
        }
    }

    public String getNama() {
        return nama;
    }

    public Rekening1 cariRekeningByNomor(String noRek) {
        for (int i = 0; i < jumlahRekening; i++) {
            if (daftarRekening[i].getNomorRekening().equalsIgnoreCase(noRek)) {
                return daftarRekening[i];
            }
        }
        return null;
    }
} 

