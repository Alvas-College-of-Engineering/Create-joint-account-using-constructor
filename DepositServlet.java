package com.bank.servlet;

import com.bank.dao.AccountDAO;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/deposit")
public class DepositServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String accNum = req.getParameter("accountNumber");
        double amount = Double.parseDouble(req.getParameter("amount"));

        try {
            new AccountDAO().deposit(accNum, amount);
            res.sendRedirect("dashboard.jsp?acc=" + accNum + "&msg=Deposited ₹" + amount + " successfully!");
        } catch (Exception e) {
            res.sendRedirect("dashboard.jsp?acc=" + accNum + "&error=" + e.getMessage());
        }
    }
}