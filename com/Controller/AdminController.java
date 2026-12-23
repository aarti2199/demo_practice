package com.Controller;

import java.util.Scanner;

import com.Model.Credentials;
import com.ServiceIMPL.Administration;

public class AdminController {

//	static Scanner scanner = new Scanner(System.in);
//	Credentials credentials = new Credentials();
//
//	public void credentials() {
//
//		credentials.setUser_Id("agw_21");
//		credentials.setPassword("ABC@1234");
//		int numOfAttemps = 3;
//
//		for (int i = 1; i <= numOfAttemps; i++) {
//
//			System.out.println("Enter Your User_Id: ");
//			String userId = scanner.next();
//			System.out.println("Enter PassWord.");
//			String passwrd = scanner.next();
//
//			if (credentials.getUser_Id().equals(userId) && credentials.getPassword().equals(passwrd)) {
//				System.out.println("LOGIN SUCCESSFULLY!");
//				displayDetails();
//				break;
//			}
//
//			int attemptRemained = numOfAttemps - i;
//
//			if (attemptRemained > 0) {
//				System.out.println(attemptRemained + " attempt remained.");
//			}
//		}
//
//		throw new SecurityException("INVALID USER_NAME AND PASSWORD. TRY AFTER SOME TIME!");
//	}

	public void displayDetails() {

		Administration admin = new Administration();
		Scanner sc = new Scanner(System.in);
		System.out.println("******** WEL-COME TO THE EXPONENT IT SERVICES, AKURDI ********\n");

		boolean flag = true;

		while (flag) {

			System.out.println("            ========================================");
			System.out.println("           |*********        Menue        **********|");
			System.out.println("            ========================================");
			System.out.println("           |             1. Add Course              |");
			System.out.println("            ----------------------------------------");
			System.out.println("           |       2. Display Course Details        |");
			System.out.println("            ----------------------------------------");
			System.out.println("           |            3. Add Faculty              |");
			System.out.println("            ----------------------------------------");
			System.out.println("           |       4. Display Faculty Details       |");
			System.out.println("            ----------------------------------------");
			System.out.println("           |             5. Add Batch               |");
			System.out.println("            ----------------------------------------");
			System.out.println("           |       6. Display Batch Details         |");
			System.out.println("            ----------------------------------------");
			System.out.println("           |         7. Register Student            |");
			System.out.println("            ----------------------------------------");
			System.out.println("           |       8. Display Student Details       |");
			System.out.println("            ----------------------------------------");
			System.out.println("           |           9. Update Details            |");
			System.out.println("            ----------------------------------------");
			System.out.println("           |          10. Delete Details            |");
			System.out.println("            ----------------------------------------");
			System.out.println("           |                11. Exit                |");
			System.out.println("            ========================================");

			System.out.println("\nENTER CHOICE FROM THE MENUE DESIGNED :");
			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				admin.addCourse();
				break;
			case 2:
				admin.displayCourseDetails();
				break;
			case 3:
				admin.addFaculty();
				break;
			case 4:
				admin.displayFacultyDetails();
				break;
			case 5:
				admin.addBatch();
				break;
			case 6:
				admin.displayBatchDetails();
				break;
			case 7:
				admin.addStudent();
				break;
			case 8:
				admin.displayStudentDetails();
				break;
			case 9:
				admin.updateDetails();
				break;
			case 10:
				admin.deleteDetails();
				break;
			case 11:
				System.out.println("APPLICATION EXECUTED SUCCESSFULLY!");
				System.out.println("LOGOUT SUCCESSFULLY!");
				flag = false;
				break;
			default:
				System.out.println("INVALID CHOICE. PLEASE ENTER CHOICE FROM MENUE PROPERLY.");
				break;
			}
		}

	}

	public static void main(String[] args) {

		AdminController ac = new AdminController();
		ac.displayDetails();
		
//		boolean flag = true;
//
//		if (true) {
//
//			try {
//				ac.credentials();
//			} catch (SecurityException se) {
//				System.out.println(se);
//				System.out.println("\nBLOCKED. PLEASE TRY AFTER NEXT 24 HR.");
//				flag = false;
//			}
//		}
	}

}
