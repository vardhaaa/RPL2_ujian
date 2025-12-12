/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.perpus.view;

import com.mycompany.perpus.entity.Buku;
import com.mycompany.perpus.service.BukuService;
import com.mycompany.perpus.entity.Transaksi;
import com.mycompany.perpus.service.TransaksiService;
import java.awt.HeadlessException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
/**
 *
 * @author vardha, nachuwa, renza, naafil
 */

public class TransaksiBuku extends javax.swing.JFrame {
    
    private static final SimpleDateFormat SDF = new SimpleDateFormat("dd-MM-yyyy");
    static {
        SDF.setLenient(false);
    }
    
    private final TransaksiService transaksiService = new TransaksiService();
    private final BukuService bukuService = new BukuService();
    
    private static final Logger logger = Logger.getLogger(TransaksiBuku.class.getName());
    // Simpan buku yang sedang diproses
    private Buku bukuDipilih; 
    
    // Simpan ID Transaksi yang sedang diedit/dihapus
    private Long idTransaksiDipilih;
    
    public TransaksiBuku() {
        initComponents();
        loadTable(); 
        
 
        // ACTION LISTENERS
        
        HAPUS.addActionListener((java.awt.event.ActionEvent evt) -> {
            hapusActionPerformed();
        });

        EDIT.addActionListener((java.awt.event.ActionEvent evt) -> {
            editActionPerformed();
        });
        
        RESET.addActionListener((java.awt.event.ActionEvent evt) -> {
            resetActionPerformed();
        });
        
        // Listener untuk tombol Cari Buku
        searchbtn.addActionListener((java.awt.event.ActionEvent evt) -> {
            btnCariActionPerformed();
        });
        
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked();
            }
        });
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jFormattedTextField1 = new javax.swing.JFormattedTextField();
        jFormattedTextField2 = new javax.swing.JFormattedTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        TAMBAH = new javax.swing.JButton();
        HAPUS = new javax.swing.JButton();
        EDIT = new javax.swing.JButton();
        RESET = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        searchbtn = new javax.swing.JButton();
        judulbukuLabel = new javax.swing.JLabel();
        stokbukuLabel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("PEMINJAMAN BUKU");

        jLabel2.setText("ID BUKU");

        jLabel3.setText("PEMINJAM");

        jLabel4.setText("TANGGAL PINJAM");

        jLabel5.setText("TANGGAL KEMBALI");

        jLabel6.setText("STATUS");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pinjam", "Kembali", "Hilang"}));

        TAMBAH.setText("TAMBAH");
        TAMBAH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TAMBAHActionPerformed(evt);
            }
        });

        HAPUS.setText("HAPUS");

        EDIT.setText("EDIT");

        RESET.setText("RESET");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        searchbtn.setText("cari");

        judulbukuLabel.setText("--");

        stokbukuLabel.setText("--");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jFormattedTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE)
                                .addComponent(jFormattedTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE)
                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel1)
                                .addComponent(jComboBox1, 0, 126, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(searchbtn)
                                .addGap(18, 18, 18)
                                .addComponent(judulbukuLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(stokbukuLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TAMBAH)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(HAPUS)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(EDIT)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(RESET))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 791, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(searchbtn)
                            .addComponent(judulbukuLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(stokbukuLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jFormattedTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jFormattedTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TAMBAH)
                    .addComponent(HAPUS)
                    .addComponent(EDIT)
                    .addComponent(RESET))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    
    private void TAMBAHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TAMBAHActionPerformed

        try {
            // Mapping komponen
            String idBukuStr = jTextField1.getText();
            String peminjam = jTextField2.getText();
            String tglPinjam = jFormattedTextField1.getText().trim();
            String tglKembali = jFormattedTextField2.getText().trim();
            String status = jComboBox1.getSelectedItem().toString();

            if (idBukuStr.isEmpty() || peminjam.isEmpty() || tglPinjam.isEmpty() || tglKembali.isEmpty() || bukuDipilih == null) {
                JOptionPane.showMessageDialog(this, "Harap cari ID Buku dan isi semua kolom!");
                return;
            }
            if (!"Pinjam".equalsIgnoreCase(status)) {
                JOptionPane.showMessageDialog(this, "Tombol TAMBAH hanya untuk status 'Pinjam'. Pilih status 'Pinjam' atau gunakan tombol EDIT.");
                return;
            }
            int stokSekarang = bukuDipilih.getJumlahBuku();
            if (stokSekarang <= 0) {
                JOptionPane.showMessageDialog(this, "Stok buku habis. Tidak bisa dipinjam.");
                return;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            sdf.setLenient(false);

            Transaksi t = new Transaksi();
            t.setIdBuku(Integer.parseInt(idBukuStr));
            t.setPeminjam(peminjam);
            t.setTanggalPinjam(sdf.parse(tglPinjam));
            t.setTanggalKembali(null);
            t.setStatus(status);
            t.setBuku(bukuDipilih); // Mengaitkan objek Buku

            // 1. KURANGI STOK
            bukuDipilih.setJumlahBuku(stokSekarang - 1);
            bukuService.update(bukuDipilih); // Update stok di database

            // 2. SIMPAN TRANSAKSI
            transaksiService.save(t);

            JOptionPane.showMessageDialog(this, "Peminjaman berhasil! Stok tersisa: " + bukuDipilih.getJumlahBuku());
            loadTable();
            resetForm();

        } catch (NumberFormatException nfEx) { // nfEx sudah benar, hindari konflik 'e'
        JOptionPane.showMessageDialog(this, "ID Buku harus berupa angka!");

    } catch (ParseException parseEx) { // parseEx sudah benar
        logger.log(Level.WARNING, "Error parsing tanggal.", parseEx);
        JOptionPane.showMessageDialog(this, "Format Tanggal salah! Gunakan format: dd-MM-yyyy");
        
    } catch (HeadlessException headEx) { // headEx sudah benar
        logger.log(Level.SEVERE, "Terjadi kesalahan saat menyimpan transaksi (Lingkungan Headless).", headEx);
        JOptionPane.showMessageDialog(this, "Gagal menyimpan transaksi atau mengupdate stok. Cek log server/konfigurasi.");

    } catch (Exception commonEx) { // commonEx sudah benar
        logger.log(Level.SEVERE, "Terjadi kesalahan umum saat menyimpan transaksi.", commonEx);
        JOptionPane.showMessageDialog(this, "Gagal menyimpan transaksi atau mengupdate stok. Detail: " + commonEx.getMessage());
    }
    }
    
// --- LOGIKA TOMBOL CARI BUKU ---
private void btnCariActionPerformed() {
try {
        String idBukuStr = jTextField1.getText();
        if (idBukuStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan ID Buku yang dicari.");
            return;
        }
        int idBuku = Integer.parseInt(idBukuStr);
        bukuDipilih = bukuService.findById(Long.valueOf(idBuku));
        if (bukuDipilih != null) {
            // Tampilkan Judul dan Jumlah Buku (Stok) pada label yang benar
            judulbukuLabel.setText("Judul: " + bukuDipilih.getJudul());
            stokbukuLabel.setText("Stok Tersedia: " + String.valueOf(bukuDipilih.getJumlahBuku()));
            JOptionPane.showMessageDialog(this, "Buku ditemukan: " + bukuDipilih.getJudul() + " (Stok: " + bukuDipilih.getJumlahBuku() + ")");
        } else {
            judulbukuLabel.setText("Judul: -");
            stokbukuLabel.setText("Stok: -");
            JOptionPane.showMessageDialog(this, "ID Buku tidak ditemukan!");
            bukuDipilih = null;
        }
    } catch (NumberFormatException nfEx) { // Mengganti 'e' menjadi 'nfEx'
    // Logging opsional di sini jika Anda ingin mencatat input yang salah
    // logger.log(Level.WARNING, "Format ID Buku salah.", nfEx);
    JOptionPane.showMessageDialog(this, "ID Buku harus berupa angka.");
} catch (HeadlessException headEx) { // Mengganti 'e' menjadi 'headEx'
    logger.log(Level.SEVERE, "Error saat mencari buku (Lingkungan Headless).", headEx);
    JOptionPane.showMessageDialog(this, "Gagal mencari buku. Cek koneksi atau detail error.");
}
    }//GEN-LAST:event_TAMBAHActionPerformed


   // 2. EDIT (UPDATE) - TERMASUK PENGEMBALIAN BUKU
private void editActionPerformed() {
    try {
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1 || idTransaksiDipilih == null) {
            JOptionPane.showMessageDialog(this, "Pilih data transaksi yang akan diedit dari tabel!");
            return;
        }

        // --- 1. AMBIL DATA DARI FORM DAN TABEL LAMA ---
        String idBukuStrBaru = jTextField1.getText();
        String peminjam = jTextField2.getText();
        String tglPinjam = jFormattedTextField1.getText().trim();
        String tglKembaliStr = jFormattedTextField2.getText().trim(); 
        String statusBaru = jComboBox1.getSelectedItem().toString();
        
        if (idBukuStrBaru.isEmpty() || peminjam.isEmpty() || tglPinjam.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Harap isi semua kolom wajib (kecuali Tgl Kembali)!");
            return;
        }

        // Ambil ID Buku asli dan Status Lama dari Transaksi yang dipilih di tabel
        Integer idBukuLama = Integer.valueOf(jTable1.getValueAt(selectedRow, 1).toString());
        String statusLama = jTable1.getValueAt(selectedRow, 6).toString();
        
        // Cek apakah ID Buku berubah
        boolean idBukuBerubah = !idBukuLama.toString().equals(idBukuStrBaru);
        
        // --- 2. ISI OBJEK TRANSAKSI BARU ---
        Transaksi t = new Transaksi();
        t.setId(idTransaksiDipilih);
        t.setIdBuku(Integer.parseInt(idBukuStrBaru));
        t.setPeminjam(peminjam);
        
        t.setTanggalPinjam(SDF.parse(tglPinjam)); // Gunakan SDF
        
        t.setStatus(statusBaru);

        // LOGIKA TANGGAL KEMBALI
        if (statusBaru.equalsIgnoreCase("Kembali") && tglKembaliStr.isEmpty()) {
            // Jika Kembali tapi field kosong, set ke tanggal hari ini
            t.setTanggalKembali(new java.util.Date()); 
            jFormattedTextField2.setText(SDF.format(t.getTanggalKembali())); // Gunakan SDF
        } else if (!tglKembaliStr.isEmpty()) {
            // Jika field diisi manual
            t.setTanggalKembali(SDF.parse(tglKembaliStr)); // Gunakan SDF
        } else {
            // Jika status Pinjam/Hilang, atau field kosong
            t.setTanggalKembali(null);
        }

        // --- 3. LOGIKA UPDATE STOK (CORE LOGIC) ---
        
        // A. PENANGANAN JIKA ID BUKU BERUBAH
        if (idBukuBerubah) {
            
            // a. Jika Transaksi lama statusnya 'Pinjam', kembalikan stok buku lama (+1)
            if (statusLama.equalsIgnoreCase("Pinjam")) {
                Buku bukuLama = bukuService.findById(Long.valueOf(idBukuLama));
                if (bukuLama != null) {
                    bukuLama.setJumlahBuku(bukuLama.getJumlahBuku() + 1);
                    bukuService.update(bukuLama);
                    logger.log(Level.INFO, "Stok buku lama dikembalikan karena ganti ID: {0}", idBukuLama);
                }
            }
            
            // b. Jika Transaksi baru statusnya 'Pinjam', kurangi stok buku baru (-1)
            if (statusBaru.equalsIgnoreCase("Pinjam")) {
                Buku bukuBaru = bukuService.findById(Long.valueOf(idBukuStrBaru));
                if (bukuBaru != null && bukuBaru.getJumlahBuku() > 0) {
                    bukuBaru.setJumlahBuku(bukuBaru.getJumlahBuku() - 1);
                    bukuService.update(bukuBaru);
                    logger.log(Level.INFO, "Stok buku baru dikurangi karena ganti ID: {0}", idBukuStrBaru);
                } else if (bukuBaru != null && bukuBaru.getJumlahBuku() <= 0) {
                    JOptionPane.showMessageDialog(this, "Stok buku baru (" + bukuBaru.getJudul() + ") habis. Tidak bisa ganti ID Buku dengan status 'Pinjam'.");
                    t.setStatus(statusLama); // Kembalikan status di objek transaksi
                    jComboBox1.setSelectedItem(statusLama);
                    return; // Batalkan Update
                }
            }
            
        } 
        
        // B. PENANGANAN JIKA STATUS BERUBAH (ID BUKU SAMA)
        else { // idBukuBerubah == false
            
            if (statusLama.equalsIgnoreCase("Pinjam") && (statusBaru.equalsIgnoreCase("Kembali") || statusBaru.equalsIgnoreCase("Hilang"))) {
                // Kasus Pinjam -> Kembali/Hilang: TAMBAH STOK
                Buku buku = bukuService.findById(Long.valueOf(idBukuLama));
                
                if (buku != null) {
                    int stokLama = buku.getJumlahBuku();
                    buku.setJumlahBuku(stokLama + 1);
                    bukuService.update(buku);
                    JOptionPane.showMessageDialog(this, "Stok buku berhasil dikembalikan! Stok Baru: " + buku.getJumlahBuku());
                } else {
                    JOptionPane.showMessageDialog(this, "Peringatan: Buku tidak ditemukan untuk pembaruan stok!");
                }
                
            } else if (statusLama.equalsIgnoreCase("Kembali") && statusBaru.equalsIgnoreCase("Pinjam")) {
                // Kasus Kembali -> Pinjam: KURANGI STOK
                Buku buku = bukuService.findById(Long.valueOf(idBukuLama));
                if (buku != null && buku.getJumlahBuku() > 0) {
                    buku.setJumlahBuku(buku.getJumlahBuku() - 1);
                    bukuService.update(buku);
                    JOptionPane.showMessageDialog(this, "Status diubah menjadi Pinjam. Stok dikurangi.");
                } else if (buku != null && buku.getJumlahBuku() <= 0) {
                    JOptionPane.showMessageDialog(this, "Stok buku habis. Tidak bisa diubah kembali ke 'Pinjam'.");
                    t.setStatus(statusLama); // Kembalikan status di objek transaksi
                    jComboBox1.setSelectedItem(statusLama);
                    return; // Batalkan Update
                }
            }
            // Status Lain (Pinjam->Pinjam, Kembali->Kembali, Hilang->Hilang) tidak memerlukan update stok.
        }
        
        // --- Perbaikan 1 & 2: SIMPAN TRANSAKSI KE DATABASE ---
        transaksiService.update(t);

        JOptionPane.showMessageDialog(this, "Transaksi berhasil diubah!");
        loadTable();
        resetForm();

    } catch (NumberFormatException nfEx) { 
        JOptionPane.showMessageDialog(this, "ID Buku harus berupa angka!");
    } catch (HeadlessException headEx) { 
        logger.log(Level.SEVERE, "Gagal mengubah data transaksi (Headless).", headEx);
        JOptionPane.showMessageDialog(this, "Gagal mengubah data. Cek log server.");
    } catch (Exception commonEx) { 
        logger.log(Level.SEVERE, "Terjadi kesalahan pada Service saat Edit Transaksi.", commonEx);
        JOptionPane.showMessageDialog(this, "Gagal memperbarui database. Detail: " + commonEx.getMessage());
    }
}
    
