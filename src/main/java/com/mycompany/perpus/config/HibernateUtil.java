/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.perpus.config;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.cfg.Environment;
import org.hibernate.cfg.Configuration;
import java.util.Properties;

import com.mycompany.perpus.entity.Buku;
import com.mycompany.perpus.entity.Transaksi;
import org.hibernate.HibernateException;
/**
 *
 * @author vardha, nachuwa, renza, naafil
 */
public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            Configuration cfg = new Configuration();

            Properties props = new Properties();
            props.put(Environment.DRIVER, "com.mysql.cj.jdbc.Driver");
            props.put(Environment.URL, "jdbc:mysql://localhost:3306/librarydb");
            props.put(Environment.USER, "root");
            props.put(Environment.PASS, "");
            props.put(Environment.DIALECT, "org.hibernate.dialect.MySQLDialect");
            props.put(Environment.SHOW_SQL, "true");
            props.put(Environment.HBM2DDL_AUTO, "update");

            cfg.setProperties(props);

            // Tambahkan entity
            cfg.addAnnotatedClass(Buku.class);
            cfg.addAnnotatedClass(Transaksi.class);

            ServiceRegistry registry = new StandardServiceRegistryBuilder()
                    .applySettings(cfg.getProperties())
                    .build();

            return cfg.buildSessionFactory(registry);

        } catch (HibernateException e) {
            throw new RuntimeException("Gagal membuat SessionFactory: " + e.getMessage(), e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
