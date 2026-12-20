# Analisis Event Handling — TP19 / AP26

**Nama:** [Isi nama]  
**NIM:** [Isi NIM]  
**Kelas:** [Isi kelas]  
**Tanggal:** [Isi tanggal]

> Draf ini perlu kamu baca, cocokkan dengan hasil menjalankan project, lalu tulis ulang dengan pemahamanmu sendiri sebelum ditempel ke Google Docs.

## 1. Model event JavaFX: source, event, handler, dan registrasi

Dalam JavaFX, event adalah kejadian yang berlangsung pada komponen antarmuka, misalnya pengguna menekan tombol, mengklik kartu, atau menekan tombol keyboard. Source adalah node atau komponen yang menjadi asal kejadian. Event object membawa informasi tentang kejadian tersebut, sedangkan handler adalah kode yang dijalankan untuk merespons kejadian. Registrasi adalah proses menghubungkan handler dengan source agar JavaFX mengetahui kode mana yang harus dijalankan.

Contoh pertama terdapat pada tombol Simpan. Node `saveButton` menjadi source dan menghasilkan `ActionEvent` ketika ditekan. FXML mendaftarkan handler melalui `onAction="#handleSave"`. Method `handleSave(ActionEvent event)` menerima objek event, walaupun pada implementasi ini keputusan penyimpanan terutama menggunakan isi form. Contoh kedua terdapat pada kartu karakter. Setiap kartu memasang `setOnMouseClicked`. Objek `MouseEvent` menyediakan informasi seperti jumlah klik melalui `getClickCount()`. Informasi itu digunakan untuk membedakan klik biasa dan klik ganda. Contoh ketiga terdapat pada `nameField`. FXML memasang `onKeyPressed="#handleNameKey"`. Objek `KeyEvent` menyediakan kode tombol melalui `getCode()`, sehingga controller dapat mengenali `KeyCode.ESCAPE` dan `KeyCode.ENTER`.

## 2. Perbandingan FXML, setOnXxx, dan addEventHandler

Pendaftaran melalui FXML dilakukan dengan atribut seperti `onAction` atau `onKeyPressed`. Cara ini membuat hubungan antara node dan method terlihat di file tampilan. Cara `setOnXxx`, misalnya `setOnMouseClicked`, dipanggil dari kode Java dan memasang satu handler untuk properti event tertentu pada node. Cara `addEventHandler` menambahkan handler ke daftar handler untuk tipe event tertentu sehingga dapat berdampingan dengan handler lain.

Pada percobaan ketika `setOnAction` dipasang lagi pada node yang sudah memiliki handler, handler sebelumnya dapat tergantikan karena properti `onAction` hanya menyimpan satu handler. Akibatnya, aksi Simpan yang sebelumnya didaftarkan melalui FXML dapat berhenti dipanggil. `addEventHandler(ActionEvent.ACTION, handler)` tidak mengganti handler properti tersebut, melainkan menambahkan handler ke mekanisme dispatch event. Karena itu, kedua handler dapat tetap terdaftar. Dalam project ini tombol Simpan didaftarkan satu kali melalui FXML agar tidak terjadi pendaftaran ganda yang membingungkan.

## 3. Event capturing dan bubbling

JavaFX mengirim event melalui rantai node. Pada fase capturing, event bergerak dari node akar menuju target. Pada fase bubbling, event bergerak kembali dari target menuju node induk. Misalnya kartu karakter berada di dalam `FlowPane`, yang berada di dalam layout utama. Jika handler klik dipasang pada kartu dan pada `FlowPane` atau `VBox` pembungkus, klik pada kartu pertama-tama mencapai target kartu dan kemudian dapat diteruskan ke parent pada fase bubbling. Karena itu, satu klik dapat ditangani oleh handler kartu dan handler parent.

`consume()` tepat digunakan ketika suatu handler memang harus menghentikan pemrosesan event lebih lanjut, misalnya tombol Escape sudah digunakan untuk mereset form dan event itu tidak perlu ditangani oleh parent. Risikonya adalah handler lain yang membutuhkan event tersebut tidak akan menerima event yang sudah dikonsumsi. Karena itu, `consume()` tidak seharusnya dipakai tanpa alasan yang jelas.

