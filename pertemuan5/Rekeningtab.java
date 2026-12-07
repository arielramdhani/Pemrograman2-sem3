/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;

/**
 *
 * @author WINDOWS 11
 */
public class Rekeningtab extends Rekening1{
    private double bunga;
    public Rekeningtab(String nomorRekening, String namaPemilik, double saldo, String pin, double bunga) {
        super(nomorRekening, namaPemilik, saldo, pin); // Kirim pin ke superclass
        this.bunga = bunga;
    }

    public double hitungBunga() {
        return saldo * (bunga / 100);
    }

    public double getBunga() {
        return bunga;
    }
}

