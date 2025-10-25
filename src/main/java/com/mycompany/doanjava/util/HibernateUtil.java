package com.mycompany.doanjava.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static final SessionFactory sessionFactory;

    static {
        try {
            // Khởi tạo cấu hình Hibernate từ file hibernate.cfg.xml
            sessionFactory = new Configuration().configure().buildSessionFactory();
            System.out.println(" Kết nối Hibernate thành công! SessionFactory đã được tạo.");

        } catch (Throwable ex) {
            System.err.println(" Lỗi khởi tạo Hibernate SessionFactory.");
            System.err.println("Nguyên nhân: " + ex.getMessage());
            throw new ExceptionInInitializerError(ex);
        }
    }
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
