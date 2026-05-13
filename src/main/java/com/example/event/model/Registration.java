package com.example.event.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Registration {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String studentName;
	private String eventName;
	private String date;
	private String time;
	public int getId() { return id; }
	public void setId(int id) { this.id = id; }
	public String getStudentName() { return studentName; }
	public void setStudentName(String studentName) { this.studentName = studentName; }
	public String getEventName() { return eventName; }
	public void setEventName(String eventName) { this.eventName = eventName; }
	public String getDate() { return date; }
	public void setDate(String date) { this.date = date; }
	public String getTime() { return time; }
	public void setTime(String time) { this.time = time; }
	private String email;
	public String getEmail() {
	    return email;
	}

	public void setEmail(String email) {
	    this.email = email;
	}

}
