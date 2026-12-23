package com.Validations;

import java.util.Scanner;
import java.util.regex.Pattern;
import com.CustomExceptions.IncorrectContactNumberFormatException;
import com.CustomExceptions.IncorrectEmailFormatException;
import com.CustomExceptions.IncorrectSignWithDateFormatException;
import com.CustomExceptions.InvalidAmountException;
import com.CustomExceptions.InvalidNameException;

public class Validator {

	static Scanner sc = new Scanner(System.in);

	public static String validName() {

		while (true) {
			try {
				sc.nextLine();
//				System.out.println("Enter Name : ");
				String name = sc.nextLine();
				if (Pattern.matches("[A-Za-z ]+", name)) {
					return name;
				} else {
					throw new InvalidNameException(
							"INVALID NAME. PLEASE ENTER PROPER NAME (ALPHABETS ONLY).");
					
				}
			} catch (InvalidNameException iname) {
				System.out.println(iname);
			}
		}

	}

	public static String address() {

//		System.out.println("Enter Address:");

		String address = sc.nextLine();

		if (Pattern.matches("^[A-Za-z0-9\\s,./-]+$", address)) {
			return address;
		} else {
			System.out.println("INVALID ADDRESS. PLEASE ENTER PROPER ADDRESS.");
			return address();
		}

	}

	public static long contactNumber() {

		while (true) {
			try {

				System.out.println("Enter Contact Number in 6-9 series of 10 digit :");
				String contactNo = sc.next();

				if (Pattern.matches("^(?:\\+91[\\s-]?)?[6-9][0-9]{9}$", contactNo)) {
					return Long.parseLong(contactNo);
				} else {
					throw new IncorrectContactNumberFormatException(
							"INVALID CONTACT NUMBER. PLEASE ENTER 10 DIGIT-NUMBER ONLY STARTING SERIES IN BETWEEN (6-9).");
				}
			} catch (IncorrectContactNumberFormatException iContNum) {
				System.out.println(iContNum);
			}
		}

	}

	public static String email() {

		while (true) {
			try {
				System.out.println("Enter Email Address :");
				String email = sc.next();

				if (Pattern.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", email)) {
					return email;
				} else {
					throw new IncorrectEmailFormatException("INVALID EMAIL. PLEASE ENTER IN VALID FORMAT.");

				}
			} catch (IncorrectEmailFormatException iEmail) {
				System.out.println(iEmail);
			}
		}
	}

	public static double validSalary() {
		boolean flag = true;
//		System.out.println("Enter Salary : ");
		String salary = sc.next();

		while (true) {
			try {
				if (Pattern.matches("[1-9]{1}[0-9]+", salary)) {
					if (Double.parseDouble(salary) >= 0) {
						return Double.parseDouble(salary);
					}
				} else {
					throw new InvalidAmountException("INVALID AMOUNT. BALANCE CANNOT BE NEGATIVE OR ZERO.");
				}
			} catch (InvalidAmountException iBalance) {
				System.out.println(iBalance);
				return validSalary();
			}
		}

	}

	public static String signWithDate() {

		sc.nextLine();
		while (true) {
			try {
				System.out.println("Enter sign with date :");

				String signWithDate = sc.nextLine();

				if (Pattern.matches("^[A-Za-z ]+ - \\d{2}/\\d{2}/\\d{4}$", signWithDate)) {
					return signWithDate;
				} else {
					throw new IncorrectSignWithDateFormatException(
							"INVALID SIGN WITH DATE. ENTER IN PROPER FORMAT (SIGN - DATE).");

				}
			} catch (IncorrectSignWithDateFormatException iSignDate) {
				System.out.println(iSignDate);
			}
		}

	}
}
