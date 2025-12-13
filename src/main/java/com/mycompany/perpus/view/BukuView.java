/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.perpus.view;
import com.mycompany.perpus.entity.Buku;
import com.mycompany.perpus.service.BukuService;
import java.awt.HeadlessException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author vardha, nachuwa, renza, naafil
 */

public class BukuView extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BukuView.class.getName());
private javax.swing.table.DefaultTableModel tableModel;
    // Instansiasi Service
    BukuService bukuService = new BukuService();
    
    public BukuView() {
        initComponents();
        loadTable();
        loadStatusCombo();
        
        ID.setEnabled(false);

        // ACTION LISTENER ---
        TAMBAH.addActionListener((java.awt.event.ActionEvent evt) -> {
            tambahActionPerformed();
        });
        
        EDIT.addActionListener((java.awt.event.ActionEvent evt) -> {
    editActionPerformed(); 
});

HAPUS.addActionListener((java.awt.event.ActionEvent evt) -> {
    hapusActionPerformed(); 
});

RESET.addActionListener((java.awt.event.ActionEvent evt) -> {
    resetActionPerformed(); 
});
        
        // ID field seharusnya tidak dapat diedit karena auto-generated
        ID.setEnabled(false);
        
        jTable2.getSelectionModel().addListSelectionListener((var e) -> {
            if (!e.getValueIsAdjusting() && jTable2.getSelectedRow() != -1) {
                fillFieldsFromTable();
            }
        });
    }

    
    public final void loadTable() {
    try {
        // Dapatkan Model Tabel 
        if (tableModel == null) {
            tableModel = new DefaultTableModel(
                new Object[]{"ID", "Judul", "Penulis", "Jumlah_buku", "Tahun Terbit", "Status"}, 0);
            jTable2.setModel(tableModel); 
        } else {
            tableModel.setRowCount(0); 
        }

        // Ambil data terbaru dari Service Layer
        List<Buku> listBuku = bukuService.findAll();

        // Isi Model Tabel dengan data terbaru
        for (Buku buku : listBuku) {
            Object[] row = new Object[]{
                buku.getId(),
                buku.getJudul(),
                buku.getPenulis(),
                buku.getJumlahBuku(),
                buku.getTahunTerbit(),
                buku.getStatus()
            };
            tableModel.addRow(row);
        }

    } catch (Exception e) {
        System.err.println("Gagal memuat data tabel buku: " + e.getMessage());
        JOptionPane.showMessageDialog(this, "Gagal memuat data dari database.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}


    // </editor-fold>
@SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        JMLH_BUKU = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        STATUS = new javax.swing.JComboBox<>();
        ID = new javax.swing.JTextField();
        JUDUL = new javax.swing.JTextField();
        PENULIS = new javax.swing.JTextField();
        JUMLAH_BUKU = new javax.swing.JTextField();
        THN_TERBIT = new javax.swing.JTextField();
        TAMBAH = new javax.swing.JButton();
        HAPUS = new javax.swing.JButton();
        EDIT = new javax.swing.JButton();
        RESET = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("DATA BUKU");

        jLabel2.setText("ID");

        jLabel3.setText("JUDUL");

        jLabel4.setText("PENULIS");

        JMLH_BUKU.setText("JUMLAH BUKU");

        jLabel6.setText("TAHUN TERBIT");

        jLabel7.setText("STATUS");

        STATUS.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tersedia", "Dipinjam", "Hilang" }));
        STATUS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                STATUSActionPerformed(evt);
            }
        });

        ID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IDActionPerformed(evt);
            }
        });

        JUDUL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JUDULActionPerformed(evt);
            }
        });

        TAMBAH.setText("TAMBAH");

        HAPUS.setText("HAPUS");

        EDIT.setText("EDIT");

        RESET.setText("RESET");

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(jTable2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(JMLH_BUKU)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addGap(58, 58, 58)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(THN_TERBIT)
                            .addComponent(JUMLAH_BUKU, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ID, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JUDUL, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE)
                            .addComponent(PENULIS, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE)
                            .addComponent(STATUS, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TAMBAH)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(HAPUS)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(EDIT)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(RESET))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 572, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(ID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(JUDUL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(PENULIS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JMLH_BUKU)
                    .addComponent(JUMLAH_BUKU, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(THN_TERBIT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(STATUS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TAMBAH)
                    .addComponent(HAPUS)
                    .addComponent(EDIT)
                    .addComponent(RESET))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 243, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    private void STATUSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_STATUSActionPerformed
        // TODO add your handling code here:
    }

    private void IDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IDActionPerformed
        // TODO add your handling code here:
    }/

    private void JUDULActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JUDULActionPerformed
        // TODO add your handling code here:
    }

private void resetActionPerformed() {
    ID.setText("");
    JUDUL.setText("");
    PENULIS.setText("");
    JUMLAH_BUKU.setText("");
    THN_TERBIT.setText("");
    STATUS.setSelectedIndex(0);
}

