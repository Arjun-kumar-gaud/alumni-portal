package com.softpro.SAP.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name ="jobdata")
public class JobData {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(length = 200, nullable = false)
	private String title;
	
	@Column(length = 500)
	private String companyname;
	
	@Column(length = 200, nullable = false)
	private String location;
	
	@Column(length = 1000)
	private String applylink;
	
	@Column(length = 150)
	private String companyemail;
	
	@Column(length = 30)
	private String posteddate;
	
	@Column(length = 30)
	private String lastdate;
	
	@Column(length = 2000)
	private String description;
	@Column(length = 30, nullable = false)
	private String status;
	
	@Column(length = 1000)
	private String Jobbanner;
	
	
	
	public String getJobbanner() {
		return Jobbanner;
	}
	public void setJobbanner(String jobbanner) {
		Jobbanner = jobbanner;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getCompanyname() {
		return companyname;
	}
	public void setCompanyname(String companyname) {
		this.companyname = companyname;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getApplylink() {
		return applylink;
	}
	public void setApplylink(String applylink) {
		this.applylink = applylink;
	}
	public String getCompanyemail() {
		return companyemail;
	}
	public void setCompanyemail(String companyemail) {
		this.companyemail = companyemail;
	}
	public String getPosteddate() {
		return posteddate;
	}
	public void setPosteddate(String posteddate) {
		this.posteddate = posteddate;
	}
	public String getLastdate() {
		return lastdate;
	}
	public void setLastdate(String lastdate) {
		this.lastdate = lastdate;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
	
}
