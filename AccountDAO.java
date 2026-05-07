package com.bank.dao;

import com.bank.model.JointAccount;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountDAO {

    private static final String URL  = "jdbc:mysql://localhost:3306/bankdb";
    private static final String USER = "root";
    private static final String PASS = "your_password";

    private Connection getConnection() throws SQLException {
        try { Class.forName("com.mysql.cj.jdbc.Driver"); }
        catch (ClassNotFoundException e) { e.printStackTrace(); }
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Create Account
    public void createAccount(JointAccount acc) throws SQLException {
        String sql = "INSERT INTO joint_accounts (account_number, holder1_name, holder2_name, balance) VALUES (?,?,?,?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, acc.getAccountNumber());
            ps.setString(2, acc.getHolder1Name());
            ps.setString(3, acc.getHolder2Name());
            ps.setDouble(4, acc.getBalance());
            ps.executeUpdate();
        }
    }

    // Get Account by Account Number
    public JointAccount getAccount(String accountNumber) throws SQLException {
        String sql = "SELECT * FROM joint_accounts WHERE account_number = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new JointAccount(
                    rs.getInt("id"),
                    rs.getString("account_number"),
                    rs.getString("holder1_name"),
                    rs.getString("holder2_name"),
                    rs.getDouble("balance")
                );
            }
        }
        return null;
    }

    // Get All Accounts
    public List<JointAccount> getAllAccounts() throws SQLException {
        List<JointAccount> list = new ArrayList<>();
        String sql = "SELECT * FROM joint_accounts";
        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new JointAccount(
                    rs.getInt("id"),
                    rs.getString("account_number"),
                    rs.getString("holder1_name"),
                    rs.getString("holder2_name"),
                    rs.getDouble("balance")
                ));
            }
        }
        return list;
    }

    // Deposit
    public void deposit(String accountNumber, double amount) throws SQLException {
        String sql = "UPDATE joint_accounts SET balance = balance + ? WHERE account_number = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, amount);
            ps.setString(2, accountNumber);
            ps.executeUpdate();
        }
        logTransaction(accountNumber, "DEPOSIT", amount);
    }

    // Withdraw
    public boolean withdraw(String accountNumber, double amount) throws SQLException {
        JointAccount acc = getAccount(accountNumber);
        if (acc == null || acc.getBalance() < amount) return false;

        String sql = "UPDATE joint_accounts SET balance = balance - ? WHERE account_number = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, amount);
            ps.setString(2, accountNumber);
            ps.executeUpdate();
        }
        logTransaction(accountNumber, "WITHDRAWAL", amount);
        return true;
    }

    // Log Transaction
    private void logTransaction(String accountNumber, String type, double amount) throws SQLException {
        String sql = "INSERT INTO transactions (account_number, type, amount) VALUES (?,?,?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();
        }
    }

    // Get Transactions
    public List<String[]> getTransactions(String accountNumber) throws SQLException {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT type, amount, created_at FROM transactions WHERE account_number = ? ORDER BY created_at DESC";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accountNumber);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("type"),
                    String.valueOf(rs.getDouble("amount")),
                    rs.getString("created_at")
                });
            }
        }
        return list;
    }
}