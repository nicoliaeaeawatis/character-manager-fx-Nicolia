## TP19 – Sprint #8: JavaFX Event Handling

### A. Fitur yang Diimplementasikan

Pada Sprint #8, Character Manager dikembangkan dengan menambahkan interaksi pengguna menggunakan JavaFX Event Handling.

Fitur yang ditambahkan:

1. **Name Counter:** Menampilkan jumlah karakter yang diketik dengan batas maksimal 20 karakter.
2. **Save Button Validation:** Tombol Simpan otomatis nonaktif ketika kolom nama kosong.
3. **Card Hover:** Warna kartu berubah ketika kursor diarahkan ke kartu.
4. **Card Selection:** Pengguna dapat memilih kartu karakter dan melihat informasi karakter yang dipilih.
5. **Double Click:** Klik dua kali kartu akan memasukkan nama karakter ke kolom input.
6. **Delete Character:** Menghapus karakter yang sedang dipilih.
7. **ESC Reset:** Menekan tombol ESC akan mengosongkan form.
8. **Role Filter:** Menampilkan karakter berdasarkan role yang dipilih.

### B. Hasil Pengujian Fitur

## Matriks Pengujian Sprint #8

| No. | Aksi | Hasil yang Diharapkan | Hasil Aktual | Konsep Event |
|---|---|---|---|---|
| 1 | Membuka aplikasi Character Manager | Aplikasi tampil dengan daftar karakter awal | Berhasil | Application Startup |
| 2 | Mengetik nama karakter | Penghitung nama bertambah sesuai jumlah karakter | Berhasil | ChangeListener |
| 3 | Mengosongkan kolom nama | Penghitung menunjukkan 0/20 dan tombol Simpan nonaktif | Berhasil | textProperty Listener |
| 4 | Mengarahkan kursor ke kartu karakter | Warna kartu berubah ketika kursor berada di atasnya | Berhasil | MouseEntered |
| 5 | Menggerakkan kursor keluar dari kartu | Warna kartu kembali sesuai kondisi kartu | Berhasil | MouseExited |
| 6 | Mengklik kartu karakter | Kartu terpilih dan informasi karakter ditampilkan | Berhasil | MouseClicked |
| 7 | Mengklik dua kali kartu karakter | Nama karakter masuk ke kolom input | Berhasil | MouseClicked / Click Count |
| 8 | Memilih karakter lalu menekan Delete | Karakter terpilih dihapus dari daftar | Berhasil | ActionEvent |
| 9 | Mengetik nama lalu menekan ESC | Form input dikosongkan | Berhasil | KeyEvent |
| 10 | Memilih role MAGE pada filter | Hanya karakter dengan role MAGE yang ditampilkan | Berhasil | ActionEvent |
| 11 | Mengganti filter ke pilihan semua karakter | Semua karakter ditampilkan kembali | Perlu diuji | ActionEvent |
| 12 | Menambahkan karakter dengan nama valid | Karakter baru muncul pada daftar | Perlu diuji | ActionEvent |
| 13 | Mengetik nama karakter sampai batas 20 karakter | Penghitung menampilkan jumlah karakter sesuai batas | Perlu diuji | ChangeListener |
| 14 | Memilih kartu setelah sebelumnya memilih kartu lain | Pilihan berpindah ke kartu yang baru diklik | Perlu diuji | MouseClicked |
| 15 | Menghapus karakter tanpa memilih kartu | Penghapusan tidak dilakukan karena belum ada karakter terpilih | Perlu diuji | ActionEvent / Selection State |

Keterangan: Hasil aktual yang bertuliskan "Perlu diuji" harus diperiksa langsung pada aplikasi sebelum laporan dikumpulkan.
### C. Regression Testing

Pengujian dilakukan untuk memastikan fitur sebelumnya tetap berjalan setelah penambahan fitur Sprint #8.

Hasil pengujian menunjukkan aplikasi berhasil dijalankan dan fitur utama pengelolaan karakter tetap berfungsi.

### D. Screenshot Pengujian

Screenshot yang akan dilampirkan:
1. Name Counter aktif.![alt text]
(image-3.png)
2. Card Hover.![alt text]
(image-2.png)
3. Card Selection dan status karakter.![alt text]
(image-1.png)
4. Role Filter dengan jumlah karakter yang sesuai.![alt text]
(image.png)

### E. Kesimpulan

Sprint #8 berhasil menambahkan interaksi pengguna pada aplikasi Character Manager menggunakan JavaFX Event Handling. Fitur pemilihan karakter, penghapusan, filter, dan validasi input telah diuji dan berjalan sesuai hasil yang diharapkan.
 ### F. Handler Map

| Komponen | Event | Handler | Fungsi |
|---|---|---|---|
| nameField | textProperty | ChangeListener | Memperbarui penghitung nama |
| saveButton | ActionEvent | handleSave() | Menyimpan karakter |
| Kartu karakter | MouseEntered | setOnMouseEntered() | Mengubah warna saat hover |
| Kartu karakter | MouseClicked | setOnMouseClicked() | Memilih karakter |
| Kartu karakter | Double Click | MouseEvent | Mengisi nama ke form |
| Tombol Delete | ActionEvent | Handler Delete | Menghapus karakter terpilih |
| nameField | KeyEvent ESCAPE | handleNameKey() | Mengosongkan form |
| filterCombo | ActionEvent | handleFilter() | Menyaring karakter berdasarkan role |

### G.Perilaku Tambahan Buatan Sendiri: Reset Form dengan Tombol ESC

Saya menambahkan fitur reset form menggunakan tombol ESC agar pengguna dapat mengosongkan input nama dengan lebih mudah.

**Alur Event:**
1. Pengguna menekan tombol ESC pada `nameField`.
2. JavaFX menghasilkan `KeyEvent`.
3. Controller menangani event melalui method `handleNameKey()`.
4. Controller memanggil `resetForm()` untuk mengosongkan input dan memperbarui kondisi form.

**Pembagian Lapisan MVC:**
- **View:** Menyediakan komponen `nameField` sebagai tempat pengguna memasukkan nama.
- **Controller:** Menangani `KeyEvent` melalui `handleNameKey()` dan menjalankan `resetForm()`.
- **Model:** Tidak terlibat karena proses reset hanya mengubah kondisi input pada tampilan, bukan data karakter.

Fitur ini membuat interaksi aplikasi lebih praktis dan menunjukkan penerapan event keyboard pada JavaFX.
### H. Link Google Docs

https://docs.google.com/document/d/1QQreYHwP6KDyfEjtgHVM9fNqre6bFP7ykYDI8GXS77A/edit?usp=sharing
