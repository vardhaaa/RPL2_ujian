package com.mycompany.perpus.service;
import com.mycompany.perpus.config.HibernateUtil;
import com.mycompany.perpus.entity.Transaksi;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
/**
 *
 * @author vardha, nachuwa, renza, naafil
 */
public class TransaksiService {

    public TransaksiService() {
    }
    
    // File: com.mycompany.perpus.service.TransaksiService.java (Periksa ini)

public void save(Transaksi transaksi) {
    Transaction transaction = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        transaction = session.beginTransaction();
        session.save(transaksi); // <-- PASTIKAN ADA session.save()
        transaction.commit();
    } catch (Exception e) {
        if (transaction != null) {
            transaction.rollback();
        }
        throw new RuntimeException("Gagal menyimpan transaksi.", e); // Ganti Exception generik
    }
}
     

    public void delete(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Transaksi trx = session.get(Transaksi.class, id);
            if (trx != null) session.delete(trx);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw new RuntimeException("Gagal menghapus transaksi.", e);
        }
    }

    public Transaksi findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Transaksi.class, id);
        } catch (Exception e) {
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    public List<Transaksi> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Transaksi", Transaksi.class).list();
        } catch (Exception e) {
            System.err.println("Error fetching transactions: " + e.getMessage());
            return java.util.Collections.emptyList(); // Mengembalikan list kosong jika gagal
        }
    }

    // Implementasi Metode Update untuk Transaksi
public void update(Transaksi t) {
    Transaction tx = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        tx = session.beginTransaction();
        session.update(t); // Menggunakan session.update()
        tx.commit();
    } catch (Exception e) {
        if (tx != null) tx.rollback();
        System.err.println("Error updating transaction: " + e.getMessage());
        throw new RuntimeException("Gagal memperbarui transaksi.", e);
    }
}

    // Implementasi Metode Delete yang sesuai dengan tipe Long dari View
public void delete(Long idTransaksi) {
    Transaction tx = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        tx = session.beginTransaction();
        // Menggunakan session.get() dan ID Transaksi (Long)
        Transaksi trx = session.get(Transaksi.class, idTransaksi); 
        if (trx != null) session.delete(trx);
        tx.commit();
    } catch (Exception e) {
        if (tx != null) tx.rollback();
        System.err.println("Error deleting transaction: " + e.getMessage());
        throw new RuntimeException("Gagal menghapus transaksi.", e);
    }
}
}