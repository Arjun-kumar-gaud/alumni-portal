package com.softpro.SAP.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "notifiinfo")
public class notification {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private int id;
	private String notificationmsg;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNotificationmsg() {
		return notificationmsg;
	}
	public void setNotificationmsg(String notificationmsg) {
		this.notificationmsg = notificationmsg;
	}
	
	
}
