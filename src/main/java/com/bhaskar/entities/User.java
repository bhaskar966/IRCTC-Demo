package com.bhaskar.entities;

import java.util.List;

public class User {

    private String name;
    private String password;
    private String hashed_password;
    private List<Ticket> tickets_booked;
    private String userId;


    public User(
            String name,
            String password,
            String hashed_password,
            List<Ticket> ticketsBooked,
            String userId
    ){
        this.name = name;
        this.password = password;
        this.tickets_booked = ticketsBooked;
        this.userId = userId;
        this.hashed_password = hashed_password;
    }

    public User(){}

    public String getName(){
        return name;
    }

    public  String getPassword(){
        return password;
    }

    public String getHashed_password(){
        return hashed_password;
    }

    public List<Ticket> get_tickets_booked(){
        return tickets_booked;
    }

    public void printTicketList(){
        for (Ticket ticket : tickets_booked) {
            System.out.println(ticket.getTicketInfo());
        }
    }

    public String getUserId(){
        return  userId;
    }

    public void setHashed_password(String hashed_password){
        this.hashed_password = hashed_password;
    }

    public void set_tickets_booked(List<Ticket> ticketList){
        this.tickets_booked = ticketList;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
    public void setName(String name) {
        this.name = name;
    }
}
