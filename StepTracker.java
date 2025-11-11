package com.codegnan.oopexamples;

import java.util.Scanner;

public class StepTracker {
int steps;
	
	public void steps(int steps) {
		 this.steps=steps;
	}
	public void display() {
		if(steps>10000) {
			System.out.println("Excellent!");
		}else {
			if(steps>=5000) {
				System.out.println("Good job!");
			}else {
				System.out.println("Keep going!");
			}
		}
	}

	public static void main(String[] args) {
		Scanner scanner=new Scanner(System.in);
		int steps=scanner.nextInt();
		StepTracker st=new StepTracker();
		st.steps(steps);
		st.display();		

	}


}
