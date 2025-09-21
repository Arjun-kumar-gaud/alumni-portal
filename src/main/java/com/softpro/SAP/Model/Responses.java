package com.softpro.SAP.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "responsestb")
public class Responses {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(nullable = false, length = 100)
	private String name;
	
	@Column(length = 50, nullable = false)
	private String userid;
	
	@Column(length = 15)
	private String gender;
	
	@Column(length = 15)
	private String contactno;
	
	@Column(nullable = false, length = 30)
	private String batchyear;
	
	@Column(nullable = false, length = 300)
	private String collegename;
	
	@Column(nullable = false, length = 200)
	private String technology;
	
	@Column(nullable = false, length = 30)
	private String responsetype;
	
	@Column(nullable = false, length = 1000)
	private String message;
	
	@Column(nullable = false, length = 30)
	private String resdate;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUserid() {
		return userid;
	}

	public void setUserid(String userid) {
		this.userid = userid;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getContactno() {
		return contactno;
	}

	public void setContactno(String contactno) {
		this.contactno = contactno;
	}

	public String getBatchyear() {
		return batchyear;
	}

	public void setBatchyear(String batchyear) {
		this.batchyear = batchyear;
	}

	public String getCollegename() {
		return collegename;
	}

	public void setCollegename(String collegename) {
		this.collegename = collegename;
	}

	public String getTechnology() {
		return technology;
	}

	public void setTechnology(String technology) {
		this.technology = technology;
	}

	public String getResponsetype() {
		return responsetype;
	}

	public void setResponsetype(String responsetype) {
		this.responsetype = responsetype;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getResdate() {
		return resdate;
	}

	public void setResdate(String resdate) {
		this.resdate = resdate;
	}
	
	
	
	

}
