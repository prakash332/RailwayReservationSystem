package com.railway.main;

import java.util.Scanner;
import com.railway.manager.ReservationSystem;
import com.railway.manager.FileManager;

public class RailwayReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReservationSystem system = new ReservationSystem();
        int choice;

        do {
            System.out.println("\n===== Railway Reservation System =====");
            System.out.println("1. View Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. View Booked Tickets (Session)");
            System.out.println("5. View Ticket History (File)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    system.showTrains();
                    break;
                case 2:
                    sc.nextLine();
                    System.out.print("Enter Passenger Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Train Number: ");
                    int tn = sc.nextInt();
                    system.bookTicket(name, tn);
                    break;
                case 3:
                    System.out.print("Enter Ticket ID to Cancel: ");
                    int id = sc.nextInt();
                    system.cancelTicket(id);
                    break;
                case 4:
                    system.showBookedTickets();
                    break;
                case 5:
                    try {
                        FileManager.readTickets();
                    } catch (Exception e) {
                        System.out.println("Error reading file.");
                    }
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}
