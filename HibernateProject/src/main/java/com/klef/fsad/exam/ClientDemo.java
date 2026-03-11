package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.time.LocalDate;

/**
 * ClientDemo
 * ──────────
 * Demonstrates two Hibernate operations on the CustomerAccount entity:
 *   I.  Insert a new record into the database.
 *   II. Update Name / Status fields based on the ID.
 *
 * Package  : com.klef.fsad.exam
 * Database : fsadexam
 */
public class ClientDemo {

    // ─────────────────────────────────────────────────────────────────────────
    // I.  INSERT OPERATION
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Inserts a new CustomerAccount record into the database.
     *
     * @return the auto-generated ID of the newly inserted record
     */
    public static int insertCustomerAccount() {

        System.out.println("\n═══════════════════════════════════════");
        System.out.println("  OPERATION I  –  INSERT NEW RECORD");
        System.out.println("═══════════════════════════════════════");

        SessionFactory sf  = HibernateUtil.getSessionFactory();
        Session        session = sf.openSession();
        Transaction    tx      = null;
        int            generatedId = -1;

        try {
            tx = session.beginTransaction();

            // Build a new CustomerAccount object
            CustomerAccount account = new CustomerAccount(
                "Ravi Kumar",                    // name
                "Premium savings account",       // description
                LocalDate.of(2024, 6, 15),       // account opening date
                "ACTIVE",                        // status
                "ravi.kumar@example.com",        // email
                "9876543210",                    // phone
                "SAVINGS",                       // account type
                75000.00                         // initial balance
            );

            // Persist – Hibernate generates the ID via AUTO_INCREMENT
            session.save(account);

            tx.commit();

            generatedId = account.getId();
            System.out.println("✔  Record inserted successfully!");
            System.out.println("   Auto-generated ID : " + generatedId);
            System.out.println(account);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("✘  Insert failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }

        return generatedId;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // II.  UPDATE OPERATION
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Updates the Name and Status fields of an existing CustomerAccount.
     *
     * @param accountId   ID of the record to update
     * @param newName     new name value  (pass null to keep existing)
     * @param newStatus   new status value (pass null to keep existing)
     */
    public static void updateCustomerAccount(int accountId,
                                             String newName,
                                             String newStatus) {

        System.out.println("\n═══════════════════════════════════════");
        System.out.println("  OPERATION II –  UPDATE RECORD (ID=" + accountId + ")");
        System.out.println("═══════════════════════════════════════");

        SessionFactory sf      = HibernateUtil.getSessionFactory();
        Session        session = sf.openSession();
        Transaction    tx      = null;

        try {
            tx = session.beginTransaction();

            // Fetch the persistent object by primary key
            CustomerAccount account =
                    session.get(CustomerAccount.class, accountId);

            if (account == null) {
                System.out.println("✘  No record found with ID = " + accountId);
                tx.rollback();
                return;
            }

            System.out.println("   Before update:");
            System.out.println(account);

            // Apply updates only when a new value is supplied
            if (newName != null && !newName.isBlank()) {
                account.setName(newName);
            }
            if (newStatus != null && !newStatus.isBlank()) {
                account.setStatus(newStatus);
            }

            // Hibernate detects changes on the persistent object
            // and generates an UPDATE SQL on commit (dirty checking)
            session.update(account);
            tx.commit();

            System.out.println("\n✔  Record updated successfully!");
            System.out.println("   After update:");
            System.out.println(account);

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.err.println("✘  Update failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // MAIN METHOD  –  entry point
    // ─────────────────────────────────────────────────────────────────────────

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   Hibernate CustomerAccount Demo          ║");
        System.out.println("║   Database : fsadexam                     ║");
        System.out.println("║   Package  : com.klef.fsad.exam           ║");
        System.out.println("╚══════════════════════════════════════════╝");

        try {
            // ── OPERATION I: INSERT ────────────────────────────────────────
            int newId = insertCustomerAccount();

            // ── OPERATION II: UPDATE (using the just-inserted ID) ──────────
            if (newId != -1) {
                updateCustomerAccount(
                    newId,
                    "Ravi Kumar Reddy",   // updated name
                    "INACTIVE"            // updated status
                );
            }

        } finally {
            // Always close the SessionFactory on exit
            HibernateUtil.shutdown();
        }

        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║   Demo completed successfully!            ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
