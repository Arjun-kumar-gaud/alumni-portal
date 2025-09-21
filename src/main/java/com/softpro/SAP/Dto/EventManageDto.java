package com.softpro.SAP.Dto;

import org.springframework.web.multipart.MultipartFile;

import jakarta.persistence.Column;

public class EventManageDto {
	
	   private long id;
	   private String eventname;
	   private String eventdescription;
	   private String eventtype;
	   private String eventhost;
	   private String location;
	   private MultipartFile eventbanner;
	   private String datetime;
	   private String eventstatus;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getEventname() {
		return eventname;
	}
	public void setEventname(String eventname) {
		this.eventname = eventname;
	}
	public String getEventdescription() {
		return eventdescription;
	}
	public void setEventdescription(String eventdescription) {
		this.eventdescription = eventdescription;
	}
	public String getEventtype() {
		return eventtype;
	}
	public void setEventtype(String eventtype) {
		this.eventtype = eventtype;
	}
	public String getEventhost() {
		return eventhost;
	}
	public void setEventhost(String eventhost) {
		this.eventhost = eventhost;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public MultipartFile getEventbanner() {
		return eventbanner;
	}
	public void setEventbanner(MultipartFile eventbanner) {
		this.eventbanner = eventbanner;
	}
	public String getDatetime() {
		return datetime;
	}
	public void setDatetime(String datetime) {
		this.datetime = datetime;
	}
	public String getEventstatus() {
		return eventstatus;
	}
	public void setEventstatus(String eventstatus) {
		this.eventstatus = eventstatus;
	}
	   
	   

}
