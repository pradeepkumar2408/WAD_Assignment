package com.support.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.support.dao.TicketDAO;
import com.support.dao.TicketDAOImpl;
import com.support.model.Ticket;

@WebServlet("/updateTicket")
public class UpdateTicketServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        TicketDAO dao = new TicketDAOImpl();
        Ticket ticket = dao.searchTicket(id);

        request.setAttribute("ticket", ticket);
        request.getRequestDispatcher("update_ticket.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("ticketid"));
        String username = request.getParameter("username");
        String issuedescription = request.getParameter("issuedescription");
        String priority = request.getParameter("priority");
        String status = request.getParameter("status");

        Ticket ticket = new Ticket(id, username, issuedescription, priority, status);

        TicketDAO dao = new TicketDAOImpl();
        dao.updateTicket(ticket);

        response.sendRedirect("viewTicket");
    }
}