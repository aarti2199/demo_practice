package com.Model;

public class Batch {

	private Faculty faculty;
	
	private int bId = 50;
	private String batchName;
	private String batch_start_date;
	private String batch_end_date;
	private String batch_timing;
	private String batch_location;
	
	public String getBatch_start_date() {
		return batch_start_date;
	}
	public void setBatch_start_date(String batch_start_date) {
		this.batch_start_date = batch_start_date;
	}
	public String getBatch_end_date() {
		return batch_end_date;
	}
	public void setBatch_end_date(String batch_end_date) {
		this.batch_end_date = batch_end_date;
	}
	public String getBatch_timing() {
		return batch_timing;
	}
	public void setBatch_timing(String batch_timing) {
		this.batch_timing = batch_timing;
	}
	public String getBatch_location() {
		return batch_location;
	}
	public void setBatch_location(String batch_location) {
		this.batch_location = batch_location;
	}
	public int getbId() {
		return bId;
	}
	public void setbId(int bId) {
		this.bId = bId;
	}
	public String getBatchName() {
		return batchName;
	}
	public void setBatchName(String batchName) {
		this.batchName = batchName;
	}
	public Faculty getFaculty() {
		return faculty;
	}
	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}
	
	@Override
	public String toString() {
		return "Batch [faculty=" + faculty + ", bId=" + bId + ", batchName=" + batchName + ", batch_start_date="
				+ batch_start_date + ", batch_end_date=" + batch_end_date + ", batch_timing=" + batch_timing
				+ ", batch_location=" + batch_location + "]";
	}
	
}
