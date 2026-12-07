/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan4;

/**
 *
 * @author WINDOWS 11
 */
public class NasabahE {
    private String nama;
    private String pin;
    private RekeningE[] daftarRekening;
    private int jumlahRekening = 0;

    public NasabahE(String nama, String pin, int kapasitas) {
        this.nama = nama;
        this.pin = pin;
        this.daftarRekening = new RekeningE[kapasitas];
    }

    public void tambahRekening(RekeningE rek) {
        if (jumlahRekening < daftarRekening.length) {
            daftarRekening[jumlahRekening] = rek;
            jumlahRekening++;
        }
    }

    public boolean verifikasiPin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public String getNama() {
        return nama;
    }

    // Method baru untuk mencari rekening berdasarkan nama bank
    public RekeningE cariRekeningBerdasarkanBank(String namaBank) {
        for (int i = 0; i < jumlahRekening; i++) {
            // Cek apakah nomor rekening mengandung nama bank yang diinput (misal: "BCA")
            if (daftarRekening[i].getNomorRekening().toUpperCase().contains(namaBank.toUpperCase())) {
                return daftarRekening[i];
            }
        }
        return null; // Kalau bank tidak ditemukan di daftar rekening nasabah ini
    }
}
