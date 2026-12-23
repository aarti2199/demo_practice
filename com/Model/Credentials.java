package com.Model;

public class Credentials {

	private String user_Id;
	private String password;
	
	public String getUser_Id() {
		return user_Id;
	}
	public void setUser_Id(String user_Id) {
		this.user_Id = user_Id;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	@Override
	public String toString() {
		return "Credentials [user_Id=" + user_Id + ", password=" + password + "]";
	}

}
