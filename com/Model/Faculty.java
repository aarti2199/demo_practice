package com.Model;

public class Faculty {

	private Course course;

	private int fId = 100;
	private String fac_name;
	private long contactNumber;
	private String Email;
	private String address;
	private double salary;
	private String joining_date;
	private int experience;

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

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getJoining_date() {
		return joining_date;
	}

	public void setJoining_date(String joining_date) {
		this.joining_date = joining_date;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	public int getfId() {
		return fId;
	}

	public void setfId(int fId) {
		this.fId = fId;
	}

	public String getFac_name() {
		return fac_name;
	}

	public void setFac_name(String fac_name) {
		this.fac_name = fac_name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	@Override
	public String toString() {
		return "Faculty [course=" + course + ", fId=" + fId + ", fac_name=" + fac_name + ", contactNumber="
				+ contactNumber + ", Email=" + Email + ", address=" + address + ", salary=" + salary + ", joining_date="
				+ joining_date + ", experience=" + experience + "]";
	}

}
