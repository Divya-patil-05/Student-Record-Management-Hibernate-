package org.studentrecord.management;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import studentrecordmanagement_Utility.Hibernate_Utility;
import studentrecordmanagement_entity.Student;

public class Main_Method {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
          int choice;
		        do {
		            System.out.println("===== STUDENT RECORD MANAGEMENT =====");
		            System.out.println("1. Add Student");
		            System.out.println("2. View All Students");
		            System.out.println("3. Update Marks");
		            System.out.println("4. Delete Student");
		            System.out.println("5. Exit");
		            System.out.print("Enter choice : ");
		            choice = sc.nextInt();

		            switch (choice) {

		                case 1:
		                    addStudent(sc);
		                    break;

		                case 2:
		                    viewStudents();
		                    break;

		                case 3:
		                    updateMarks(sc);
		                    break;

		                case 4:
		                    deleteStudent(sc);
		                    break;

		                case 5:
		                    System.out.println("Code Exit");
		                    break;

		                default:
		                    System.out.println("Invalid Choice");
		            }

		        } while (choice != 5);

		        sc.close();
	
		    }

		    
		    // ADD Student
		    
		    public static void addStudent(Scanner sc) {
		        SessionFactory factory = Hibernate_Utility.getsessionfactory();
		        Session session= factory.openSession();
		        Transaction transaction = session.beginTransaction();

		        Student s = new Student();

		        System.out.print("Enter Name : ");
		        s.setName(sc.next());

		        System.out.print("Enter Email : ");
		        s.setEmail(sc.next());

		        System.out.print("Enter Course : ");
		        s.setCourse(sc.next());

		        System.out.print("Enter Marks : ");
		        s.setMarks(sc.nextInt());

		        session.persist(s);
		        transaction.commit();
		        session.close();

		        System.out.println("Added Student Information");
		    }

		    // VIEW Students
		   
		    public static void viewStudents() {
		        SessionFactory factory = Hibernate_Utility.getsessionfactory();
		        Session session=factory.openSession();
		        Transaction transaction = session.beginTransaction();
		        

		        System.out.println("*****Student_List****");
		        session.createQuery("Select *from Student", Student.class)
		               .list()
		               .forEach(System.out::println);

		        transaction.commit();
		        session.close();
		    }

		    
		    // UPDATE Marks
		    
		    public static void updateMarks(Scanner sc) {
		    	SessionFactory factory = Hibernate_Utility.getsessionfactory();
		        Session session= factory.openSession();
		        Transaction transaction = session.beginTransaction();
		        
		        System.out.print("Enter Student ID to Update : ");
		        int id = sc.nextInt();

		        Student s = session.find(Student.class, id);
		        if (s == null) {
		            System.out.println(" Student Not Found!");
		            return;
		        }

		        System.out.print("Enter New Marks : ");
		        s.setMarks(sc.nextInt());

		        session.persist(s);
		        transaction.commit();
		        session.close();

		        System.out.println("✔ Marks Updated!");
		    }

		    
		    // DELETE Student
		    
		    public static void deleteStudent(Scanner sc) {
		    	SessionFactory factory = Hibernate_Utility.getsessionfactory();
		        Session session= factory.openSession();
		        Transaction transaction = session.beginTransaction();
		        
		        System.out.print("Enter Student ID to Delete : ");
		        int id = sc.nextInt();

		        Student s = session.get(Student.class, id);
		        if (s == null) {
		            System.out.println(" Student Not Found!");
		            return;
		        }

		        session.persist(s);
		        transaction.commit();
		        session.close();

		        System.out.println(" Student Deleted!");
		    }


	}


