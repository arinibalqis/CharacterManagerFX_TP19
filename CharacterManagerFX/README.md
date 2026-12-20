# Character Manager v0.8 — TP19 / AP26

**Mata Kuliah: Java Visual (SIH-6406)  
**Tugas: TP19 — Character Manager Sprint #8  
**Topik: Event Handling: Mouse, Key, Listener & Analisis MVC  
**Nama: Arini balqis 
**NIM: 253303621263
**Kelas: 3 Pagi B

---

## 1. Deskripsi Project

Character Manager v0.8 merupakan aplikasi desktop berbasis JavaFX yang digunakan untuk mengelola data karakter. Pada Sprint #8, aplikasi dikembangkan dengan menerapkan berbagai konsep Event Handling, seperti ActionEvent, MouseEvent, KeyEvent, ChangeListener, serta penerapan pola Model-View-Controller (MVC).

Tujuan pengembangan ini adalah membuat aplikasi yang mampu merespons interaksi pengguna dengan baik, menjaga pemisahan tanggung jawab antara Model, View, dan Controller, serta meningkatkan pengalaman pengguna.

## 2. Teknologi yang Digunakan

- Java JDK 21
- JavaFX 21
- FXML
- Maven
- Visual Studio Code
- Git dan GitHub
- Model-View-Controller (MVC)

## 3. Struktur Project


CharacterManagerFX/
│
├── pom.xml
├── README.md
│
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── unpri/
        │           └── charactermanager/
        │               ├── CharacterManagerApp.java
        │               ├── model/
        │               │   ├── Character.java
        │               │   ├── CharacterManager.java
        │               │   └── CharacterType.java
        │               └── view/
        │                   └── CharacterController.java
        │
        └── resources/
            └── com/
                └── unpri/
                    └── charactermanager/
                        └── view/
                            └── CharacterView.fxml
