package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * CustomerAccount Entity Class
 * Maps to the 'customer_account' table in the 'fsadexam' database.
 *
 * Package  : com.klef.fsad.exam
 * Author   : KLEF FSAD Student
 * Database : fsadexam
 */
@Entity
@Table(name = "customer_account")
public class CustomerAccount {

    // ─────────────────────────────────────────────────────────────────────────
    // PRIMARY KEY  –  auto-generated
    // ─────────────────────────────────────────────────────────────────────────
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // AUTO_INCREMENT in MySQL
    @Column(name = "account_id")
    private int id;

    // ─────────────────────────────────────────────────────────────────────────
    // REQUIRED ATTRIBUTES
    // ─────────────────────────────────────────────────────────────────────────

    /** Full name of the account holder */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /** Short description / notes about the account */
    @Column(name = "description", length = 255)
    private String description;

    /** Date the account was opened / created */
    @Column(name = "account_date")
    private LocalDate date;

    /**
     * Account status.
     * Typical values: ACTIVE, INACTIVE, SUSPENDED, CLOSED
     */
    @Column(name = "status", length = 20)
    private String status;

    // ─────────────────────────────────────────────────────────────────────────
    // ADDITIONAL ATTRIBUTES
    // ─────────────────────────────────────────────────────────────────────────

    /** Customer's email address */
    @Column(name = "email", unique = true, length = 150)
    private String email;

    /** Customer's phone number */
    @Column(name = "phone", length = 15)
    private String phone;

    /** Type of account: SAVINGS, CURRENT, BUSINESS, etc. */
    @Column(name = "account_type", length = 30)
    private String accountType;

    /** Current balance of the account */
    @Column(name = "balance")
    private double balance;

    // ─────────────────────────────────────────────────────────────────────────
    // CONSTRUCTORS
    // ─────────────────────────────────────────────────────────────────────────

    /** No-arg constructor required by Hibernate */
    public CustomerAccount() {}

    /** Convenience constructor for inserting a full record */
    public CustomerAccount(String name, String description, LocalDate date,
                           String status, String email, String phone,
                           String accountType, double balance) {
        this.name        = name;
        this.description = description;
        this.date        = date;
        this.status      = status;
        this.email       = email;
        this.phone       = phone;
        this.accountType = accountType;
        this.balance     = balance;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // GETTERS & SETTERS
    // ─────────────────────────────────────────────────────────────────────────

    public int getId()                  { return id; }
    public void setId(int id)           { this.id = id; }

    public String getName()             { return name; }
    public void setName(String name)    { this.name = name; }

    public String getDescription()      { return description; }
    public void setDescription(String d){ this.description = d; }

    public LocalDate getDate()          { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus()           { return status; }
    public void setStatus(String status){ this.status = status; }

    public String getEmail()            { return email; }
    public void setEmail(String email)  { this.email = email; }

    public String getPhone()            { return phone; }
    public void setPhone(String phone)  { this.phone = phone; }

    public String getAccountType()           { return accountType; }
    public void setAccountType(String type)  { this.accountType = type; }

    public double getBalance()               { return balance; }
    public void setBalance(double balance)   { this.balance = balance; }

    // ─────────────────────────────────────────────────────────────────────────
    // toString  –  useful for console output
    // ─────────────────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return "CustomerAccount {" +
               "\n  ID          = " + id +
               "\n  Name        = " + name +
               "\n  Description = " + description +
               "\n  Date        = " + date +
               "\n  Status      = " + status +
               "\n  Email       = " + email +
               "\n  Phone       = " + phone +
               "\n  AccountType = " + accountType +
               "\n  Balance     = " + balance +
               "\n}";
    }
}
