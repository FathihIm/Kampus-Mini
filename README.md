```text
Fathih Imola Satria 202510370110319
Muhammad Rajendra Alfaruq 202510370110314
```
# Kamus Mini Inggris-Indonesia

Kamus Mini Inggris-Indonesia adalah aplikasi desktop sederhana yang menerapkan HashMap untuk menerjemahkan kosakata, dengan kata input yang ingin diterjemahkan sebagai "key" dan kata terjemahannya sebagai "value" yang akan menjadi output-nya. Tampilan UI-nya bertema dinamis yang terinspirasi dari serial tokusatsu Super Sentai: **Kaizoku Sentai Gokaiger** untuk arah Inggris ke Indonesia dan **Ressha Sentai ToQger** untuk arah Indonesia ke Inggris.

## Tujuan

- Menerapkan `java.util.HashMap<String, String>` untuk pencarian kata cepat (rata-rata O(1)).
- Melatih pembuatan *custom exception* dan penanganannya.
- Membangun GUI dengan Java Swing.

## Penerapan HashMap

Aplikasi menggunakan dua buah HashMap. Pada arah Inggris ke Indonesia, key berisi kata bahasa Inggris dan value berisi artinya dalam bahasa Indonesia. Pada arah Indonesia ke Inggris, key berisi kata bahasa Indonesia dan value berisi padanannya dalam bahasa Inggris. Dengan dua map terpisah, pencarian di kedua arah sama-sama cepat tanpa perlu menelusuri seluruh data.

Data kosakata disimpan sebagai daftar pasangan kata di kelas `DaftarKosakata`, berisi 105 pasangan yang beragam, mulai dari alam, hewan, tempat, warna, kata sifat, kata kerja, hingga istilah akademik dan teknologi. Dari daftar itulah kedua HashMap dibentuk melalui method `tambahEntri()`, yang otomatis mengisi kedua arah sekaligus dan mengubah semua kata menjadi huruf kecil. Saat objek `AplikasiKamus` dibuat, jumlah entri diperiksa dan harus minimal 100. Jika tidak terpenuhi, program akan menghentikan proses dengan pesan kesalahan (`IllegalStateException`).

## Penanganan Exception

- `KataTidakDitemukanException` (custom exception) dilempar oleh `AplikasiKamus.terjemahkan()` ketika kata tidak ada di kamus, lalu ditampilkan sebagai dialog peringatan.
- `IllegalArgumentException` digunakan ketika kolom input kosong.
- Input dinormalisasi dengan `trim()` dan `toLowerCase()` sehingga pencarian tidak sensitif terhadap huruf besar/kecil.

## Struktur Proyek

```
KamusMini/
├── src/
│   ├── KataTidakDitemukanException.java
│   ├── DaftarKosakata.java
│   ├── AplikasiKamus.java
│   └── TampilanKamus.java
├── Screenshots/
└── README.md
```

| File | Fungsi |
|------|--------|
| `KataTidakDitemukanException.java` | Custom exception untuk kata yang tidak ditemukan |
| `DaftarKosakata.java` | Menyimpan daftar kosakata dan mengisi kedua HashMap |
| `AplikasiKamus.java` | Logika utama kamus, validasi minimal 100 entri, dan method `main` |
| `TampilanKamus.java` | Antarmuka grafis (GUI) berbasis Java Swing |

## Fitur Utama

- Pilihan arah terjemahan (`JComboBox`): **Inggris -> Indonesia** dan **Indonesia -> Inggris**.
- Kolom input dengan dukungan tombol **Enter**.
- Tombol **Terjemahkan** dan tombol **Reset** untuk membersihkan input dan hasil.
- Area hasil non-editable yang menampilkan terjemahan.
- Dialog peringatan ketika kata tidak ditemukan atau input kosong.
- Tema tampilan berubah otomatis mengikuti arah terjemahan:
  - **Inggris -> Indonesia**: tema gelap dengan aksen merah dan emas (Kaizoku Sentai Gokaiger).
  - **Indonesia -> Inggris**: tema terang dengan aksen warna pelangi dan rel kereta (Ressha Sentai ToQger).
- Saat arah diganti, kata input dan hasil terjemahan otomatis ditukar.
- Footer menampilkan jumlah kosakata yang tersedia.

## Cara Menjalankan

Pastikan JDK (Java 8 atau lebih baru) sudah terpasang.

```bash
cd KamusMini/src
javac *.java
java AplikasiKamus
```

## Screenshots

Dark mode:

![Screenshot output (Inggris -> Indonesia)](Screenshots/Screenshot%202026-12-08%20113415.png)

Light mode:

![Screenshot output (Inggris -> Indonesia)](Screenshots/Screenshot%202026-12-08%20113433.png)

Inggris -> Indonesia:

![Screenshot output (Inggris -> Indonesia)](Screenshots/Screenshot%202026-12-08%20113522.png)

Indonesia -> Inggris:

![Screenshot output (Indonesia -> Inggris)](Screenshots/Screenshot%202026-12-08%20113450.png)

Data tidak ditemukan (exception):

![Screenshot output tidak ditemukan (exception)](Screenshots/Screenshot%202026-12-08%20113543.png)

## Pembuat

UMM | Copyright by UMM 2026 | Fathih Imola Satria & Muhammad Rajendra Alfaruq
