package Student;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
	
	Scanner scanner=new Scanner(System.in);
	ArrayList<Student> students=new ArrayList<>();

	public static void main(String[] args) {
	
		StudentManagement studentManagement=new StudentManagement();
		studentManagement.menu();
	}
		public void menu() {
				
			int choice;
		
		    while(true) 
		    {
			    System.out.println("---Student Record Management System---");
			    System.out.println("1.Add Student   \n2.View Students   \n3.Update Student   \n4.Delete Student   \n5.Exit");
			    System.out.println("Enter your choice:");
			    choice=scanner.nextInt();
			
			    switch(choice)
			    {
			        case 1:
				        addStudent();
				        break;
			        case 2:
				        viewStudents();
				        break;
			        case 3:
				        updateStudent();
				        break;
			        case 4:
				        deleteStudent();
				        break;
			        case 5:
				        System.out.println("End of the Program...Thank You!");
				        System.exit(0);
			        default:
				        System.out.println("Invalid choice!Enter the Valid choice");
				   
			    }
		    }
		
	  }
	
	 public void addStudent() {
		 
		 System.out.println("Enter Student ID:");
		 int id=scanner.nextInt();
		 scanner.nextLine();
		 System.out.println("Enter Student Name:");
		 String name=scanner.nextLine();
		 System.out.println("Enter Student Marks:");
		 double marks=scanner.nextDouble();
		 
		 students.add(new Student(id, name, marks));
		 System.out.println("Student Added Successfully...");
		 
	 }
	 
	 public void viewStudents() {
		 
		 if(students.isEmpty()) {
			 System.out.println("No Students found...");
		 }
		 else {
			 for(Student s:students) {
				 s.display();
			 }
		 }
	 }
	 
	 public void updateStudent() {
		 
		 System.out.println("Enter the Student Id to Update:");
		 int id=scanner.nextInt();
		 scanner.nextLine();
		 
		 for(Student s:students) {
			 if(s.id==id) {
				 System.out.println("Enter New Name:");
				 s.name=scanner.nextLine();
				 System.out.println("Enter New Marks:");
				 s.marks=scanner.nextDouble();
				 System.out.println("Student Updated...");
				 return;
			 }
		 }
		
		  System.out.println("Student not found...");
	 }
	 
	 public void deleteStudent() {
		
		 System.out.println("Enter the Student Id to delete:");
		 int id=scanner.nextInt();
		 scanner.nextLine();
		 
		 for(Student s:students) {
			 if(s.id==id) {
				 students.remove(s);
				 System.out.println("Student Deleted...");
				 return;
			 }
		 }
		 
		  System.out.println("Student not found...");
		 
	 }	 

}
