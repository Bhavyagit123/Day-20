package com.codegnan.oopexamples;

import java.util.Scanner;

public class FestiveEvents {
	static int totalTickets;   // shared total
    int[] concerts;            // individual concert ticket counts

    // Constructor
    FestiveEvents(int[] concerts) {
        this.concerts = concerts;
        totalTickets = 0;
        for (int t : concerts) {
            totalTickets += t;
        }
    }

    // Static Method: Update total tickets
    static void updateTotal(int tickets) {
        if (tickets < 0) {
            throw new IllegalArgumentException("Tickets cannot be negative");
        }
        totalTickets += tickets;
    }

    // Non-static Method: Update tickets for a specific concert
    void updateConcert(int index, int tickets) {
        if (tickets < 0) {
            throw new IllegalArgumentException("Tickets cannot be negative");
        }
        if (concerts[index] + tickets > 5000) {
            throw new IllegalArgumentException("Concert ticket limit exceeded");
        }
        concerts[index] += tickets;
        totalTickets += tickets;
    }

    // Display updated concert array
    void displayConcerts() {
        for (int t : concerts) {
            System.out.print(t + " ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int index = sc.nextInt();
        int staticTickets = sc.nextInt();
        int instanceTickets = sc.nextInt();

        FestiveEvents fe = new FestiveEvents(arr);

        // Update total tickets (static)
        FestiveEvents.updateTotal(staticTickets);

        // Update specific concert tickets (instance)
        fe.updateConcert(index, instanceTickets);

        // Output
        System.out.println(FestiveEvents.totalTickets);
        fe.displayConcerts();

        }
    
  }

