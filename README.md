# Character Manager v0.7 (JavaFX)

Migrasi tampilan dari Swing (v0.6) ke JavaFX. Package `model` tidak diubah.

## Cara menjalankan

    mvn javafx:run

## Matriks uji input

| # | Input | Hasil yang diharapkan | Hasil nyata | Lapisan yang menangkap |
|---|---|---|---|---|
| 1 | Nama kosong, klik Simpan | Nama karakter wajib diisi. | | View (validateName) |
| 2 | Nama `Arjun@` | Nama hanya boleh berisi huruf, angka, dan spasi. | | View |
| 3 | Nama `arjuna` (Arjuna sudah ada) | Nama karakter sudah digunakan. | | Model (isNameTaken) lewat View |
| 4 | Nama `Ga  ndalf` (dua spasi) | Nama tidak boleh memiliki dua spasi berurutan. | | View |
| 5 | Nama `Gandalf`, level `abc` | Level harus berupa angka antara 1 sampai 99. | | View (NumberFormatException) |
| 6 | Nama `Gandalf`, level `0` | Level harus berada di antara 1 sampai 99. | | Model (IllegalArgumentException) |
| 7 | Nama `Gandalf`, level `100` | Level harus berada di antara 1 sampai 99. | | Model |
| 8 | Nama `Gandalf`, MAGE, level `70` | Karakter MAGE tidak boleh memiliki level di atas 60. | | Model |
| 9 | Nama `Gandalf`, MAGE, level `10` | Karakter berhasil ditambahkan!, kartu baru, penghitung 4 | | Lolos semua lapisan |
| 10 | Enter di kolom nama (nama valid) | Sama seperti klik Simpan | | FXML onAction |
| 11 | Nama `Al` (kasus buatan 1) | Diterima, karena v0.6 tidak punya batas minimum | | Tidak ditolak |
| 12 | Nama `Arjuna99` (kasus buatan 2) | Diterima, karena angka boleh | | Tidak ditolak |