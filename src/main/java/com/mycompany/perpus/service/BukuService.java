package com.mycompany.perpus.service;

import com.mycompany.perpus.config.HibernateUtil;
import com.mycompany.perpus.entity.Buku;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.HibernateException; 
/**
 *
 * @author vardha, nachuwa, renza, naafil
 */
public class BukuService {
    
    
    public BukuService() {
}

public void save(Buku buku) {
Transaction tx = null;
try (Session session = HibernateUtil.getSessionFactory().openSession()) {
tx = session.beginTransaction();
session.saveOrUpdate(buku);
tx.commit();
} catch (HibernateException e) {
if (tx != null) tx.rollback();
System.err.println("Gagal menyimpan data buku ke DB: " + e.getMessage());
throw new RuntimeException("Gagal menyimpan/memperbarui data buku.", e);
}
}
    
public void update(Buku buku) {
    Transaction transaction = null;
    try (Session session = HibernateUtil.getSessionFactory().openSession()) {
        transaction = session.beginTransaction();
        session.update(buku); 
        transaction.commit();
    } catch (Exception e) {
        if (transaction != null) {
            transaction.rollback();
        }
        throw new RuntimeException("Gagal mengupdate stok buku.", e); 
    }
}

    public void delete(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Buku buku = session.get(Buku.class, id);
            if (buku != null) {
                session.delete(buku);
            }
            tx.commit();
        } catch (HibernateException e) {
            if (tx != null) tx.rollback();
            System.err.println("Gagal menghapus data buku: " + e.getMessage());
            throw new RuntimeException("Gagal menghapus data buku.", e);
        }
        
        
    }

    public Buku findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Buku.class, id); 
        } catch (Exception e) {
            System.err.println("Error saat mencari Buku berdasarkan ID: " + e.getMessage());
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    public List<Buku> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Buku", Buku.class).list(); 
        } catch (Exception e) {
            System.err.println("Gagal mengambil semua data buku: " + e.getMessage());
            return java.util.Collections.emptyList(); 
        }
    }
}