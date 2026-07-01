# ApotekApp — Form Data Obat (NetBeans + MySQL)

## Struktur Proyek
```
ApotekApp/
├── src/
│   ├── model/
│   │   └── Obat.java             ← Entity/model data obat
│   ├── dao/
│   │   └── ObatDAO.java          ← CRUD ke database
│   ├── util/
│   │   └── DatabaseConnection.java ← Koneksi MySQL
│   └── view/
│       └── FormObat.java         ← Form Swing utama (UI)
└── db_apotek.sql                 ← Script buat database & tabel
```

## Langkah Setup di NetBeans

### 1. Buat Database
- Buka DBeaver / phpMyAdmin / MySQL Workbench
- Jalankan file `db_apotek.sql`
- Database `db_apotek` dan tabel `obat` otomatis terbuat beserta data contoh

### 2. Buat Proyek NetBeans
1. File → New Project → Java → Java Application
2. Project Name: `ApotekApp`
3. Hapus centang "Create Main Class"

### 3. Buat Package & Salin File
Buat 4 package di folder `src`:
- `model` → salin `Obat.java`
- `dao` → salin `ObatDAO.java`
- `util` → salin `DatabaseConnection.java`
- `view` → salin `FormObat.java`

### 4. Tambahkan Library MySQL Connector
1. Klik kanan proyek → Properties → Libraries → Add JAR/Folder
2. Tambahkan `mysql-connector-j-8.x.x.jar`
   - Download di: https://dev.mysql.com/downloads/connector/j/
   - Pilih Platform Independent → .zip → ekstrak → ambil file .jar

### 5. Sesuaikan Koneksi di `DatabaseConnection.java`
```java
private static final String URL      = "jdbc:mysql://localhost:3306/db_apotek";
private static final String USER     = "root";
private static final String PASSWORD = "";  // ← isi password MySQL kamu
```

### 6. Set Main Class & Jalankan
1. Klik kanan proyek → Properties → Run → Main Class → Browse
2. Pilih `view.FormObat`
3. Klik Run (F6)

## Fitur Aplikasi
- **Tambah** data obat baru
- **Update** data obat yang dipilih dari tabel
- **Hapus** data dengan konfirmasi
- **Cari** berdasarkan kode atau nama obat
- **Bersihkan** form input
- Validasi input (format tanggal, angka, field wajib)
- Format harga Rupiah otomatis di tabel

## Field Data Obat
| Field       | Tipe          | Keterangan                          |
|-------------|---------------|-------------------------------------|
| Kode        | VARCHAR(10)   | Primary key, unik                   |
| Nama        | VARCHAR(100)  | Nama obat                           |
| Jenis       | VARCHAR(30)   | Tablet/Kapsul/Sirup/Salep/dll       |
| Stok        | INT           | Jumlah stok (angka positif)         |
| Harga       | DECIMAL(15,2) | Harga satuan dalam Rupiah           |
| Kadaluarsa  | DATE          | Format input: dd-MM-yyyy            |
