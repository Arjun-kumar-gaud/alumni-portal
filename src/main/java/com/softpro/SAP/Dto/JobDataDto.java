package com.softpro.SAP.Dto;

import org.springframework.web.multipart.MultipartFile;

import jakarta.persistence.Column;

public class JobDataDto {
	
    private long id;
	

	private String title;
	
	
	private String companyname;
	
	
	private String location;
	
	
	private String applylink;
	
	
	private String companyemail;
	
	
	private String posteddate;
	
	private String lastdate;
	private String description;
	private String status;
	
	private MultipartFile jobbanner;
	
	
	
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
	public MultipartFile getJobbanner() {
		return jobbanner;
	}
	public void setJobbanner(MultipartFile jobbanner) {
		this.jobbanner = jobbanner;
	}
	
	

}
