package com.railway.manager;

import java.util.*;
import com.railway.model.Train;
import com.railway.model.Ticket;

public class ReservationSystem {
    private Map<Integer, Train> trains = new HashMap<>();
    private Map<Integer, Ticket> tickets = new HashMap<>();

    public ReservationSystem() {
        trains.put(101, new Train(101, "Express Line", 50));
        trains.put(202, new Train(202, "Mountain Rider", 40));
        trains.put(303, new Train(303, "City Rapid", 60));
    }

    public void showTrains() {
        System.out.println("----- Available Trains -----");
        for (Train t : trains.values()) System.out.println(t);
    }

    public void bookTicket(String name, int trainNumber) {
        try {
            Train train = trains.get(trainNumber);
            if (train == null) throw new Exception("Invalid train number.");

            if (train.bookSeat()) {
                Ticket ticket = new Ticket(trainNumber, name);
                tickets.put(ticket.getTicketId(), ticket);
                FileManager.saveTicket(ticket);
                System.out.println("Booking Successful! " + ticket);
            } else {
                System.out.println("No seats available.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void cancelTicket(int ticketId) {
        Ticket ticket = tickets.remove(ticketId);
        if (ticket == null) {
            System.out.println("Ticket not found!");
            return;
        }
        Train train = trains.get(ticket.getTrainNumber());
        train.cancelSeat();
        System.out.println("Ticket Cancelled: " + ticketId);
    }

    public void showBookedTickets() {
        System.out.println("----- Booked Tickets (Session) -----");
        if (tickets.isEmpty()) System.out.println("No tickets booked yet.");
        else tickets.values().forEach(System.out::println);
    }
}
