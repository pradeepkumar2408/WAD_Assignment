package com.support.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.support.dao.TicketDAO;
import com.support.dao.TicketDAOImpl;
import com.support.model.Ticket;

@WebServlet("/addTicket")
public class AddTicketServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String issuedescription = request.getParameter("issuedescription");
        String priority = request.getParameter("priority");
        String status = request.getParameter("status");

        Ticket ticket = new Ticket(username, issuedescription, priority, status);

        TicketDAO dao = new TicketDAOImpl();
        dao.addTicket(ticket);

        response.sendRedirect("viewTicket");
    }
}