private void tambahActionPerformed() {
    try {
        // 1. Validasi Input Dasar
        if (THN_TERBIT.getText().isEmpty() || JUDUL.getText().isEmpty() || JUMLAH_BUKU.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Semua field (termasuk Jumlah Buku) harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Membuat Objek Buku dan Mengisi Data
        Buku buku = new Buku();
        buku.setJudul(JUDUL.getText());
        buku.setPenulis(PENULIS.getText());
        
 
        buku.setJumlahBuku(Integer.parseInt(JUMLAH_BUKU.getText())); 
        
        // Memastikan input Tahun Terbit adalah angka
        buku.setTahunTerbit(Integer.parseInt(THN_TERBIT.getText()));
        buku.setStatus(STATUS.getSelectedItem().toString());

        // 3. Menyimpan ke Database
        bukuService.save(buku); // Menggunakan service yang sudah diinisialisasi

        JOptionPane.showMessageDialog(null, "Data buku berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);

        // 4. Update Tampilan
        loadTable(); 
        resetActionPerformed(); 
        
    } catch (NumberFormatException e) {
        // Gabungkan error jika Tahun Terbit atau Jumlah Buku bukan angka
        JOptionPane.showMessageDialog(null, "Tahun Terbit dan Jumlah Buku harus berupa angka!", "Input Error", JOptionPane.ERROR_MESSAGE);
    } catch (HeadlessException e) { // Catch Exception untuk error koneksi/Hibernate
        logger.log(java.util.logging.Level.SEVERE, "Gagal menyimpan data buku.", e);
        JOptionPane.showMessageDialog(null, "Gagal menyimpan data. Cek koneksi atau service database.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

private void editActionPerformed() {
    try {
        // 1. Validasi Seleksi
        if (ID.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit dari tabel!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Buku buku = new Buku()
        buku.setId((int) Long.parseLong(ID.getText()));
        
        buku.setJudul(JUDUL.getText());
        buku.setPenulis(PENULIS.getText());

        buku.setJumlahBuku(Integer.parseInt(JUMLAH_BUKU.getText()));
        
        buku.setTahunTerbit(Integer.parseInt(THN_TERBIT.getText()));
        buku.setStatus(STATUS.getSelectedItem().toString());

        // 2. Panggil Service Update
        bukuService.update(buku);

        JOptionPane.showMessageDialog(this, "Data buku berhasil diubah!", "Sukses", JOptionPane.INFORMATION_MESSAGE);

        // 3. Refresh Tampilan
        loadTable();
        resetActionPerformed(); 

    } catch (NumberFormatException e) {
        // Menangkap error jika ID, Tahun Terbit, atau Jumlah Buku bukan angka
        JOptionPane.showMessageDialog(this, "ID, Tahun Terbit, dan Jumlah Buku harus berupa angka yang valid!", "Input Error", JOptionPane.ERROR_MESSAGE);
    
    }catch (RuntimeException e) {

        logger.log(java.util.logging.Level.SEVERE, "Gagal mengubah data buku (DB/Service).", e);
        JOptionPane.showMessageDialog(this, "Gagal mengubah data. Periksa koneksi database atau pastikan ID buku ada.", "Database Error", JOptionPane.ERROR_MESSAGE);
        
    }    
}

private void hapusActionPerformed() { 
    try {
        if (ID.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus dari tabel!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int dialogResult = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data buku ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        
        if (dialogResult == JOptionPane.YES_OPTION) {
            Long id = Long.valueOf(ID.getText());

            bukuService.delete(id);
            
            JOptionPane.showMessageDialog(this, "Data buku berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            
            loadTable();
            resetActionPerformed(); 
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "ID buku tidak valid.", "Input Error", JOptionPane.ERROR_MESSAGE);
    } catch (HeadlessException e) {
        logger.log(java.util.logging.Level.SEVERE, "Gagal menghapus data buku.", e);
        JOptionPane.showMessageDialog(this, "Gagal menghapus data. Cek koneksi dan ID.", "Error", JOptionPane.ERROR_MESSAGE);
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

        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new BukuView().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton EDIT;
    private javax.swing.JButton HAPUS;
    private javax.swing.JTextField ID;
    private javax.swing.JLabel JMLH_BUKU;
    private javax.swing.JTextField JUDUL;
    private javax.swing.JTextField JUMLAH_BUKU;
    private javax.swing.JTextField PENULIS;
    private javax.swing.JButton RESET;
    private javax.swing.JComboBox<String> STATUS;
    private javax.swing.JButton TAMBAH;
    private javax.swing.JTextField THN_TERBIT;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    // End of variables declaration//GEN-END:variables

    
private void loadStatusCombo() {}

private void fillFieldsFromTable() {
// Mendapatkan indeks baris yang dipilih
int selectedRow = jTable2.getSelectedRow();
if (selectedRow != -1) {
// Mendapatkan Model Tabel
DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
// Mengambil nilai dari kolom berdasarkan indeks (dimulai dari 0)
String idValue = model.getValueAt(selectedRow, 0).toString(); // Kolom ID (0)
String judulValue = model.getValueAt(selectedRow, 1).toString(); // Kolom Judul (1)
String penulisValue = model.getValueAt(selectedRow, 2).toString(); // Kolom Penulis (2)
String kategoriValue = model.getValueAt(selectedRow, 3).toString(); // Kolom Kategori (3)
String tahunValue = model.getValueAt(selectedRow, 4).toString(); // Kolom Tahun (4)
String statusValue = model.getValueAt(selectedRow, 5).toString(); // Kolom Status (5)

// Mengisi komponen input form
ID.setText(idValue);
JUDUL.setText(judulValue);
PENULIS.setText(penulisValue);
JUMLAH_BUKU.setText(kategoriValue);
THN_TERBIT.setText(tahunValue);
STATUS.setSelectedItem(statusValue);
}
}}
