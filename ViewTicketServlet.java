package com.support.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.support.dao.TicketDAO;
import com.support.dao.TicketDAOImpl;
import com.support.model.Ticket;

@WebServlet("/viewTicket")
public class ViewTicketServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        TicketDAO dao = new TicketDAOImpl();
        List<Ticket> list = dao.getAllTickets();

        request.setAttribute("ticketList", list);

        request.getRequestDispatcher("view_tickets.jsp").forward(request, response);
    }
}