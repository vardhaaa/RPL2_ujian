/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.perpus.dao;
import com.mycompany.perpus.entity.Transaksi;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.SessionFactory;

import java.util.List;
/**
 *
 * @author vardha, nachuwa, renza, naafil
 */
public class TransaksiDAO {

    private final SessionFactory sessionFactory;

    public TransaksiDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    // CREATE
    public void save(Transaksi trx) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.persist(trx);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    // READ by ID
    public Transaksi findById(int id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Transaksi.class, id);
        }
    }

    // READ ALL
    public List<Transaksi> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Transaksi", Transaksi.class).list();
        }
    }

    // UPDATE
    public void update(Transaksi trx) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {
            tx = session.beginTransaction();
            session.merge(trx);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    // DELETE
    public void delete(int id) {
        Transaction tx = null;
        try (Session session = sessionFactory.openSession()) {

            Transaksi trx = session.get(Transaksi.class, id);
            if (trx == null) return;

            tx = session.beginTransaction();
            session.remove(trx);
            tx.commit();

        } catch (Exception e) {
            if (tx != null) tx.rollback();
        }
    }

    // FIND ALL WHERE STATUS = 'dipinjam'
    public List<Transaksi> findDipinjam() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery(
                "FROM Transaksi WHERE status = 'dipinjam'",
                Transaksi.class
            ).list();
        }
    }
}
