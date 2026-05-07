package com.bank.servlet;

import com.bank.dao.AccountDAO;
import com.bank.model.JointAccount;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/createAccount")
public class CreateAccountServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String accNum   = req.getParameter("accountNumber");
        String holder1  = req.getParameter("holder1Name");
        String holder2  = req.getParameter("holder2Name");
        double balance  = Double.parseDouble(req.getParameter("initialBalance"));

        JointAccount acc = new JointAccount(accNum, holder1, holder2, balance);

        try {
            new AccountDAO().createAccount(acc);
            res.sendRedirect("dashboard.jsp?acc=" + accNum + "&msg=Account Created Successfully!");
        } catch (Exception e) {
            req.setAttribute("error", "Error: " + e.getMessage());
            req.getRequestDispatcher("createAccount.jsp").forward(req, res);
        }
    }
}