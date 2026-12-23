package com.ServiceIMPL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

import com.ConnectionsWIthDB.DB_Connection;
import com.Model.Batch;
import com.Model.Course;
import com.Model.Faculty;
import com.Model.Student;
import com.Service.Department;
import com.Validations.Validator;

public class Administration implements Department, Comparable<Administration> {

	Set<Course> course_Set = new HashSet<Course>();
	Set<Faculty> faculty_Set = new HashSet<Faculty>();
	Set<Batch> batch_Set = new HashSet<Batch>();
	Set<Student> stud_Set = new HashSet<Student>();

	Scanner scanner = new Scanner(System.in);

	@Override
	public void addStudent() {

		System.out.println("Enter How Many Students You Want To Add:");
		int num = scanner.nextInt();
//batch
		for (int i = 0; i < num; i++) {

			int studNo = i + 1;
			Student stud = new Student();
			System.out.println("--------- Student - " + studNo + "---------");

			int sId = stud.getsId();
			int sID = sId + i;
			stud.setsId(sID);
			System.out.println("Enter Student ID : " + sID);

			scanner.nextLine();
			System.out.println("Enter Student Name : ");
			stud.setName(scanner.nextLine());

			scanner.nextLine();
			System.out.println("Enter Address : ");
			stud.setAddress(Validator.address());

//			System.out.println("Enter Contact Number : ");
			stud.setContactNumber(Validator.contactNumber());

//			System.out.println("Enter Email Address : ");
			stud.setEmail(Validator.email());

			System.out.println("Enter Joining Date (dd/mm/yyyy) : ");
			stud.setFull_joining_date(scanner.next());

			System.out.println("Enter Passing Year (mm/yyyy) : ");
			stud.setPassing_year(scanner.next());

			System.out.println("Enter Fees Paid Status (paid/pending) : ");
			stud.setFees_paid_status(scanner.next());

			long enrollmentNo = (long) (Math.random() * Math.pow(10, 9));
			stud.setEnrollment_number(enrollmentNo);
			System.out.println("Enrollment Number : " + enrollmentNo);

			System.out.println("Enter Batch ID that you want to assign to the Student : ");
			int bid = scanner.nextInt();
		
			boolean present = true;
			
			for (Batch b : batch_Set) {
				if (b.getbId() == bid) {
					stud.setBatch(b);
					present = true;
				}
			}
			stud_Set.add(stud);

			if (!present)
				System.out.println("INVALID COURSE ID! PLEASE TRY AGAIN.");
		}

		System.out.println("STUDENT ADDED SUCCESSFULLY!");
	}

	@Override
	public void displayStudentDetails() {

		for (Student s : stud_Set) {
			System.out.println(s);
		}
	}

	@Override
	public void addBatch() {

		System.out.println("Enter How Many Batches You Want To Add:");
		int num = scanner.nextInt();
//faculty
		for (int i = 0; i < num; i++) {
			int batchNo = i + 1;
			Batch batch = new Batch();

			System.out.println("--------- Batch - " + batchNo + "---------");
			int batchID = batch.getbId();
			int bID = batchID + i;
			batch.setbId(bID);
			System.out.println("Enter Batch ID : " + bID);

			scanner.nextLine();
			System.out.println("Enter Batch Name : ");
			batch.setBatchName(scanner.nextLine());

			scanner.nextLine();
			System.out.println("Enter Batch Location : ");
			batch.setBatch_location(scanner.nextLine());

			System.out.println("Enter Batch Starting Date : ");
			batch.setBatch_start_date(scanner.next());

			System.out.println("Enter Batch End Date : ");
			batch.setBatch_end_date(scanner.next());

			System.out.println("Enter Batch Timing : ");
			batch.setBatch_timing(scanner.next());

			System.out.println("Enter Faculty ID that you want to assign to the Batch : ");
			int fid = scanner.nextInt();
			boolean present = true;
			for (Faculty f : faculty_Set) {
				if (f.getfId() == fid) {
					batch.setFaculty(f);
					present = true;
				}
			}
			batch_Set.add(batch);
			if (!present)
				System.out.println("INVALI BATCH ID.");
		}
		System.out.println("BATCH ADDED SUCCESSFULLY!");
	}