//hapus
//hapus
private void hapusActionPerformed() {
    try {
        int selectedRow = jTable1.getSelectedRow();
        
        // Cek Pilihan Baris
        if (selectedRow == -1 || idTransaksiDipilih == null) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus dari tabel!");
            return;
        }

        int dialogResult = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data transaksi ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        
        if (dialogResult == JOptionPane.YES_OPTION) {
            
            // Ambil ID Buku dan Status Transaksi dari baris terpilih
            Object idBukuObj = jTable1.getValueAt(selectedRow, 1);
            Object statusObj = jTable1.getValueAt(selectedRow, 6);
            
            // Periksa NullPointerException
            if (idBukuObj == null || statusObj == null) {
                JOptionPane.showMessageDialog(this, "Data transaksi pada baris terpilih tidak lengkap (ID Buku atau Status kosong).");
                return;
            }
            
            Integer idBukuLama = Integer.valueOf(idBukuObj.toString());
            String statusLama = statusObj.toString();

            // --- 1. HAPUS TRANSAKSI ---
            transaksiService.delete(idTransaksiDipilih);
            
            // --- 2. KEMBALIKAN STOK JIKA STATUS ADALAH PINJAM ---
            if ("Pinjam".equalsIgnoreCase(statusLama)) {
                Buku buku = bukuService.findById(Long.valueOf(idBukuLama));
                if (buku != null) {
                    buku.setJumlahBuku(buku.getJumlahBuku() + 1);
                    bukuService.update(buku);
                    JOptionPane.showMessageDialog(this, "Stok buku berhasil dikembalikan karena transaksi dihapus.");
                } else {
                    // Log peringatan jika buku tidak ditemukan (walau transaksi terhapus)
                    logger.log(Level.WARNING, "Buku dengan ID {0} tidak ditemukan saat mencoba mengembalikan stok setelah penghapusan transaksi.", idBukuLama);
                }
            }
            
            JOptionPane.showMessageDialog(this, "Data transaksi berhasil dihapus!");
            loadTable();
            resetForm();
        }
    } catch (NumberFormatException idFormatEx) {
        // Menangkap error jika ID Transaksi atau ID Buku di tabel bukan angka
        logger.log(Level.SEVERE, "Gagal menghapus data transaksi. Format ID tidak valid.", idFormatEx);
        JOptionPane.showMessageDialog(this, "Gagal menghapus data. Pastikan ID Transaksi dan ID Buku adalah angka.");
    } catch (HeadlessException headEx) {
        // Menangkap error AWT
        logger.log(Level.SEVERE, "Gagal menghapus data transaksi (Headless).", headEx);
        JOptionPane.showMessageDialog(this, "Gagal menghapus data. Cek konfigurasi display.");
    } catch (Exception commonEx) { 
        // Menangkap error Service/Database (Inilah yang kemungkinan menyebabkan crash)
        logger.log(Level.SEVERE, "Terjadi kesalahan Service/Database saat menghapus transaksi.", commonEx);
        JOptionPane.showMessageDialog(this, "Gagal menghapus data. Cek koneksi database atau log server. Detail: " + commonEx.getMessage());
    }
}

