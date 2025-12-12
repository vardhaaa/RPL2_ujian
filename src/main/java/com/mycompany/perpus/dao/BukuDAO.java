/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.perpus.dao;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.mycompany.perpus.entity.Buku;
import org.hibernate.Transaction;

@Repository
/**
 *
 * @author vardha, nachuwa, renza, naafil
 */
public class BukuDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void save(Buku buku) {
        try (Session s = sessionFactory.openSession()) {
            Transaction t = s.beginTransaction();
            s.persist(buku);
            t.commit();
        }
    }

    public List<Buku> findAll() {
        List<Buku> list;
        try (Session s = sessionFactory.openSession()) {
            list = s.createQuery("from Buku", Buku.class).list();
        }
        return list;
    }

    public Buku findById(int id) {
        Buku b;
        try (Session s = sessionFactory.openSession()) {
            b = s.get(Buku.class, id);
        }
        return b;
    }

    public void update(Buku buku) {
        try (Session s = sessionFactory.openSession()) {
            Transaction t = s.beginTransaction();
            s.merge(buku);
            t.commit();
        }
    }

    public void delete(Buku buku) {
        try (Session s = sessionFactory.openSession()) {
            Transaction t = s.beginTransaction();
            s.remove(buku);
            t.commit();
        }
    }

    public Buku getById(int parseInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public List<Buku> getAllBuku() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void delete(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
