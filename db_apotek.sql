-- ============================================================
--  Script SQL: db_apotek
--  Jalankan di DBeaver / phpMyAdmin / MySQL CLI
-- ============================================================

CREATE DATABASE IF NOT EXISTS db_apotek
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE db_apotek;

CREATE TABLE IF NOT EXISTS obat (
    kode        VARCHAR(10)    NOT NULL PRIMARY KEY,
    nama        VARCHAR(100)   NOT NULL,
    jenis       VARCHAR(30)    NOT NULL,
    stok        INT            NOT NULL DEFAULT 0,
    harga       DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
    kadaluarsa  DATE           NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ── Data contoh ─────────────────────────────────────────────
INSERT INTO obat (kode, nama, jenis, stok, harga, kadaluarsa) VALUES
('OBT001', 'Paracetamol 500mg',     'Tablet',  200, 2500.00,   '2026-12-31'),
('OBT002', 'Amoxicillin 500mg',     'Kapsul',  150, 8000.00,   '2026-06-30'),
('OBT003', 'OBH Combi Batuk',       'Sirup',    80, 25000.00,  '2025-09-15'),
('OBT004', 'Betadine Salep',        'Salep',    60, 18500.00,  '2027-03-01'),
('OBT005', 'Vitamin C 1000mg',      'Tablet',  300, 5000.00,   '2027-01-01');
