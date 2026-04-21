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

💡 Jika server berhasil menyala, akan muncul pesan log di konsol: "SERVER BERHASIL DINYALAKAN di URL Lokal: http://localhost:8080"

📋 Daftar Rute & Endpoint API (Untuk Pengujian Postman)
Aplikasi ini berjalan di port 8080 secara default (http://localhost:8080). Berikut adalah seluruh daftar endpoint API kelompok kami yang siap diuji di Postman:

## 📋 List Request Endpoint API

### 👤 1. Fitur Manajemen User
* **Keterangan & Endpoint:**
  * Mengambil seluruh data user: `GET /api/users`
  * Mengambil data user berdasarkan ID: `GET /api/users/{id}`
  * Menambahkan/Registrasi user baru: `POST /api/users`
  * Mengedit data user berdasarkan ID: `PUT /api/users/{id}`

### 🏢 2. Fitur Manajemen Venue
* **Keterangan & Endpoint:**
  * Mengambil seluruh data venue: `GET /api/venues`
  * Mengambil data venue berdasarkan ID: `GET /api/venues/{id}`
  * Menambahkan data venue baru: `POST /api/venues`
  * Mengedit data venue berdasarkan ID: `PUT /api/venues/{id}`

### 🎤 3. Fitur Manajemen Event
* **Keterangan & Endpoint:**
  * Mengambil ringkasan harga tiket event: `GET /api/events/price-summary`
  * Mengambil seluruh data event: `GET /api/events`
  * Mengambil data event berdasarkan ID: `GET /api/events/{id}`
  * Menambahkan data event baru: `POST /api/events`
  * Mengedit data event berdasarkan ID: `PUT /api/events/{id}`

### 🎫 4. Fitur Transaksi Tiket
* **Keterangan & Endpoint:**
  * Mengambil seluruh data transaksi tiket: `GET /api/tickets`
  * Mengambil detail tiket berdasarkan ID: `GET /api/tickets/{id}`
  * Melakukan pembelian tiket baru: `POST /api/tickets`
  * Melakukan proses pengembalian dana (refund): `PUT /api/tickets/{id}/refund`

### 📊 5. Fitur Laporan
* **Keterangan & Endpoint:**
  * Mengambil laporan penjualan berdasarkan ID Event: `GET /api/reports/sales?eventId={id}`
  

## 📸 Dokumentasi Hasil Request Endpoint Postman
Berikut merupakan dokumentasi berupa screenshot postman dari setiap request yang dijalankan:

## 1. GET /api/users User
<img width="2872" height="1815" alt="1" src="https://github.com/user-attachments/assets/cabafc2f-c905-4787-95ee-0f4a605d7c74" />

## 2. GET /api/users/{id} User
<img width="2862" height="1802" alt="2" src="https://github.com/user-attachments/assets/775bc256-cd31-45e0-ab1c-4f99d8a22631" />

## 3. POST /api/users User
<img width="2867" height="1807" alt="3" src="https://github.com/user-attachments/assets/7630c0e8-96ff-4208-8877-3a2008c79fd1" />

## 4. PUT /api/users/{id} User
<img width="2870" height="1795" alt="4" src="https://github.com/user-attachments/assets/cc6ac4dd-1cea-4e2d-9861-3c75f2312968" />

## 5. GET /api/venues Venue
<img width="2870" height="1815" alt="5" src="https://github.com/user-attachments/assets/6ccf1f16-5bc5-44ae-8e93-0a84d2e7caf7" />

## 6. GET /api/venues/{id} Venue
<img width="2867" height="1800" alt="6" src="https://github.com/user-attachments/assets/8c0682b7-71c4-47c5-bc05-ef94e4ffaf27" />

## 7. POST /api/venues Venue
<img width="2865" height="1810" alt="7" src="https://github.com/user-attachments/assets/8cd35e4f-f828-457f-a278-6540e4efb411" />

## 8. PUT /api/venues/{id} Venue
<img width="2865" height="1807" alt="8" src="https://github.com/user-attachments/assets/e13747a0-af95-4dbf-8503-fc2eae6e1737" />

## 9. GET /api/events Event
<img width="2867" height="1812" alt="9" src="https://github.com/user-attachments/assets/c4574ca5-8dfb-40d7-b90d-b947391a0334" />

## 10. GET /api/events/{id} Event
<img width="2865" height="1810" alt="10" src="https://github.com/user-attachments/assets/cfff810a-b87e-4095-b6a2-b6d2288534bb" />

## 11. POST /api/events Event
<img width="2870" height="1807" alt="11" src="https://github.com/user-attachments/assets/bbfd463c-e927-4104-a96f-b32fe105f092" />

## 12. PUT /api/events/{id} Event
<img width="2870" height="1802" alt="12" src="https://github.com/user-attachments/assets/906211e2-0fed-4522-8ac2-7f6d31402745" />

## 13. GET /api/tickets Ticket
<img width="2867" height="1807" alt="13" src="https://github.com/user-attachments/assets/0a2d4ee4-015d-4911-91a2-2aab99db4c42" />

## 14. GET /api/tickets/{id} Ticket
<img width="2862" height="1800" alt="14" src="https://github.com/user-attachments/assets/6c973922-c925-46bd-bf47-5146337a6908" />

## 15. POST /api/tickets Ticket
<img width="2860" height="1795" alt="15" src="https://github.com/user-attachments/assets/4c26b49b-de16-44fc-855a-e05e2326acb8" />

## 16. PUT /api/tickets/{id}/refund Ticket
<img width="2875" height="1800" alt="16" src="https://github.com/user-attachments/assets/92f33dab-2544-4909-ad57-1ba67ac41001" />

## 17. GET /api/events/price-summary Report
<img width="2865" height="1810" alt="17" src="https://github.com/user-attachments/assets/b743e664-aada-4748-8fdd-4bb33a94efb8" />

## 18. GET /api/reports/sales?eventId={id} Report
<img width="2860" height="1810" alt="18" src="https://github.com/user-attachments/assets/e1a1af69-7ca4-4524-b37f-dd11d114fc15" />

## Struktur Folder Project

## Struktur Folder Project

```text
tugas2-oop-d-kelompok4
├── lib
│   ├── jackson-annotations-2.13.3.jar
│   ├── jackson-core-2.13.3.jar
│   ├── jackson-databind-2.13.3.jar
│   └── sqlite-jdbc-3.49.1.0.jar
│
├── postman
│   ├── collections
│   │   └── New Collection
│   │       └── New Request.request.yaml
│   └── globals
│       └── workspace.globals.yaml
│
├── src
│   ├── database
│   │   └── DatabaseManager.java
│   │
│   ├── exception
│   │   ├── EventNotFoundException.java
│   │   ├── RefundNotAllowedException.java
│   │   └── TicketSoldOutException.java
│   │
│   ├── handler
│   │   ├── EventHandler.java
│   │   ├── TicketHandler.java
│   │   ├── UserHandler.java
│   │   └── VenueHandler.java
│   │
│   ├── model
│   │   ├── Concert.java
│   │   ├── Event.java
│   │   ├── Refundable.java
│   │   ├── Seminar.java
│   │   ├── SportMatch.java
│   │   ├── Ticket.java
│   │   ├── User.java
│   │   └── Venue.java
│   │
│   ├── repository
│   │   ├── EventRepository.java
│   │   ├── TicketRepository.java
│   │   ├── UserRepository.java
│   │   └── VenueRepository.java
│   │
│   ├── server
│   │   ├── Request.java
│   │   ├── Response.java
│   │   ├── RouteHandler.java
│   │   └── Server.java
│   │
│   ├── service
│   │   ├── EventService.java
│   │   ├── TicketService.java
│   │   ├── UserService.java
│   │   └── VenueService.java
│   │
│   └── App.java
│
├── database.db
├── README.md
└── tugas2-oop-d-kelompok4.iml
```

## Pembagian Tugas Anggota

| Anggota | NIM | Tanggung Jawab |
|---------|------------|----------------|
| Archellyno | 2505551116 | Ekstrak dokumen, Database, Model, Exception, App.java, Postman Collection |
| Christopher | 2505551122 | Event Repository, Event Service, Event Handler |
| Ananta | 2505551006 | Ticket Repository, Ticket Service, Ticket Handler |
| Michell | 2505551020 | User Repository, User Service, User Handler |
| Refika | 2505551071 | Venue Repository, Venue Service, Venue Handler |
