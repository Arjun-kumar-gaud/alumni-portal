package com.softpro.SAP.Dto;

public class enquireDto {

	
	
	private long id;
	private String firstname;
	private String lastname;
	private String userid;
	private String contactno;
	private String  email;
	private String enquiredate;

	private String enqmessage;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
	}
	public String getContactno() {
		return contactno;
	}
	public void setContactno(String contactno) {
		this.contactno = contactno;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getEnquiredate() {
		return enquiredate;
	}
	public void setEnquiredate(String enquiredate) {
		this.enquiredate = enquiredate;
	}
	
	public String getEnqmessage() {
		return enqmessage;
	}
	public void setEnqmessage(String enqmessage) {
		this.enqmessage = enqmessage;
	}
	
	
}
