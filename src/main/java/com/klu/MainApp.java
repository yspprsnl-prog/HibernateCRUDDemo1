package com.klu;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class MainApp {
    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        // 🔷 CREATE (INSERT)
        Transaction tx = session.beginTransaction();

        Product p1 = new Product("Laptop", "Electronics", 50000, 10);
        Product p2 = new Product("Phone", "Electronics", 20000, 5);

        session.save(p1);
        session.save(p2);

        tx.commit();

        // 🔷 READ (GET BY ID)
        session.beginTransaction();
        Product product = session.get(Product.class, 1);
        System.out.println("Fetched: " + product.getName());
        session.getTransaction().commit();

        // 🔷 UPDATE
        session.beginTransaction();
        Product updateProduct = session.get(Product.class, 1);
        updateProduct.setPrice(45000);
        updateProduct.setQuantity(8);
        session.update(updateProduct);
        session.getTransaction().commit();

        System.out.println("Updated product ID 1");

        // 🔷 DELETE
        session.beginTransaction();
        Product deleteProduct = session.get(Product.class, 2);
        if(deleteProduct != null) {
            session.delete(deleteProduct);
            System.out.println("Deleted product ID 2");
        }
        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}