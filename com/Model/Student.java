package com.Model;

public class Student {

	private Batch batch;

	private int sId = 1;
	private long enrollment_number;
	private String name;
	private String address;
	private long contactNumber;
	private String Email;
	private String full_joining_date;
	private String passing_year;
	private String fees_paid_status;

	public int getsId() {
		return sId;
	}

	public long getEnrollment_number() {
		return enrollment_number;
	}

	public void setEnrollment_number(long enrollment_number) {
		this.enrollment_number = enrollment_number;
	}

	public long getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(long contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getFull_joining_date() {
		return full_joining_date;
	}

	public void setFull_joining_date(String full_joining_date) {
		this.full_joining_date = full_joining_date;
	}

	public String getPassing_year() {
		return passing_year;
	}

	public void setPassing_year(String passing_year) {
		this.passing_year = passing_year;
	}

	public String getFees_paid_status() {
		return fees_paid_status;
	}

	public void setFees_paid_status(String fees_paid_status) {
		this.fees_paid_status = fees_paid_status;
	}

	public void setsId(int sId) {
		this.sId = sId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Batch getBatch() {
		return batch;
	}

	public void setBatch(Batch batch) {
		this.batch = batch;
	}

	@Override
	public String toString() {
		return "Student [batch=" + batch + ", sId=" + sId + ", enrollment_number=" + enrollment_number + ", name="
				+ name + ", address=" + address + ", contactNumber=" + contactNumber + ", Email=" + Email
				+ ", full_joining_date=" + full_joining_date + ", passing_year=" + passing_year + ", fees_paid_status="
				+ fees_paid_status + "]";
	}

}