```

## 4. Cara Menjalankan Aplikasi

Pastikan Java JDK 21 dan Maven sudah terpasang.

Buka terminal pada folder project, kemudian jalankan:

```bash
mvn clean javafx:run
```

## 5. Implementasi Fitur TP19

### A. Name Counter dan ChangeListener

Aplikasi menggunakan ChangeListener pada `nameField.textProperty()` untuk mendeteksi perubahan teks secara otomatis.

Fungsi:
- Memperbarui jumlah karakter dengan format n/20.
- Menonaktifkan tombol Simpan ketika nama kosong.
- Menghapus pesan error ketika pengguna mulai mengetik.
- Memperbarui tampilan secara otomatis ketika teks berubah.

### B. Mouse Event pada Character Card

Setiap kartu karakter memiliki tiga interaksi mouse:

- `setOnMouseEntered()` untuk memberikan efek hover.
- `setOnMouseExited()` untuk mengembalikan tampilan kartu.
- `setOnMouseClicked()` untuk memilih atau membatalkan pilihan karakter.

Efek hover tidak boleh menghilangkan tampilan kartu yang sedang dipilih.

### C. Keyboard Event

Aplikasi menggunakan KeyEvent untuk mendeteksi tombol Escape pada kolom nama.

Ketika pengguna menekan Escape, aplikasi menjalankan `resetForm()` untuk mengosongkan form.

### D. Filter Character Type

Filter role menggunakan method `findByType()` dari Model.

Controller hanya menerima pilihan pengguna dan meminta Model melakukan pencarian karakter berdasarkan tipe.

Header menampilkan jumlah karakter dengan format:

`n dari total`

Method `handleFilter()` juga menggunakan pemeriksaan null untuk menghindari NullPointerException.

### E. Double Click

Klik ganda pada kartu karakter digunakan untuk menyalin nama karakter ke `nameField` dan memindahkan fokus ke kolom nama.

### F. Delete Character

Tombol Hapus hanya aktif ketika terdapat karakter yang dipilih.

Proses penghapusan dilakukan melalui method:

`removeCharacter(String)`

Pengelolaan data tetap menjadi tanggung jawab Model, bukan Controller.

## 6. Peta Event Handler

| Event | Node | Cara Mendaftar | Method |
|---|---|---|---|
| ActionEvent | saveButton | FXML onAction | handleSave() |
| ActionEvent | filterCombo | FXML onAction | handleFilter() |
| ActionEvent | deleteButton | FXML onAction | handleDelete() |
| ChangeListener | nameField | textProperty().addListener() | Name Listener |
| MouseEntered | Character Card | setOnMouseEntered() | Hover Handler |
| MouseExited | Character Card | setOnMouseExited() | Exit Handler |
| MouseClicked | Character Card | setOnMouseClicked() | Selection Handler |
| MouseClicked | Character Card | getClickCount() | Double Click Handler |
| KeyPressed | nameField | setOnKeyPressed() | handleNameKey() |

*Sesuaikan nama method dan cara registrasi dengan kode final yang digunakan.*

## 7. Tabel Pengujian TP19

| No. | Aksi Pengujian | Hasil yang Diharapkan | Hasil Nyata |
|---|---|---|---|
| 1 | Membuka aplikasi | Aplikasi tampil normal | Belum diuji |
| 2 | Mengetik nama karakter | Counter bertambah | Belum diuji |
| 3 | Menghapus seluruh nama | Counter menjadi 0/20 | Belum diuji |
| 4 | Mengetik setelah error | Pesan error hilang | Belum diuji |
| 5 | Mouse masuk ke kartu | Efek hover muncul | Belum diuji |
| 6 | Mouse keluar dari kartu | Efek hover hilang | Belum diuji |
| 7 | Klik kartu | Kartu menjadi terpilih | Belum diuji |
| 8 | Hover kartu terpilih | Status terpilih tetap terlihat | Belum diuji |
| 9 | Menekan Escape | Form dikosongkan | Belum diuji |
| 10 | Menyimpan nama kosong | Validasi menolak input | Belum diuji |
| 11 | Memilih filter role | Karakter sesuai role tampil | Belum diuji |
| 12 | Mengubah filter tanpa pilihan | Tidak terjadi NullPointerException | Belum diuji |
| 13 | Klik ganda kartu | Nama disalin ke nameField | Belum diuji |
| 14 | Tidak memilih karakter | Tombol Hapus nonaktif | Belum diuji |
| 15 | Menghapus karakter terpilih | Karakter dihapus melalui Model | Belum diuji |

## 8. Hasil Regresi v0.7

Pengujian regresi dilakukan untuk memastikan fitur versi sebelumnya tetap berfungsi setelah pengembangan TP19.

| Fitur | Hasil Pengujian | Perbaikan |
|---|---|---|
| Menampilkan daftar karakter | Belum diuji | - |
| Menambahkan karakter | Belum diuji | - |
| Validasi nama karakter | Belum diuji | - |
| Mencegah nama duplikat | Belum diuji | - |
| Menghitung rata-rata level | Belum diuji | - |
| Menghapus karakter | Belum diuji | - |

## 9. Screenshot Aplikasi

Masukkan empat screenshot asli aplikasi pada bagian ini.

### 9.1 Name Counter Aktif

[Masukkan screenshot counter nama aktif]

### 9.2 Character Card Hover

[Masukkan screenshot kartu saat mouse diarahkan]

### 9.3 Character Card Selected

[Masukkan screenshot kartu terpilih beserta detail karakter]

### 9.4 Filter Aktif

[Masukkan screenshot filter role dengan header n dari total]

## 10. Mini Challenge

**Nama fitur:** [Isi nama fitur tambahan yang benar-benar dibuat]

Fitur tambahan ini dikembangkan untuk meningkatkan interaksi pengguna dengan aplikasi Character Manager.

Pembagian tanggung jawab:

- **View:** Menampilkan komponen antarmuka dan menerima interaksi pengguna.
- **Controller:** Menerima event dan mengatur alur interaksi.
- **Model:** Mengelola data serta menjalankan aturan bisnis.

Event yang digunakan: [Isi jenis event sesuai implementasi].

Alasan pemilihan fitur: [Jelaskan manfaat fitur bagi pengguna].

## 11. Dokumentasi Google Docs

Dokumentasi analisis Event Handling TP19:

**Link Google Docs:** [https://docs.google.com/document/d/1qkmudu3XUuMk2VlbuuBY5DTZY7OnZ8_IbGZfZhE4r8Y/edit?usp=sharing]

Dokumentasi membahas:

1. Model Event JavaFX.
2. Perbandingan registrasi Event Handler.
3. Event Capturing dan Bubbling.
4. EventHandler dan ChangeListener.
5. Pembagian tanggung jawab MVC.
6. Alur proses tombol Simpan.

## 12. Riwayat Commit

Contoh tahapan commit:

```bash
git add .
git commit -m "feat(view): add TP19 FXML controls"

git add .
git commit -m "feat(controller): implement name listener and counter"

git add .
git commit -m "feat(controller): implement mouse hover and selection"

git add .
git commit -m "feat(model): implement character filtering"

git add .
git commit -m "feat(controller): implement keyboard and delete events"

git add .
git commit -m "docs: complete TP19 README and test documentation"
```

## 13. Kesimpulan

Pengembangan Character Manager v0.8 pada TP19 berfokus pada penerapan Event Handling menggunakan JavaFX.

Melalui penerapan ActionEvent, MouseEvent, KeyEvent, dan ChangeListener, aplikasi dapat merespons interaksi pengguna secara lebih dinamis.

Penerapan pola MVC membantu memisahkan tanggung jawab antarmuka, pengendalian interaksi, dan pengelolaan data sehingga struktur program menjadi lebih terorganisasi dan mudah dikembangkan.