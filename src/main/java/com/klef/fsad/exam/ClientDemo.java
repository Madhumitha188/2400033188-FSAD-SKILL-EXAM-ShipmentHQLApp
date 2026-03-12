package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class ClientDemo {
    
    private static SessionFactory sessionFactory;
    
    public static void main(String[] args) {
        try {
            // Create SessionFactory
            sessionFactory = new Configuration().configure().buildSessionFactory();
            
            // I. Insert records using persistent objects
            System.out.println("=== Inserting Shipment Records ===");
            insertShipments();
            
            // Display all records after insertion
            displayAllShipments();
            
            // II. Delete record based on ID using HQL with named parameters
            System.out.println("\n=== Deleting Shipment with ID 2 ===");
            deleteShipmentById(2);
            
            // Display all records after deletion
            System.out.println("\n=== All Shipments After Deletion ===");
            displayAllShipments();
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (sessionFactory != null) {
                sessionFactory.close();
            }
        }
    }
    
    // Method to insert records
    private static void insertShipments() {
        Session session = null;
        Transaction transaction = null;
        
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            // Create shipment objects
            Shipment shipment1 = new Shipment("Electronics Shipment", new Date(), "IN_TRANSIT", "New York", "Los Angeles");
            Shipment shipment2 = new Shipment("Furniture Delivery", new Date(), "PENDING", "Chicago", "Miami");
            Shipment shipment3 = new Shipment("Medical Supplies", new Date(), "DELIVERED", "Boston", "Washington DC");
            Shipment shipment4 = new Shipment("Food Items", new Date(), "PROCESSING", "Seattle", "Portland");
            
            // Save the objects (persistent state)
            session.save(shipment1);
            session.save(shipment2);
            session.save(shipment3);
            session.save(shipment4);
            
            transaction.commit();
            System.out.println("4 shipment records inserted successfully!");
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Method to delete shipment by ID using HQL with named parameter
    private static void deleteShipmentById(int shipmentId) {
        Session session = null;
        Transaction transaction = null;
        
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            
            // HQL DELETE query with named parameter
            String hql = "DELETE FROM Shipment WHERE id = :shipmentId";
            Query query = session.createQuery(hql);
            query.setParameter("shipmentId", shipmentId);
            
            int result = query.executeUpdate();
            System.out.println("Rows affected: " + result);
            
            transaction.commit();
            
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
    
    // Helper method to display all shipments
    private static void displayAllShipments() {
        Session session = null;
        
        try {
            session = sessionFactory.openSession();
            
            // HQL query to get all shipments
            Query<Shipment> query = session.createQuery("FROM Shipment", Shipment.class);
            List<Shipment> shipments = query.list();
            
            System.out.println("\n--- All Shipment Records ---");
            for (Shipment shipment : shipments) {
                System.out.println(shipment);
            }
            System.out.println("Total records: " + shipments.size());
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
        }
    }
}