## 4. EventHandler dan ChangeListener

`EventHandler` merespons kejadian seperti klik tombol, klik mouse, atau penekanan tombol keyboard. `ChangeListener` mengamati perubahan nilai suatu observable property. Counter nama memakai `ChangeListener` pada `nameField.textProperty()` karena counter harus berubah setiap kali teks berubah, tidak hanya ketika tombol ditekan. Listener juga terpanggil saat `nameField.clear()` dipanggil dari kode karena `clear()` mengubah nilai text property. Perubahan property tetap diamati, baik berasal dari input pengguna maupun instruksi program.

Tombol Simpan yang nonaktif bukan pengganti `validateName`. Status disabled membantu antarmuka mencegah klik ketika nama kosong, tetapi validasi tetap diperlukan pada method penyimpanan sebagai perlindungan aturan input. Method validasi juga membuat aturan nama dapat diperiksa ketika proses penyimpanan dipanggil dari jalur lain, bukan hanya melalui klik tombol.

## 5. Pembagian tanggung jawab MVC untuk filter dan hapus

View terdiri dari FXML dan node antarmuka. View menyediakan `filterCombo`, kartu karakter, tombol Hapus, label jumlah, dan label detail. View tidak menentukan sendiri bagaimana data dicari atau dihapus. Controller menghubungkan interaksi pengguna dengan Model. Ketika filter berubah, `handleFilter` membaca pilihan dari `filterCombo`, mengubahnya menjadi `CharacterType`, lalu meminta Model melalui `findByType(type)`. Controller kemudian mengirim hasilnya ke proses tampilan kartu.

Pada fitur Hapus, Controller memeriksa apakah ada nama karakter terpilih, kemudian memanggil `characterManager.removeCharacter(selectedCharacterName)`. Controller tidak menghapus elemen dari list internal secara langsung. Pencarian per role dan penghapusan berada di Model karena keduanya merupakan operasi terhadap data karakter dan aturan pengelolaan data. Pemusatan operasi tersebut membuat Controller tidak perlu mengetahui struktur penyimpanan internal. Jika cara penyimpanan kelak berubah, misalnya dari list menjadi database, perubahan utama dapat dilakukan di Model tanpa memindahkan aturan data ke Controller.

## 6. Urutan klik Simpan dan kompromi desain

Alur penyimpanan dimulai ketika pengguna menekan tombol Simpan. Tombol menjadi source dan JavaFX menghasilkan `ActionEvent`. Handler `handleSave` menerima event, membaca nama, role, dan level dari form, lalu menjalankan `validateName`. Jika input tidak valid, proses dihentikan dan pesan ditampilkan. Jika valid, Controller membuat objek `Character` dan memanggil `characterManager.addCharacter`. Model memeriksa duplikasi nama dan menambahkan karakter jika nama belum digunakan. Setelah Model menyatakan berhasil, Controller mereset form, membersihkan pilihan kartu, menerapkan filter saat ini, dan menampilkan kembali daftar karakter. Dengan demikian, kartu baru muncul berdasarkan data terbaru.

Kompromi pertama adalah penggunaan `setStyle` langsung di Controller untuk membedakan kartu normal, hover, dan terpilih. Cara ini mudah untuk prototipe, tetapi mencampurkan keputusan presentasi dengan kode controller. Pada tahap TP22, CSS diharapkan memindahkan aturan tampilan ke stylesheet sehingga Controller cukup menambah atau menghapus style class. Kompromi kedua adalah Controller memanggil Model secara langsung melalui objek `CharacterManager`. Untuk aplikasi kecil, cara ini sederhana dan mudah dipahami. Pada tahap database, akses data diharapkan dipisahkan lebih lanjut melalui repository atau service agar Controller tidak bergantung pada detail penyimpanan. Pemisahan tersebut akan memudahkan pengujian dan pergantian penyimpanan data.

## Catatan sebelum dikumpulkan

Lengkapi identitas, pastikan nama method dan contoh sesuai versi kode yang kamu jalankan, tambahkan hasil pengujian asli, dan jangan mengaku telah melakukan pengujian yang belum dilakukan.
