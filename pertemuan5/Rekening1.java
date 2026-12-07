/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;

/**
 *
 * @author WINDOWS 11
 */
public class Rekening1 {
    protected String nomorRekening;
    protected String namaPemilik;
    protected double saldo;
    protected String pin; // PIN dipindah ke sini!

    public Rekening1(String nomorRekening, String namaPemilik, double saldo, String pin) {
        this.nomorRekening = nomorRekening;
        this.namaPemilik = namaPemilik;
        this.pin = pin;
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
        }
    }

    // Method untuk verifikasi PIN milik rekening ini
    public boolean verifikasiPin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public void setor(double jumlah) {
        if (jumlah > 0) {
            saldo += jumlah;
            System.out.println("Setor tunai berhasil! Saldo sekarang: Rp " + saldo);
        } else {
            System.out.println("Nominal setor tidak boleh negatif atau nol!");
        }
    }

    public void tarik(double jumlah) {
        if (jumlah > 0) {
            if (saldo >= jumlah) {
                saldo -= jumlah;
                System.out.println("Tarik tunai berhasil! Sisa saldo: Rp " + saldo);
            } else {
                System.out.println("Gagal! Saldo tidak mencukupi.");
            }
        } else {
            System.out.println("Nominal penarikan tidak boleh negatif atau nol!");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNomorRekening() {
        return nomorRekening;
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }
}

