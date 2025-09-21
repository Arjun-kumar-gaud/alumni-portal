package com.softpro.SAP.Model;

import org.springframework.context.annotation.Fallback;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "Alumnidb", uniqueConstraints = @UniqueConstraint(columnNames = {"userid","certificateno"}))
public class Alumnies {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	private long id;
	@Column(length = 100, nullable = false, unique = true)
	private String userid;
	@Column(length = 35)
	private String password;
	private String name;
	private String gender;
	private String dob;
	private String contactno;
	private String email;
	@Column(length = 500)
	private String address;
	// Acedemic details
	@Column(length = 500)
	private String collegename;
	private String course;
	private String branch;
	private String year;
	
  // softpro details
	private String batchyear;
	private String technology;
	@Column(length = 100, nullable = false, unique = true)
	private String certificateno;
	private String certificategrade;
	private String trainingtype;
	@Column(length = 1000)
	private String profilefic;
	
	@Column(length = 20, nullable = false)
	private String status;
	private String regdate;
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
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
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCollegename() {
		return collegename;
	}
	public void setCollegename(String collegename) {
		this.collegename = collegename;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getBatchyear() {
		return batchyear;
	}
	public void setBatchyear(String batchyear) {
		this.batchyear = batchyear;
	}
	public String getTechnology() {
		return technology;
	}
	public void setTechnology(String technology) {
		this.technology = technology;
	}
	public String getCertificateno() {
		return certificateno;
	}
	public void setCertificateno(String certificateno) {
		this.certificateno = certificateno;
	}
	public String getCertificategrade() {
		return certificategrade;
	}
	public void setCertificategrade(String certificategrade) {
		this.certificategrade = certificategrade;
	}
	public String getTrainingtype() {
		return trainingtype;
	}
	public void setTrainingtype(String trainingtype) {
		this.trainingtype = trainingtype;
	}
	public String getProfilefic() {
		return profilefic;
	}
	public void setProfilefic(String profilefic) {
		this.profilefic = profilefic;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getRegdate() {
		return regdate;
	}
	public void setRegdate(String regdate) {
		this.regdate = regdate;
	}
	
	
}









