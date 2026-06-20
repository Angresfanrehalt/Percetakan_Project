# 📠 Aplikasi Console: Manajemen Order Percetakan

![Java Version](https://img.shields.io/badge/Java_Platform-SE_8-red?style=flat-square&logo=java)
![IDE](https://img.shields.io/badge/Built_with-NetBeans_8.2-blue?style=flat-square&logo=apache-netbeans)

Repositori ini berisi *source code* untuk Project Akhir Mata Kuliah **Pemrograman 1**. Aplikasi ini adalah program *Command Line Interface* (CLI) yang dirancang khusus untuk mengelola pencatatan transaksi pesanan cetak (brosur, spanduk, dll) secara efisien dan aman dari *error*.

## 🎯 Pencapaian Materi Kuliah
Project ini dikembangkan dengan mematuhi spesifikasi wajib dari dosen pengampu, mencakup implementasi materi:
- **Percabangan & Perulangan (P4/P5):** Penggunaan `switch-case` untuk navigasi menu dan `do-while` untuk menahan program agar terus berjalan.
- **ArrayList (P6):** Menggantikan *array* statis untuk menampung data `Order` yang jumlahnya dinamis.
- **Metode Dasar (P7):** Pemisahan blok logika menjadi beberapa *method* terpisah seperti `tambahData()`, `tampilData()`, dan `cariIndeks()` agar kode lebih bersih (*Clean Code*).
- **OOP & Encapsulation (P8/P9):** Pembuatan *blueprint* objek pada class `Order.java` menggunakan *access modifier* `private` serta metode *Getter* dan *Setter*.
- **Exception Handling (P13):** Proteksi program menggunakan blok `try-catch` berlapis pada menu input angka dan nominal biaya untuk mencegah sistem *crash* (berhenti paksa) saat *user* salah memasukkan tipe data.
- **File I/O (P14):** Fitur auto-save dan auto-load yang mengekspor data secara persisten ke dalam file `data_percetakan_[241011400778].txt`.

## 🗂️ Struktur Package
```text
📦 src
 ┣ 📂 Percetakan
 ┃ ┣ 📂 main
 ┃ ┃ ┗ 📜 ManajemenPercetakan.java  (Core logic & CLI interface)
 ┃ ┗ 📂 model
 ┃   ┗ 📜 Order.java                (Data model/POJO)

⚙️ Panduan Menjalankan Program
Pastikan komputer sudah terinstal JDK 8 (atau versi lebih baru) dan IDE Java.
Lakukan proses Clone repositori ini.
Jalankan file ManajemenPercetakan.java.
Seluruh interaksi dilakukan melalui panel Output/Console. Pastikan file basis data lokal otomatis terbuat sejajar dengan folder src setelah Anda menyimpan data.
Dibuat oleh: Angresfanrehalt | NIM: [241011400778]

---

### Langkah 2: Bikin Repository Baru di GitHub
1. Buka web GitHub, klik ikon **+** di pojok kanan atas, pilih **New repository**.
2. Kasih nama repo, misalnya: `Tugas-P1-Percetakan`.
3. Biarkan opsi **Public** terpilih.
4. **PENTING:** Jangan centang *Add a README file* atau opsi lainnya. Biarkan kosong melompong.
5. Klik **Create repository**. kamu bakal ngelihat halaman berisi instruksi kode-kode Git. Diamkan halaman ini, kita pindah ke PC kamu.

---

### Langkah 3: Eksekusi Push via Terminal/CMD
Ini tahap inti *deployment*-nya. 
1. Buka **File Explorer**, masuk ke dalam folder utama project kamu (folder `Percetakan_Project` yang di dalamnya ada folder `src`).
2. Klik *address bar* (jalur folder) di bagian atas File Explorer, hapus teksnya, lalu ketik **`cmd`** dan tekan **Enter**. Ini bakal ngebuka layar hitam Command Prompt yang posisinya udah tepat di folder project kamu.
3. Ketik perintah di bawah ini secara berurutan satu per satu. Tekan **Enter** setiap selesai ngetik satu baris:

```bash
# 1. Menjadikan folder ini sebagai project Git
git init

# 2. Memasukkan semua file dan kode kamu (termasuk readme & gitignore)
git add .

# 3. Menyimpan status kode kamu dengan pesan khusus
git commit -m "feat: project akhir sistem percetakan OOP sempurna"

# 4. Mengubah nama branch utama biar standar internasional
git branch -M main

Kembali ke halaman GitHub yang tadi kamu biarkan terbuka. Copy link URL repository kamu (biasanya bentuknya https://github.com/username-lu/Tugas-P1-Percetakan.git).
Ketik perintah ini di CMD (jangan lupa ganti link-nya dengan yang kamu copy tadi):

# 5. Menghubungkan project lokal kamu ke GitHub
git remote add origin https://github.com/username-kamu/Tugas-P1-Percetakan.git

# 6. Mengunggah semua kode ke GitHub
git push -u origin main
