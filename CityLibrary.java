package com.codegnan.oopexamples;

import java.util.Scanner;

public class CityLibrary {
	static int totalFines;
    int[] patrons;

    // Constructor: calculates initial total
    CityLibrary(int[] patrons) {
        this.patrons = patrons;
        totalFines = 0;
        for (int fine : patrons) {
            totalFines += fine;
        }
    }

    // Static method: update total fines
    static void updateTotal(int staticFines) {
        if (staticFines < 0) {
            return; // ignore invalid
        }
        if (totalFines + staticFines <= 100) {
            totalFines += staticFines;
        }
    }

    // Non-static method: update specific patron
    void updatePatron(int index, int instanceFines) {
        if (instanceFines < 0) {
            return; // ignore invalid
        }
        // Check patron does not exceed 100
        if (patrons[index] + instanceFines <= 100) {
            patrons[index] += instanceFines;
            totalFines += instanceFines; // also add to total (does not exceed limit)
        }
    }

    // Display array
    void displayPatrons() {
        for (int i = 0; i < patrons.length; i++) {
            System.out.print(patrons[i]);
            if (i < patrons.length - 1) System.out.print(" ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] fines = new int[n];

        for (int i = 0; i < n; i++) {
            fines[i] = sc.nextInt();
        }

        int index = sc.nextInt();
        int staticFines = sc.nextInt();
        int instanceFines = sc.nextInt();

        CityLibrary ls = new CityLibrary(fines);

        // Update static total
        CityLibrary.updateTotal(staticFines);

        // Update specific patron
        ls.updatePatron(index, instanceFines);

        // Output results
        System.out.println(CityLibrary.totalFines);
        ls.displayPatrons();

}
}

