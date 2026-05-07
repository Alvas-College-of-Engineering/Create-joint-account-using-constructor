package com.bank.servlet;

import com.bank.dao.AccountDAO;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/withdraw")
public class WithdrawServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String accNum = req.getParameter("accountNumber");
        double amount = Double.parseDouble(req.getParameter("amount"));

        try {
            boolean success = new AccountDAO().withdraw(accNum, amount);
            if (success) {
                res.sendRedirect("dashboard.jsp?acc=" + accNum + "&msg=Withdrawn ₹" + amount + " successfully!");
            } else {
                res.sendRedirect("dashboard.jsp?acc=" + accNum + "&error=Insufficient balance!");
            }
        } catch (Exception e) {
            res.sendRedirect("dashboard.jsp?acc=" + accNum + "&error=" + e.getMessage());
        }
    }
}