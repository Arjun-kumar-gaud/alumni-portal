package com.softpro.SAP.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "eventtb")
public class EventManage {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
   private long id;
   @Column(length = 50)
   private String eventname;
   @Column(length = 1000)
   private String eventdescription;
   private String eventtype;
   private String eventhost;
   private String location;
   @Column(length = 1000)
   private String eventbanner;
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
public String getEventbanner() {
	return eventbanner;
}
public void setEventbanner(String eventbanner) {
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
