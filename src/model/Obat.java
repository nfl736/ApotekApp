package model;

import java.math.BigDecimal;
import java.util.Date;

public class Obat {
    private String kode;
    private String nama;
    private String jenis;
    private int stok;
    private BigDecimal harga;
    private Date kadaluarsa;

    public Obat() {}

    public Obat(String kode, String nama, String jenis, int stok, BigDecimal harga, Date kadaluarsa) {
        this.kode = kode;
        this.nama = nama;
        this.jenis = jenis;
        this.stok = stok;
        this.harga = harga;
        this.kadaluarsa = kadaluarsa;
    }

    public String getKode()           { return kode; }
    public void setKode(String kode)  { this.kode = kode; }

    public String getNama()           { return nama; }
    public void setNama(String nama)  { this.nama = nama; }

    public String getJenis()              { return jenis; }
    public void setJenis(String jenis)    { this.jenis = jenis; }

    public int getStok()              { return stok; }
    public void setStok(int stok)     { this.stok = stok; }

    public BigDecimal getHarga()              { return harga; }
    public void setHarga(BigDecimal harga)    { this.harga = harga; }

    public Date getKadaluarsa()               { return kadaluarsa; }
    public void setKadaluarsa(Date kadaluarsa){ this.kadaluarsa = kadaluarsa; }
}
