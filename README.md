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

| No. | Fitur | Hasil |
|---|---|---|
| 1 | Name Counter | Berhasil |
| 2 | Save Button Validation | Berhasil |
| 3 | Card Hover | Berhasil |
| 4 | Card Selection | Berhasil |
| 5 | Double Click | Berhasil |
| 6 | Delete Character | Berhasil |
| 7 | ESC Reset | Berhasil |
| 8 | Role Filter | Berhasil |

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
### G. Link Google Docs

[Analisis JavaFX Event Handling – TP19](https://docs.google.com/document/d/1QQreYHwP6KDyfEjtgHVM9fNqre6bFP7ykYDI8GXS77A/edit?usp=sharing)