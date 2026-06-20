/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Percetakan.main;


/**
 *
 * @author user
 */

import Percetakan.model.Order;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ManajemenPercetakan {
    
    static ArrayList<Order> dataOrder = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    
    // NAMA FILE WAJIB MEMUAT NIM (Ganti NIM_LU_DISINI dengan NIM kamu)
    static final String FILE_NAME =
    "data/data_order_241011400778.txt";

    public static void main(String[] args) {
        muatData(); // Otomatis load data lama saat aplikasi eksekusi
        
        int pilihan = -1;
        do {
            System.out.println("\n=========================================");
            System.out.println("     SISTEM ORDER PERCETAKAN          ");
            System.out.println("=========================================");
            System.out.println("1. Tambah Data Order");
            System.out.println("2. Tampil Daftar Order");
            System.out.println("3. Ubah Data Order");
            System.out.println("4. Hapus Data Order");
            System.out.println("5. Cari Data Order");
            System.out.println("6. Simpan Data ke File");
            System.out.println("0. Keluar Aplikasi");
            System.out.print("Pilih menu (0-6): ");
            
            try {
                pilihan = Integer.parseInt(scanner.nextLine());
                switch (pilihan) {
                    case 1: tambahData(); break;
                    case 2: tampilData(); break;
                    case 3: ubahData(); break;
                    case 4: hapusData(); break;
                    case 5: cariData(); break;
                    case 6: simpanData(); break;
                    case 0: 
                        System.out.println("Menyimpan data dan menutup sistem. Sampai jumpa!");
                        simpanData();
                        break;
                    default:
                        System.out.println("Error: Pilihan menu tidak tersedia! Gunakan angka 0-6.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Input Menu harus berupa ANGKA! Jangan memasukkan huruf atau simbol.");
            }
        } while (pilihan != 0);
    }

    // 1. TAMBAH DATA (Dengan Validasi Ketat)
    static void tambahData() {
        System.out.println("\n--- Tambah Data Order Cetak ---");
        System.out.print("No Order       : ");
        String no = scanner.nextLine();
        
        if (cariIndeks(no) != -1) {
            System.out.println("Error: Nomor order '" + no + "' sudah terdaftar! Sistem menolak duplikasi ID.");
            return;
        }

        System.out.print("Nama Pelanggan : ");
        String pelanggan = scanner.nextLine();
        if (pelanggan.trim().isEmpty()) pelanggan = "Umum";

        // Validasi Jenis Cetak (Mencegah input asal-asalan)
        String jenis = "";
        boolean jenisValid = false;
        while (!jenisValid) {
            System.out.println("Pilihan Jenis Cetak: [Brosur, Spanduk, Buku, Kartu Nama]");
            System.out.print("Jenis Cetak    : ");
            jenis = scanner.nextLine();
            if (jenis.equalsIgnoreCase("Brosur") || jenis.equalsIgnoreCase("Spanduk") || 
                jenis.equalsIgnoreCase("Buku") || jenis.equalsIgnoreCase("Kartu Nama")) {
                jenisValid = true;
            } else {
                System.out.println("Error: Jenis '" + jenis + "' tidak valid! Wajib memilih opsi yang tersedia di atas.");
            }
        }

        // Validasi Jumlah (Harus berupa angka positif)
        int jumlah = 0;
        boolean jumlahValid = false;
        while (!jumlahValid) {
            try {
                System.out.print("Jumlah (Pcs)   : ");
                jumlah = Integer.parseInt(scanner.nextLine());
                if (jumlah > 0) {
                    jumlahValid = true;
                } else {
                    System.out.println("Error: Jumlah order minimal harus 1 pcs!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Jumlah input harus menggunakan format ANGKA BULAT, bukan huruf!");
            }
        }

        // Validasi Biaya (Harus berupa angka pecahan/desimal positif)
        double biaya = 0;
        boolean biayaValid = false;
        while (!biayaValid) {
            try {
                System.out.print("Total Biaya Rp : ");
                biaya = Double.parseDouble(scanner.nextLine());
                if (biaya >= 0) {
                    biayaValid = true;
                } else {
                    System.out.println("Error: Total biaya tidak boleh bernilai negatif!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Format penulisan biaya salah! Masukkan nominal angka tanpa titik/koma (Contoh: 150000).");
            }
        }

        dataOrder.add(new Order(no, pelanggan, jenis, jumlah, biaya));
        System.out.println(">>> Sukses: Data order cetak berhasil ditambahkan ke database sementara!");
    }

    // 2. TAMPIL DATA (Format Tabel Rapi)
    static void tampilData() {
        System.out.println("\n--- Daftar Order Percetakan ---");
        if (dataOrder.isEmpty()) {
            System.out.println("Database kosong. Belum ada transaksi order saat ini.");
            return;
        }
        
        System.out.printf("%-10s | %-20s | %-15s | %-10s | %-15s\n", 
                "No Order", "Pelanggan", "Jenis Cetak", "Jumlah", "Biaya (Rp)");
        System.out.println("---------------------------------------------------------------------------------");
        for (Order o : dataOrder) {
            System.out.printf("%-10s | %-20s | %-15s | %-10d | Rp %-12.2f\n", 
                    o.getNoOrder(), o.getPelanggan(), o.getJenisCetak(), o.getJumlah(), o.getBiaya());
        }
    }

    // 3. UBAH DATA (Dengan Proteksi Validasi yang Sama)
    static void ubahData() {
        System.out.println("\n--- Ubah Data Order Cetak ---");
        System.out.print("Masukkan No Order yang akan diubah: ");
        String no = scanner.nextLine();
        int indeks = cariIndeks(no);

        if (indeks != -1) {
            Order o = dataOrder.get(indeks);
            System.out.println("Data Ditemukan! Tekan [Enter] langsung jika tidak ingin mengubah data tersebut.");
            
            // Ubah Nama Pelanggan
            System.out.print("Nama Pelanggan baru [" + o.getPelanggan() + "]: ");
            String namaBaru = scanner.nextLine();
            if (!namaBaru.trim().isEmpty()) o.setPelanggan(namaBaru);

            // Ubah Jenis Cetak
            boolean jenisValid = false;
            while (!jenisValid) {
                System.out.println("Pilihan Jenis Cetak: [Brosur, Spanduk, Buku, Kartu Nama]");
                System.out.print("Jenis Cetak baru [" + o.getJenisCetak() + "]: ");
                String jenisBaru = scanner.nextLine();
                if (jenisBaru.isEmpty()) {
                    jenisValid = true; // User skip
                } else if (jenisBaru.equalsIgnoreCase("Brosur") || jenisBaru.equalsIgnoreCase("Spanduk") || 
                           jenisBaru.equalsIgnoreCase("Buku") || jenisBaru.equalsIgnoreCase("Kartu Nama")) {
                    o.setJenisCetak(jenisBaru);
                    jenisValid = true;
                } else {
                    System.out.println("Error: Jenis tidak terdaftar! Masukkan opsi yang benar atau lewati dengan Enter.");
                }
            }

            // Ubah Jumlah
            boolean jumlahValid = false;
            while (!jumlahValid) {
                System.out.print("Jumlah baru [" + o.getJumlah() + "]: ");
                String jmlStr = scanner.nextLine();
                if (jmlStr.isEmpty()) {
                    jumlahValid = true; // User skip
                } else {
                    try {
                        int jmlBaru = Integer.parseInt(jmlStr);
                        if (jmlBaru > 0) {
                            o.setJumlah(jmlBaru);
                            jumlahValid = true;
                        } else {
                            System.out.println("Error: Jumlah minimal order adalah 1 pcs!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Harus berupa ANGKA BULAT!");
                    }
                }
            }

            // Ubah Biaya
            boolean biayaValid = false;
            while (!biayaValid) {
                System.out.print("Biaya baru [" + o.getBiaya() + "]: ");
                String biayaStr = scanner.nextLine();
                if (biayaStr.isEmpty()) {
                    biayaValid = true; // User skip
                } else {
                    try {
                        double biayaBaru = Double.parseDouble(biayaStr);
                        if (biayaBaru >= 0) {
                            o.setBiaya(biayaBaru);
                            biayaValid = true;
                        } else {
                            System.out.println("Error: Biaya tidak boleh bernilai negatif!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Harus berupa NOMINAL ANGKA!");
                    }
                }
            }

            System.out.println(">>> Sukses: Perubahan data order berhasil diperbarui!");
        } else {
            System.out.println("Error: Nomor order '" + no + "' tidak ditemukan dalam sistem.");
        }
    }

    // 4. HAPUS DATA
    static void hapusData() {
        System.out.println("\n--- Hapus Data Order Cetak ---");
        System.out.print("Masukkan No Order yang akan dihapus: ");
        String no = scanner.nextLine();
        int indeks = cariIndeks(no);

        if (indeks != -1) {
            dataOrder.remove(indeks);
            System.out.println(">>> Sukses: Data order tersebut telah berhasil dihapus!");
        } else {
            System.out.println("Error: Nomor order '" + no + "' tidak ditemukan.");
        }
    }

    // 5. CARI DATA
    static void cariData() {
        System.out.println("\n--- Cari Data Order Cetak ---");
        System.out.print("Masukkan keyword (No Order / Nama Pelanggan): ");
        String keyword = scanner.nextLine().toLowerCase();
        
        boolean ketemu = false;
        System.out.printf("%-10s | %-20s | %-15s | %-10s | %-15s\n", 
                "No Order", "Pelanggan", "Jenis Cetak", "Jumlah", "Biaya (Rp)");
        System.out.println("---------------------------------------------------------------------------------");
        
        for (Order o : dataOrder) {
            if (o.getNoOrder().toLowerCase().contains(keyword) || 
                o.getPelanggan().toLowerCase().contains(keyword)) {
                System.out.printf("%-10s | %-20s | %-15s | %-10d | Rp %-12.2f\n", 
                        o.getNoOrder(), o.getPelanggan(), o.getJenisCetak(), o.getJumlah(), o.getBiaya());
                ketemu = true;
            }
        }
        
        if (!ketemu) {
            System.out.println("Pencarian Selesai: Tidak ada data order yang cocok dengan kata kunci '" + keyword + "'.");
        }
    }

    // METHOD INDEKS CHECKER
    static int cariIndeks(String noOrder) {
        for (int i = 0; i < dataOrder.size(); i++) {
            if (dataOrder.get(i).getNoOrder().equalsIgnoreCase(noOrder)) {
                return i;
            }
        }
        return -1;
    }

    // 6. SIMPAN DATA (FILE I/O)
    static void simpanData() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Order o : dataOrder) {
                pw.println(o.getNoOrder() + ";" + o.getPelanggan() + ";" + 
                           o.getJenisCetak() + ";" + o.getJumlah() + ";" + o.getBiaya());
            }
            System.out.println(">>> Sukses: Seluruh data aman tersimpan di " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error I/O: Gagal melakukan penulisan berkas! " + e.getMessage());
        }
    }

    // 7. MUAT DATA (FILE I/O)
    static void muatData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("Info: Berkas basis data belum terbentuk. Sistem memulai sesi baru.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] token = baris.split(";");
                if (token.length == 5) {
                    dataOrder.add(new Order(token[0], token[1], token[2], 
                                            Integer.parseInt(token[3]), Double.parseDouble(token[4])));
                }
            }
            System.out.println(">>> Sukses: Berhasil sinkronisasi dan memuat data dari " + FILE_NAME);
        } catch (Exception e) {
            System.out.println("Error I/O: Terjadi kesalahan saat membaca file lokal! " + e.getMessage());
        }
    }
}

