# 📦 Warehouse Management System (CLI)

Sistem Persediaan Gudang berbasis *Command Line Interface* (CLI) yang dibangun menggunakan bahasa Java. Aplikasi ini dirancang untuk memanajemen logistik perangkat jaringan, seperti *router* dan *switch*, secara interaktif.

## 🚀 Fitur Utama
Sistem ini beroperasi di dalam sebuah *loop* interaktif, memungkinkan *user* untuk terus melakukan transaksi logistik tanpa terputus. Terdapat tiga fitur utama:
1. **[IN] Restock:** Menambahkan kuantitas barang baru ke dalam sistem.
2. **[OUT] Dispatch:** Mengeluarkan barang dengan sistem validasi (mencegah *minus stock*).
3. **[INFO] Stock Check:** Menampilkan status dan sisa stok barang secara *real-time*.

## 🏗️ Arsitektur & Pola Desain
Program ini mematuhi prinsip **SOLID** (terutama *Single Responsibility* dan *Open/Closed Principle*) dan mengimplementasikan *Design Patterns* berikut:
* **Strategy Pattern**: Fungsionalitas logistik dipecah menjadi *class* terpisah dengan tanggung jawab spesifik.
* **Factory Pattern**: Bertugas menginisialisasi objek strategi secara dinamis berdasarkan *input* dari *user*, memisahkan logika pembuatan objek dari program utama.

## 👨‍💻 Identitas Developer
* **Nama** : Rio Nugraha Putra
* **NIM** : 24552011060
* **Kelas** : TIF RP 24E CNS
* **Tugas** : UTS Pemrograman Berorientasi Objek 2