package has_a;

import java.util.Scanner;

public class StudentUser {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Student's Name :");
	String name = sc.next();
	System.out.print("Student's ID :");
	int sid = sc.nextInt();
	System.out.print("Student's Degree :");
	String degree = sc.next();
	Student s = new Student (name, sid, degree);
	while(true) {
	System.out.println("1. Paper Evaluation\n2. Student Result\n3. Exit");
	int ch = sc.nextInt();
	switch(ch) {
	case 1 -> {
		System.out.print("Enter Marks :");
		System.out.print("Maths : ");
		s.getMarks().setMaths(sc.nextInt());
		System.out.print("Physics : ");
		s.getMarks().setPhysics(sc.nextInt());
		System.out.print("Chemistry : ");
		s.getMarks().setChemistry(sc.nextInt());
		s.getMarks()
		.setTotal(s.getMarks().getMaths() + s.getMarks().getPhysics() + s.getMarks().getChemistry()); 
				s.getMarks().setAvg(s.getMarks().getTotal() / 3);
				double avg = s.getMarks().getAvg();
				char grade;
				if (avg > 90)
					grade = 'O';
				else if (avg > 70)
					grade = 'A';
				else if (avg > 50)
					grade = 'B';
				else if (avg > 35)
					grade = 'C';
				else
					grade = 'F';
				s.getMarks().setGrade(grade);
				System.out.println("Evaluation Completed ...");
	}
	case 2 -> {
		System.out.println("******* Student Results *******");
		System.out.println("---------------------------------");
		System.out.println("Maths : "+s.getMarks().getMaths());
		System.out.println("Physics : "+s.getMarks().getPhysics());
		System.out.println("Chemistry : "+s.getMarks().getChemistry());
		System.out.println("Total Marks Obtained : "+s.getMarks().getTotal());
		System.out.println("Average Marks : "+s.getMarks().getAvg() + "%");
		System.out.println("Grade : "+s.getMarks().getGrade());
	}
	case 3 -> {
		System.out.println("Thank you ..."); 
	      }
	   }
    }
  }
}
