package com.mycompany.perpus.entity;

import jakarta.persistence.*;
import java.util.Date;

/**
 *
 * @author vardha, nachuwa, renza, naafil
 */
@Entity
@Table(name = "transaksi")

public class Transaksi {

@ManyToOne
@JoinColumn(name = "id_buku", referencedColumnName = "id", insertable = false, updatable = false)
private Buku buku; 

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;

@Column(name = "id_buku")
private int idBuku;

private String peminjam;

@Temporal(TemporalType.DATE)
@Column(name = "tanggal_pinjam")
private Date tanggalPinjam;

@Temporal(TemporalType.DATE)
@Column(name = "tanggal_kembali")
private Date tanggalKembali;

private String status;

public Transaksi() {}

// GETTER SETTER
public int getId() {
return id;
}

public void setId(Long idTransaksi) {
    this.id = idTransaksi.intValue(); 
}

public int getIdBuku() {
return idBuku;
}

public void setIdBuku(int idBuku) {
this.idBuku = idBuku;
}

public String getPeminjam() {
return peminjam;
}

public void setPeminjam(String peminjam) {
this.peminjam = peminjam;
}

public Date getTanggalPinjam() {
return tanggalPinjam;
}

public void setTanggalPinjam(Date tanggalPinjam) {
this.tanggalPinjam = tanggalPinjam;
}


public Date getTanggalKembali() {
return tanggalKembali;
}

public void setTanggalKembali(Date tanggalKembali) {
this.tanggalKembali = tanggalKembali;
}

public String getStatus() {
return status;
}

public void setStatus(String status) {
this.status = status;
}

public void setBuku(Buku bukuDipilih) {
this.buku = bukuDipilih;
}

public Buku getBuku() {
    return buku;
}

}