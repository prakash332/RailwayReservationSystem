package com.railway.manager;

import java.io.*;
import com.railway.model.Ticket;

public class FileManager {
    private static final String FILE_NAME = "src/com/railway/data/tickets.txt";

    public static void saveTicket(Ticket ticket) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(ticket.toString());
            writer.newLine();
        }
    }

    public static void readTickets() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("No previous tickets found.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