	@Override
	public void displayBatchDetails() {

		for (Batch b : batch_Set) {
			System.out.println(b);
		}
	}

	@Override
	public void addFaculty() {

		System.out.println("Enter How Many Faculty You Want To Add:");
		int num = scanner.nextInt();

		for (int i = 0; i < num; i++) {
			int facultyNo = i + 1;
			Faculty faculty = new Faculty();

			System.out.println("--------- Faculty - " + facultyNo + "---------");
			int fId = faculty.getfId();
			int fID = fId + i;
			faculty.setfId(fID);
			System.out.println("Faculty ID : " + fID);

			scanner.nextLine();
			System.out.println("Enter Faculty Name:");
			faculty.setFac_name(scanner.nextLine());

			scanner.nextLine();
			System.out.println("Enter Faculty Address:");
			faculty.setAddress(scanner.nextLine());

//			System.out.println("Enter Contact Number : ");
			faculty.setContactNumber(Validator.contactNumber());

//			System.out.println("Enter Email Address : ");
			faculty.setEmail(Validator.email());

			System.out.println("Enter Joining Date (dd/mm/yyyy) : ");
			faculty.setJoining_date(scanner.next());

			System.out.println("Enter Salary : ");
			faculty.setSalary(scanner.nextDouble());

			System.out.println("Enter Experience :");
			faculty.setExperience(scanner.nextInt());

			System.out.println("Enter Course ID that you need to assign to the faculty :");
			int cid = scanner.nextInt();
			boolean present = true;

			for (Course c : course_Set) {
				if (c.getcId() == cid) {
					faculty.setCourse(c);
					present = true;
				}
			}
			faculty_Set.add(faculty);

			if (!present)
				System.out.println("Invalid Course ID.");

		}
		System.out.println("Faculty added successfully!");
	}

	@Override
	public void displayFacultyDetails() {
		for (Faculty f : faculty_Set) {
			System.out.println(f);
		}
	}

