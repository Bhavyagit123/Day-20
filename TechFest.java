package com.codegnan.oopexamples;

import java.util.Scanner;

public class TechFest {
	 private static int totalAttendees = 0;  // shared across all events
	    private int eventAttendees = 0;         // specific to each event

	    // Static method to update total attendees across all events
	    public static void updateTotalAttendees(int staticAttendees) {
	        if (staticAttendees < 0) {
	            System.out.println("Invalid input for total attendees!");
	            return;
	        }
	        if (totalAttendees + staticAttendees <= 300) {
	            totalAttendees += staticAttendees;
	        } else {
	            System.out.println("Cannot exceed 300 total attendees!");
	        }
	    }

	    // Non-static method to update attendees for a specific event
	    public void updateEventAttendees(int instanceAttendees) {
	        if (instanceAttendees < 0) {
	            System.out.println("Invalid input for event attendees!");
	            return;
	        }
	        if (eventAttendees + instanceAttendees <= 300) {
	            eventAttendees += instanceAttendees;
	        } else {
	            System.out.println("Cannot exceed 300 attendees for this event!");
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        int staticAttendees = sc.nextInt();   // input for total (static)
	        int instanceAttendees = sc.nextInt(); // input for event (instance)
	        
	        TechFest event = new TechFest();

	        // Update both counts
	        updateTotalAttendees(staticAttendees);
	        event.updateEventAttendees(instanceAttendees);

	        // Print updated counts
	        System.out.println(totalAttendees + " " + event.eventAttendees);

	        sc.close();
	    }

}
