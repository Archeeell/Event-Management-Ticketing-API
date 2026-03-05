# 🎟️ Tugas 2 OOP - Sistem Manajemen Event dan Ticketing

Dokumen ini berisi panduan teknis mengenai cara menyiapkan, menjalankan, dan menguji aplikasi API Sistem Manajemen Event dan Ticketing menggunakan IntelliJ IDEA dan Postman.

---

## 🛠️ Prasyarat (Prerequisites)
Sebelum menjalankan aplikasi, pastikan perangkat Anda telah terinstal software berikut:
1. **Java Development Kit (JDK 11)**
2. **IntelliJ IDEA** (Sistem IDE Utama)
3. **Postman** (Untuk pengujian endpoint API)

---

## 🚀 Cara Menjalankan Kode Program (How to Run)

Ikuti langkah-langkah di bawah ini untuk mengeksekusi server aplikasi:

### 1. Jalankan Melalui IntelliJ IDEA (Rekomendasi)
* Buka IntelliJ IDEA, pilih **Open**, dan arahkan ke folder root proyek (`tugas2-oop-d-kelompok4`).
* Pastikan Project SDK sudah diatur ke **JDK 11**.
* Masuk ke folder direktori `src/App.java`.
* Klik ikon **Run** (segitiga hijau ▶️) di sebelah fungsi `public static void main` untuk menyalakan server.

### 2. Jalankan Melalui Terminal / Command Prompt
Jika ingin menjalankan secara manual via terminal, masuk ke folder `src/` terlebih dahulu, lalu jalankan perintah berikut:

* **Kompilasi Kode:**
  ```bash
  # Windows
  javac -cp ".;../lib/*" App.java server/*.java database/*.java

  # Linux/Mac
  javac -cp ".:../lib/*" App.java server/*.java database/*.java
  Menjalankan Server:
=- Menjalankan Server: -=
Bash
# Windows
java -cp ".;../lib/*" App

# Linux/Mac
java -cp ".:../lib/*" App

Jika server berhasil menyala, akan muncul pesan log di konsol:SERVER BERHASIL DINYALAKAN di URL Lokal: http://localhost:8080

📋 Daftar Rute & Endpoint API (Untuk Pengujian Postman)
Aplikasi ini berjalan di port 8080 secara default (http://localhost:8080). Berikut adalah seluruh daftar endpoint API kelompok kami yang siap diuji di Postman:

👤 1. Fitur Manajemen UserMethodEndpointKeteranganGET/api/usersMengambil seluruh data userGET/api/users/{id}Mengambil data user berdasarkan IDPOST/api/usersMenambahkan/Registrasi user baru

🏢 2. Fitur Manajemen VenueMethodEndpointKeteranganGET/api/venuesMengambil seluruh data tempat/venueGET/api/venues/{id}Mengambil data venue berdasarkan IDPOST/api/venuesMenambahkan data venue baru

🎤 3. Fitur Manajemen EventMethodEndpointKeteranganGET/api/events/price-summaryMengambil ringkasan harga tiket eventGET/api/eventsMengambil seluruh data eventGET/api/events/{id}Mengambil data event berdasarkan IDPOST/api/eventsMenambahkan data event baru

🎫 4. Fitur Transaksi TiketMethodEndpointKeteranganGET/api/ticketsMengambil seluruh data transaksi tiketGET/api/tickets/{id}Mengambil detail tiket berdasarkan IDPOST/api/ticketsMelakukan pembelian tiket baruPUT/api/tickets/{id}/refundMelakukan proses pengembalian dana (refund)
