# CONTRACT: Character Manager v0.7 (Sprint #7 - Tim MVC)

Kesepakatan antarperan. Jika ada perubahan, update file ini lebih dulu.

## 1. Struktur Package

| Lapisan | Lokasi |
|---|---|
| Model | `com.unpri.charactermanager.model` |
| View | `src/main/resources/com/unpri/charactermanager/view/CharacterView.fxml` |
| Controller | `com.unpri.charactermanager.view.CharacterController` |
| Main | `com.unpri.charactermanager.CharacterManagerApp` |

## 2. Model (Model Manager)

Disalin dari v0.6 tanpa mengubah aturan. Tidak ada `import javafx.*` atau `javax.swing.*`.

**CharacterType (enum):** `WARRIOR`, `MAGE`, `ARCHER`

**Character:** `name`, `type`, `level`, `hitPoints`, `attack`, `mana`

Aturan di konstruktor `Character`:
- Nama wajib diisi (tidak boleh kosong).
- Role wajib dipilih.
- Level harus 1 sampai 99.
- MAGE tidak boleh memiliki level di atas 60.

Method `CharacterManager` yang dipakai Controller:

| Method | Return | Keterangan |
|---|---|---|
| `addCharacter(Character c)` | `void` | Menambah karakter. Melempar `IllegalArgumentException` jika null, nama sudah dipakai, atau sudah 20 karakter |
| `isNameTaken(String name)` | `boolean` | Cek nama, tanpa membedakan huruf besar/kecil |
| `getAllCharacters()` | `ArrayList<Character>` | Salinan daftar karakter |
| `getTotalCharacters()` | `int` | Jumlah karakter |
| `getAverageLevel()` | `double` | Rata-rata level, **0 jika kosong** |

## 3. View (View Manager)

Root `BorderPane`, `fx:controller="com.unpri.charactermanager.view.CharacterController"`. Tanpa logika di FXML.

| fx:id | Tipe | Fungsi |
|---|---|---|
| `nameField` | TextField | Input nama, `onAction="#handleSave"` |
| `typeCombo` | ComboBox | Pilih role |
| `levelSpinner` | Spinner | Input level (editable) |
| `messageLabel` | Label | Pesan validasi/sukses |
| `saveButton` | Button | `onAction="#handleSave"` |
| `resetButton` | Button | `onAction="#handleReset"` |
| `cardsBox` | VBox | Area kartu karakter (di dalam ScrollPane) |
| `countLabel` | Label | Jumlah karakter (header) |
| `averageLabel` | Label | Rata-rata level (bar status) |
| `statusLabel` | Label | Bar status |

## 4. Controller (Controller Manager)

| Method | Keterangan |
|---|---|
| `setManager(CharacterManager m)` | Dipanggil `CharacterManagerApp` setelah FXML dimuat |
| `initialize()` | Mengisi ComboBox dan Spinner (1 sampai 99) |
| `handleSave()` | Validasi format input, panggil Model, tampilkan pesan, lalu `refreshList()` |
| `handleReset()` | Mengosongkan form dan pesan |
| `refreshList()` | Membangun ulang kartu, jumlah, dan rata-rata level |

Controller hanya mengatur alur. Validasi format nama (huruf/angka/spasi, maksimal 20 karakter, tanpa dua spasi berurutan) dan parsing level adalah validasi input UI. Aturan domain (level, batas MAGE, nama unik, batas 20 karakter) tetap di Model, dan pesan error-nya ditampilkan Controller lewat `messageLabel`.

## 5. Aturan Kerja

- Branch: `feature/model`, `feature/view`, `feature/controller`.
- Dilarang commit langsung ke `main` (kecuali README, CONTRACT, dan `.gitignore`).
- Commit memakai Conventional Commits.
- Merge ke `main` setelah 1 approval.