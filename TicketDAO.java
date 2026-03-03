package com.support.dao;

import java.util.List;
import com.support.model.Ticket;

public interface TicketDAO {

    boolean addTicket(Ticket ticket);

    List<Ticket> getAllTickets();

    boolean updateTicket(Ticket ticket);

    boolean deleteTicket(int ticketid);

    Ticket searchTicket(int ticketid);
}