package com.railway.model;

public class Ticket {
    private static int counter = 1000;
    private int ticketId;
    private int trainNumber;
    private String passengerName;

    public Ticket(int trainNumber, String passengerName) {
        this.ticketId = counter++;
        this.trainNumber = trainNumber;
        this.passengerName = passengerName;
    }

    public int getTicketId() { return ticketId; }
    public int getTrainNumber() { return trainNumber; }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId + 
               " | Train: " + trainNumber + 
               " | Passenger: " + passengerName;
    }
}
