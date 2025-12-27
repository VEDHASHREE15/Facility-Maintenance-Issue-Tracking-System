package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int ticketId;

    private String title;
    private String description;

    public Ticket()
     {

     }

    public int getTicketId() 
    {
         return ticketId; 
    }
    public void setTicketId(int ticketId) 
    {
         this.ticketId = ticketId;
    }

    public String getTitle()
     {
         return title;
     }
    public void setTitle(String title)
     {
         this.title = title;
     }

    public String getDescription()
     {
         return description;
     }
    public void setDescription(String description) 
    {
         this.description = description; 
    }
}
