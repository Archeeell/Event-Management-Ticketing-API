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