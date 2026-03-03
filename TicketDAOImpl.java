package com.support.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.support.model.Ticket;
import com.support.util.DBConnection;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.support.model.Ticket;
import com.support.util.DBConnection;

public class TicketDAOImpl implements TicketDAO {

    private Connection con;

    public TicketDAOImpl() {
        con = DBConnection.getConnection();
        System.out.println(con);
    }

    @Override
    public boolean addTicket(Ticket ticket) {

        boolean status = false;

        try {
            String sql = "INSERT INTO tickets(username, issuedescription, priority, status) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, ticket.getUsername());
            ps.setString(2, ticket.getIssuedescription());
            ps.setString(3, ticket.getPriority());
            ps.setString(4, ticket.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public List<Ticket> getAllTickets() {

        List<Ticket> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM tickets";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Ticket ticket = new Ticket();

                ticket.setTicketid(rs.getInt("ticketid"));
                ticket.setUsername(rs.getString("username"));
                ticket.setIssuedescription(rs.getString("issuedescription"));
                ticket.setPriority(rs.getString("priority"));
                ticket.setStatus(rs.getString("status"));

                list.add(ticket);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean updateTicket(Ticket ticket) {

        boolean status = false;

        try {
            String sql = "UPDATE tickets SET username=?, issuedescription=?, priority=?, status=? WHERE ticketid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, ticket.getUsername());
            ps.setString(2, ticket.getIssuedescription());
            ps.setString(3, ticket.getPriority());
            ps.setString(4, ticket.getStatus());
            ps.setInt(5, ticket.getTicketid());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean deleteTicket(int ticketid) {

        boolean status = false;

        try {
            String sql = "DELETE FROM tickets WHERE ticketid=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, ticketid);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public Ticket searchTicket(int ticketid) {

        Ticket ticket = null;

        try {
            String sql = "SELECT * FROM tickets WHERE ticketid=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, ticketid);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ticket = new Ticket();

                ticket.setTicketid(rs.getInt("ticketid"));
                ticket.setUsername(rs.getString("username"));
                ticket.setIssuedescription(rs.getString("issuedescription"));
                ticket.setPriority(rs.getString("priority"));
                ticket.setStatus(rs.getString("status"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ticket;
    }
}