	@Override
	public void addCourse() {

		System.out.println("Enter How Many Courses You Want To Add:");
		int num = scanner.nextInt();

		for (int i = 0; i < num; i++) {
			int CourseNo = i + 1;
			Course course = new Course();

			System.out.println("--------- Course - " + CourseNo + "---------");
//			int cId = (int) (Math.random() * Math.pow(10, 3)); //can be duplicates

			int cId = course.getcId();
			int cID = cId + i;
			course.setcId(cID);
			System.out.println("Course ID : " + cID);

			scanner.nextLine();
			System.out.println("Enter Course Name:");
			course.setCourseName(scanner.nextLine());

			scanner.nextLine();
			System.out.println("Enter Technology : ");
			course.setTechnology(scanner.nextLine());

			System.out.println("Enter Course Type (online/offline) : ");
			course.setCourseType(scanner.next());

			scanner.nextLine();
			System.out.println("Enter Course Description : ");
			course.setDescription(scanner.nextLine());

			System.out.println("Enter Course Duration (in months): ");
			course.setDuration(scanner.nextInt());

			System.out.println("Enter Course Fees : ");
			course.setFees(scanner.nextDouble());

			System.out.println("Enter Course Status (Active/In-active) : ");
			course.setCourseStatus(scanner.next());

			course_Set.add(course);
			
			Connection connection = DB_Connection.getConnection();
			
			String sql = "INSERT INTO course values(?, ?, ?, ?, ?, ?, ?, ?)";
			
			try {
				PreparedStatement psmt = connection.prepareStatement(sql);
				psmt.setInt(1, cID);
				psmt.setString(2, course.getCourseName());
				psmt.setInt(3, course.getDuration());
				psmt.setDouble(4, course.getFees());
				psmt.setString(5, course.getCourseType());
				psmt.setString(6, course.getTechnology());
				psmt.setString(7, course.getDescription());
				psmt.setString(8, course.getCourseStatus());
				
				int count = psmt.executeUpdate();
				
				if(count > 0) {
					System.out.println("COURSE ADDED SUCCESSFULLY!");
				}
				
				psmt.close();
				connection.close();
				
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		}
		
	}
	

	@Override
	public void displayCourseDetails() {

		for (Course c : course_Set) {
			System.out.println(c);
		}

	}

	@Override
	public void updateDetails() {

		boolean flag = true;
		while (flag) {

			System.out.println("\nChoose What You Want To Update From Menue");
			System.out.println(" ============================ ");
			System.out.println("|*******     Menue     ******|");
			System.out.println(" ============================ ");
			System.out.println("|          1. Course         |");
			System.out.println("|----------------------------|");
			System.out.println("|          2. Faculty        |");
			System.out.println("|----------------------------|");
			System.out.println("|          3. Batch          |");
			System.out.println("|----------------------------|");
			System.out.println("|          4. Student        |");
			System.out.println("|----------------------------|");
			System.out.println("|           5. Exit          |");
			System.out.println(" ============================ ");
			System.out.println("Enter Choice : ");
			int choice = scanner.nextInt();

			switch (choice) {
			case 1:
				updateCourse();
				break;
			case 2:
				updateFaculty();
				break;
			case 3:
				updateBatch();
				break;
			case 4:
				updateStudent();
				break;
			case 5:
				System.out.println("All Details Successfully Updated!");
				flag = false;
				break;
			default:
				System.out.println("INVALID CHOICE. PLEASE ENTER PROPER CHOICE.");
				break;
			}
		}

	}

//---------------------------------------------------------------
	public void updateCourse() {

//		Course c = new Course();   //empty object

		boolean flag = true;
		while (flag) {
			System.out.println(" ================================ ");
			System.out.println("|*****   MENUE FOR COURSE   *****|");
			System.out.println(" ================================ ");
			System.out.println("|         1. Course Name         |");
			System.out.println("|--------------------------------|");
			System.out.println("|       2. Course Duration       |");
			System.out.println("|--------------------------------|");
			System.out.println("|         3. Course Fees         |");
			System.out.println("|--------------------------------|");
			System.out.println("| 4. Course Type(online/offline) |");
			System.out.println("|--------------------------------|");
			System.out.println("|          5. Technology         |");
			System.out.println("|--------------------------------|");
			System.out.println("|          6. Description        |");
			System.out.println("|--------------------------------|");
			System.out.println("|         7. Course Status       |");
			System.out.println("|--------------------------------|");
			System.out.println("|             8. Exit            |");
			System.out.println(" ================================ ");
			System.out.println("Enter Choice:");
			int choice = scanner.nextInt();

			switch (choice) {
			case 1:
				updateCourseName();
				break;
			case 2:
				updateCourseDuration();
				break;
			case 3:
				updateCourseFees();
				break;
			case 4:
				updateCourseType();
				break;
			case 5:
				updateTechnology();
				break;
			case 6:
				updateDescription();
				break;
			case 7:
				updateCourseStatus();
				break;
			case 8:
				System.out.println("COURSE UPDATED SUCCESSFULLY!");
				flag = false;
				break;
			default:
				System.out.println("INVALID CHOICE. PLEASE ENTER PROPER CHOICE.");
				break;
			}
		}

	}

	public void updateCourseName() {

		System.out.println("Enter Course Id : ");
		int cId = scanner.nextInt();

		for (Course c : course_Set) {

			if (c.getcId() == cId) {
				System.out.println("Enter Updated Course Name : ");
				c.setCourseName(scanner.next());
				System.out.println("Course Name Updated Successfully!");
				return;
			} else {
				System.out.println("COURSE ID NOT FOUND!");
				return;
			}
		}
	}

	public void updateCourseDuration() {

		System.out.println("Enter Course Id : ");
		int cId = scanner.nextInt();

		for (Course c : course_Set) {

			if (c.getcId() == cId) {
				System.out.println("Enter Updated Course Duration : ");
				c.setDuration(scanner.nextInt());
				System.out.println("Course Duration Updated Successfully!");
				return;
			} else {
				System.out.println("COURSE ID NOT FOUND!");
				return;
			}
		}
	}

	public void updateCourseFees() {

		System.out.println("Enter Course Id : ");
		int cId = scanner.nextInt();

		for (Course c : course_Set) {

			if (c.getcId() == cId) {
				System.out.println("Enter Updated Course Fees : ");
				c.setFees(scanner.nextDouble());
				System.out.println("Course Fees Updated Successfully!");
				return;
			} else {
				System.out.println("COURSE ID NOT FOUND!");
				return;
			}
		}
	}

	public void updateCourseType() {

		System.out.println("Enter Course Id : ");
		int cId = scanner.nextInt();

		for (Course c : course_Set) {

			if (c.getcId() == cId) {
				System.out.println("Enter Updated Course Type : ");
				c.setCourseType(scanner.next());
				System.out.println("Course Type Updated Successfully!");
				return;
			} else {
				System.out.println("COURSE ID NOT FOUND!");
				return;
			}
		}
	}

	public void updateTechnology() {

		System.out.println("Enter Course Id : ");
		int cId = scanner.nextInt();

		for (Course c : course_Set) {

			if (c.getcId() == cId) {
				System.out.println("Enter New Technology : ");
				c.setTechnology(scanner.next());
				System.out.println("Course Type Updated Successfully!");
				return;
			} else {
				System.out.println("COURSE ID NOT FOUND!");
				return;
			}
		}
	}

	public void updateDescription() {

		System.out.println("Enter Course Id : ");
		int cId = scanner.nextInt();

		for (Course c : course_Set) {

			if (c.getcId() == cId) {
				System.out.println("Enter New Technology Description : ");
				c.setTechnology(scanner.next());
				System.out.println("Description Updated Successfully!");
				return;
			} else {
				System.out.println("COURSE ID NOT FOUND!");
				return;
			}
		}
	}

	public void updateCourseStatus() {

		System.out.println("Enter Course Id : ");
		int cId = scanner.nextInt();

		for (Course c : course_Set) {

			if (c.getcId() == cId) {
				System.out.println("Enter Updated Course Status : ");
				c.setTechnology(scanner.next());
				System.out.println("Course Status Updated Successfully!");
				return;
			} else {
				System.out.println("COURSE ID NOT FOUND!");
				return;
			}
		}
	}

	// ----------------------------------------------------------------

	public void updateFaculty() {

		boolean flag = true;
		while (flag) {
			System.out.println("\n====== Menue For Faculty======");
			System.out.println("1. Faculty Name");
			System.out.println("2. Faculty Address");
			System.out.println("3. Exit");

			System.out.println("\nEnter Choice:");
			int choice = scanner.nextInt();

			switch (choice) {
			case 1:
				updateFacultyName();

				break;
			case 2:
				updateFacultyAddress();

				break;
			case 3:
				flag = false;
				break;
			default:
				System.out.println("INVALID CHOICE.");
				break;
			}

		}

	}

	public void updateFacultyName() {
		System.out.println("Enter faculty Id:");
		int fId = scanner.nextInt();

		for (Faculty f : faculty_Set) {

			if (f.getfId() == fId) {
				System.out.println("Enter New Faculty Name:");
				f.setFac_name(scanner.next());
				System.out.println("Faculty Name Updated Successfully!");
				return;
			} else {
				System.out.println("Faculty ID Not Matched!");
				return;
			}
		}
	}

	public void updateFacultyAddress() {

		System.out.println("Enter faculty Id:");
		int fId1 = scanner.nextInt();

		for (Faculty f : faculty_Set) {

			if (f.getfId() == fId1) {
				System.out.println("Enter New Faculty Address :");
				f.setAddress(scanner.next());
				System.out.println("Faculty Address Updated Successfully!");
				return;
			} else {
				System.out.println("Faculty ID Not Matched!");
				return;
			}
		}
	}

	public void updateBatch() {

		boolean flag = true;
		while (true) {

			System.out.println("\nMenue For Batch");
			System.out.println("1. Batch Name");
			System.out.println("2. Exit");

			System.out.println("Enter choice :");
			int choice = scanner.nextInt();
			switch (choice) {
			case 1:
				updateBatchName();
				break;
			case 2:
				flag = false;
				break;
			default:
				System.out.println("INVALID CHOICE.");
				break;
			}

		}
	}

	public void updateBatchName() {
		System.out.println("Enter Batch Id:");
		int bId = scanner.nextInt();

		for (Batch b : batch_Set) {

			if (b.getbId() == bId) {
				System.out.println("Enter New Batch Name :");
				b.setBatchName(scanner.next());

				System.out.println("Batch Name Updated Successfully!");
				return;
			} else {
				System.out.println("Batch ID Not Matched.");
				return;
			}
		}
	}

	public void updateStudent() {

		boolean flag = true;
		while (flag) {

			System.out.println("\nMenue For Student");
			System.out.println("1. Student Name");
			System.out.println("2. Student Address");
			System.out.println("3. Exit");

			System.out.println("Enter choice :");
			int choice = scanner.nextInt();
			switch (choice) {
			case 1:
				updateStudentName();

				break;
			case 2:
				updateStudentAddress();

				break;
			case 3:
				System.out.println("Updated Successfully!");
				flag = false;
				break;
			default:
				System.out.println("INVALID CHOICE.");
				break;
			}

		}
	}

	public void updateStudentName() {
		System.out.println("Enter Student Id:");
		int sId = scanner.nextInt();

		for (Student s : stud_Set) {

			if (s.getsId() == sId) {
				System.out.println("Enter New Student Name:");
				s.setName(scanner.next());
				System.out.println("Student Name Updated Successfully!");
				return;
			} else {
				System.out.println("Id not matched!");
				return;
			}

		}
	}

	public void updateStudentAddress() {

		System.out.println("Enter Student Id:");
		int sId1 = scanner.nextInt();

		for (Student s : stud_Set) {

			if (s.getsId() == sId1) {
				System.out.println("Enter New Student Address :");
				s.setAddress(scanner.next());
				System.out.println("Student Address Updated Successfully!");
				return;
			} else {
				System.out.println("ID NOT MATCHED!");
				return;
			}
		}
	}

	@Override
	public void deleteDetails() {

		boolean flag = true;
		while (flag) {

			System.out.println("\nChoose What You Want To Delete From Menue.");
			System.out.println("\n*******     Menue     *******");
			System.out.println("1. Course");
			System.out.println("2. Faculty");
			System.out.println("3. Batch");
			System.out.println("4. Student");
			System.out.println("5. Exit");

			System.out.println("Enter Choice : ");
			int choice = scanner.nextInt();

			switch (choice) {
			case 1:
				deleteCourse();
				break;
			case 2:
				deleteFaculty();
				break;
			case 3:
				deleteBatch();
				break;
			case 4:
				deleteStudent();
				break;
			case 5:
				System.out.println("All Details Successfully Updated!");
				flag = false;
				break;
			default:
				System.out.println("INVALID CHOICE. PLEASE ENTER PROPER CHOICE.");
				break;
			}
		}

	}

	public void deleteCourse() {

		System.out.println("Enter Course ID :");
		int cId = scanner.nextInt();

		boolean flag = true;

		while (flag) {

			for (Course c : course_Set) {

				if (c.getcId() == cId) {

					System.out.println(c);
					System.out.println("Still, do you want to delete course?" + "\n1. YES                     2. NO");
					System.out.println("Enter choice : ");
					int choice = scanner.nextInt();

					Iterator<Course> itr = course_Set.iterator();
					while (itr.hasNext()) {
						Course course = itr.next();
						if (course.getcId() == cId) {
							itr.remove();
							System.out.println("Course Removed Successfully!");
							return;
						}
					}
					if (choice == 2) {
						System.out.println("Course deletion Cancelled!");
						return;
					}
				} else
					System.out.println("INVALID CHOICE!");
				return;
			}
		}

	}

	public void deleteFaculty() {

		System.out.println("Enter Faculty ID :");
		int fId = scanner.nextInt();

		boolean flag = true;

		while (flag) {

			for (Faculty f : faculty_Set) {

				if (f.getfId() == fId) {

					System.out.println(f);
					System.out.println("You Have A Assignned Course");
					System.out.println("Still, do you want to delete Faculty?" + "\n1. YES                     2. NO");
					System.out.println("Enter choice : ");
					int choice = scanner.nextInt();

					if (choice == 1) {

						Iterator<Faculty> itr = faculty_Set.iterator();
						while (itr.hasNext()) {
							Faculty faculty = itr.next();
							if (faculty.getfId() == fId) {
								faculty.setCourse(null);
								itr.remove();
								System.out.println("Faculty Removed Successfully!");
								return;
							}
						}
					}
					if (choice == 2) {
						System.out.println("Faculty deletion Cancelled!");
						return;
					}
				} else
					System.out.println("INVALID CHOICE!");
				return;
			}
		}

	}

	public void deleteBatch() {

		System.out.println("Enter Batch ID :");
		int bId = scanner.nextInt();

		boolean flag = true;

		while (flag) {

			for (Batch b : batch_Set) {

				if (b.getbId() == bId) {

					System.out.println(b);
					System.out.println("You Have A Assignned Faculty.");
					System.out.println("Still, do you want to delete Batch?" + "\n1. YES                     2. NO");
					System.out.println("Enter choice : ");
					int choice = scanner.nextInt();

					if (choice == 1) {

						Iterator<Batch> itr = batch_Set.iterator();
						while (itr.hasNext()) {
							Batch batch = itr.next();
							if (batch.getbId() == bId) {
								batch.setFaculty(null);
								itr.remove();
								System.out.println("Batch Removed Successfully!");
								return;
							}
						}
					}
					if (choice == 2) {
						System.out.println("Batch Deletion Cancelled!");
						return;
					}
				} else {
					System.out.println("INVALID CHOICE!");
					return;
				}
			}
		}
	}

	public void deleteStudent() {

		System.out.println("Enter Student ID :");
		int sId = scanner.nextInt();

		boolean flag = true;

		while (flag) {

			for (Student s : stud_Set) {

				if (s.getsId() == sId) {

					System.out.println(s);
					System.out.println("You Have A Assignned Batch.");
					System.out.println("Still, do you want to delete Student?" + "\n1. YES                     2. NO");
					System.out.println("Enter choice : ");
					int choice = scanner.nextInt();

					if (choice == 1) {

						Iterator<Student> itr = stud_Set.iterator();
						while (itr.hasNext()) {
							Student student = itr.next();
							if (student.getsId() == sId) {
								student.setBatch(null);
								itr.remove();
								System.out.println("Student Removed Successfully!");
								return;
							}
						}
					}
					if (choice == 2) {
						System.out.println("Student Deletion Cancelled!");
						return;
					}
				} else {
					System.out.println("INVALID CHOICE!");
					return;
				}
			}
		}
	}

	@Override
	public int compareTo(Administration o) {
		// TODO Auto-generated method stub
		return 0;
	}

}
