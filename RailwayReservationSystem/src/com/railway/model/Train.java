package com.railway.model;

public class Train {
    private int trainNumber;
    private String trainName;
    private int totalSeats;
    private int availableSeats;

    public Train(int trainNumber, String trainName, int totalSeats) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public int getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public int getAvailableSeats() { return availableSeats; }

    public boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        }
        return false;
    }

    public void cancelSeat() {
        if (availableSeats < totalSeats) availableSeats++;
    }

    @Override
    public String toString() {
        return trainNumber + " - " + trainName + " | Available Seats: " + availableSeats;
    }
}