// 4. RESET (Mengosongkan Form)
private void resetActionPerformed() {
    resetForm();
}

private void resetForm() {
    jTextField1.setText("");
    jTextField2.setText("");
    jFormattedTextField1.setText("");
    jFormattedTextField2.setText("");
    jComboBox1.setSelectedIndex(0);
    judulbukuLabel.setText("Judul: -"); // Reset Label Judul
    stokbukuLabel.setText("Stok: -"); // Reset Label Stok
    idTransaksiDipilih = null;
    bukuDipilih = null;
    jTable1.clearSelection();
}

private void loadTable() {
    try {
        List<Transaksi> list = transaksiService.findAll();

        String[] kolom = {"ID Transaksi", "ID Buku", "Judul Buku", "Peminjam", "Tgl Pinjam", "Tgl Kembali", "Status"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0);

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        for (Transaksi t : list) {
            // Memuat objek Buku untuk mendapatkan judul
            // PERHATIAN: Ini akan memanggil findById untuk setiap baris, bisa lambat jika data sangat banyak.
            Buku buku = bukuService.findById(Long.valueOf(t.getIdBuku()));
            String judul = "-";
            if (buku != null) {
                judul = buku.getJudul();
            }

            Object[] row = {
                t.getId(),
                t.getIdBuku(), 
                judul,
                t.getPeminjam(),
                t.getTanggalPinjam() != null ? sdf.format(t.getTanggalPinjam()) : "-", 
                t.getTanggalKembali() != null ? sdf.format(t.getTanggalKembali()) : "-",
                t.getStatus()
            };
            model.addRow(row);
        }

        jTable1.setModel(model);
    } catch (Exception loadEx) { // Renaming e to loadEx
        logger.log(Level.SEVERE, "Gagal memuat tabel transaksi.", loadEx);
        JOptionPane.showMessageDialog(this, "Gagal memuat data transaksi. Cek koneksi database!", "Error Koneksi", JOptionPane.ERROR_MESSAGE);
    }
}

