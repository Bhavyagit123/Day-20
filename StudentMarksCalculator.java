package com.codegnan.oopexamples;

public class StudentMarksCalculator {
	String name;
	int[] marks;
	
	public void setDetails(String n,int[] m) {
		name=n;
		marks=m;
	}
	public int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }
	
	public double calculateAverage() {
		int total=calculateTotal();
		return (double) total/marks.length;
	}
	public void displayDetails() {
		int total=calculateTotal();
		double average=calculateAverage();
		System.out.println("Name:"+name);
		System.out.println("Total:"+total);
		System.out.println("Average:"+average);
		
		
	}

	public static void main(String[] args) {
		StudentMarksCalculator sm=new StudentMarksCalculator();
		int[] marks= {85,80,90,88,98};
		sm.setDetails("Bhavya",marks);
		sm.displayDetails();

	}


}
