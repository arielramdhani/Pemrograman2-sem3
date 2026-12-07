/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pertemuan5;
import java.util.Scanner;
/**
 *
 * @author WINDOWS 11
 */
public class ATM1{
    

    private Nasabah1[] databaseNasabah;

    public ATM1(Nasabah1[] databaseNasabah1) {
        this.databaseNasabah = databaseNasabah;
    }

    public void mulai() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== SELAMAT DATANG DI MESIN ATM ===");
        
        System.out.print("Masukkan Nomor Rekening Anda: ");
        String inputNoRek = scanner.nextLine();

        Rekening1 rekeningTerkait = null;

        for (int i = 0; i < databaseNasabah.length; i++) {
            Rekening1 rek = databaseNasabah[i].cariRekeningByNomor(inputNoRek);
            if (rek != null) {
                rekeningTerkait = rek;
                break;
            }
        }

        if (rekeningTerkait == null) {
            System.out.println("Maaf, Nomor Rekening '" + inputNoRek + "' tidak ditemukan di sistem!");
            return;
        }

        System.out.println("-> Rekening ditemukan! Pemilik: " + rekeningTerkait.getNamaPemilik());

        // Verifikasi PIN sekarang langsung mengecek ke rekeningTerkait
        int kesempatan = 3;
        boolean isLogin = false;

        while (kesempatan > 0) {
            System.out.print("Masukkan PIN Rekening Anda: ");
            String inputPin = scanner.nextLine();

            // Pengecekan PIN menggunakan method di Rekening
            if (rekeningTerkait.verifikasiPin(inputPin)) {
                System.out.println("Login Berhasil! Halo, " + rekeningTerkait.getNamaPemilik());
                isLogin = true;
                break;
            } else {
                kesempatan--;
                System.out.println("PIN Salah! Sisa kesempatan: " + kesempatan);
                if (kesempatan == 0) {
                    System.out.println("\n[PERINGATAN] PIN salah 3 kali. Kartu Anda diblokir!");
                    System.exit(0);
                }
            }
        }

        // Menu Transaksi ATM tetap sama...
        if (isLogin) {
            int pilihan = 0;
            do {
                System.out.println("\n===========================");
                System.out.println("       MENU UTAMA ATM      ");
                System.out.println("    No. Rek: " + rekeningTerkait.getNomorRekening());
                System.out.println("===========================");
                System.out.println("1. Cek Saldo");
                System.out.println("2. Tarik Tunai");
                System.out.println("3. Setor Tunai");
                System.out.println("4. Info Detail Rekening");
                System.out.println("5. Keluar");
                System.out.print("Pilih menu (1-5): ");
                pilihan = scanner.nextInt();

                switch (pilihan) {
                    case 1:
                        System.out.println("Saldo Anda saat ini: Rp " + rekeningTerkait.getSaldo());
                        break;
                    case 2:
                        System.out.print("Masukkan jumlah penarikan: Rp ");
                        double jumlahTarik = scanner.nextDouble();
                        rekeningTerkait.tarik(jumlahTarik);
                        break;
                    case 3:
                        System.out.print("Masukkan jumlah setor: Rp ");
                        double jumlahSetor = scanner.nextDouble();
                        rekeningTerkait.setor(jumlahSetor);
                        break;
                    case 4:
                        if (rekeningTerkait instanceof Rekeningtab) {
                            Rekeningtab rt = (Rekeningtab) rekeningTerkait;
                            System.out.println("\n--- INFO REKENING TABUNGAN ---");
                            System.out.println("No. Rekening : " + rt.getNomorRekening());
                            System.out.println("Nama Pemilik : " + rt.getNamaPemilik());
                            System.out.println("Saldo        : Rp " + rt.getSaldo());
                            System.out.println("Bunga        : " + rt.getBunga() + "%");
                            System.out.println("Estimasi Bunga: Rp " + rt.hitungBunga());
                        } else if (rekeningTerkait instanceof Rekeninggiro) {
                            Rekeninggiro rg = (Rekeninggiro) rekeningTerkait;
                            System.out.println("\n--- INFO REKENING GIRO ---");
                            System.out.println("No. Rekening : " + rg.getNomorRekening());
                            System.out.println("Nama Pemilik : " + rg.getNamaPemilik());
                            System.out.println("Saldo        : Rp " + rg.getSaldo());
                            System.out.println("Limit Tarik  : Rp " + rg.getLimitTarik());
                        }
                        break;
                    case 5:
                        System.out.println("Terima kasih telah menggunakan ATM ini.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } while (pilihan != 5);
        }
        scanner.close();
    }
}