// Method yang dipanggil saat baris tabel diklik
private void jTable1MouseClicked() {
    int selectedRow = jTable1.getSelectedRow();
    if (selectedRow != -1) {
        try {
            // *PENTING:* Set idTransaksiDipilih dari kolom pertama (ID Transaksi)
            idTransaksiDipilih = Long.valueOf(jTable1.getValueAt(selectedRow, 0).toString());

            String idBukuStr = jTable1.getValueAt(selectedRow, 1).toString();
            jTextField1.setText(idBukuStr); 
            jTextField2.setText(jTable1.getValueAt(selectedRow, 3).toString());
            jFormattedTextField1.setText(jTable1.getValueAt(selectedRow, 4).toString());
            jFormattedTextField2.setText(jTable1.getValueAt(selectedRow, 5).toString());
            jComboBox1.setSelectedItem(jTable1.getValueAt(selectedRow, 6).toString());

            // Muat detail buku
            int idBuku = Integer.parseInt(idBukuStr);
            bukuDipilih = bukuService.findById(Long.valueOf(idBuku));
            
            if (bukuDipilih != null) {
                judulbukuLabel.setText("Judul: " + bukuDipilih.getJudul());
                stokbukuLabel.setText("Stok Tersedia: " + String.valueOf(bukuDipilih.getJumlahBuku()));
            } else {
                judulbukuLabel.setText("Judul: - (ID tidak valid)");
                stokbukuLabel.setText("Stok: -");
            }

        } catch (NumberFormatException nfEx) { // Renaming e to nfEx
            logger.log(Level.WARNING, "Gagal memuat data dari tabel ke form (Format ID salah).", nfEx);
            JOptionPane.showMessageDialog(this, "Error saat memuat data: " + nfEx.getMessage());
        } catch (Exception mouseEx) { // Tambahan catch untuk error lain
            logger.log(Level.WARNING, "Error umum saat klik tabel.", mouseEx);
            JOptionPane.showMessageDialog(this, "Error umum saat klik tabel: " + mouseEx.getMessage());
        }
    }
}
   


    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       try {
           for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
               if ("Nimbus".equals(info.getName())) {
                   javax.swing.UIManager.setLookAndFeel(info.getClassName());
                   break;
               }
           }
       } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
           logger.log(java.util.logging.Level.SEVERE, null, ex);
       }
       /* Create and display the form */
       java.awt.EventQueue.invokeLater(() -> new TransaksiBuku().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton EDIT;
    private javax.swing.JButton HAPUS;
    private javax.swing.JButton RESET;
    private javax.swing.JButton TAMBAH;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JFormattedTextField jFormattedTextField1;
    private javax.swing.JFormattedTextField jFormattedTextField2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JLabel judulbukuLabel;
    private javax.swing.JButton searchbtn;
    private javax.swing.JLabel stokbukuLabel;
    // End of variables declaration//GEN-END:variables
}