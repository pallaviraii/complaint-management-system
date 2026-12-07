package com.project1.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Complaint {
	
		@Id
		@GeneratedValue(strategy =GenerationType.IDENTITY)
		private Integer id;
		private String email;
		private String name;
		private String subject;
		private String status;
		
		public Complaint(Integer id, String email, String name, String subject, String status) {
			super();
			this.id = id;
			this.email = email;
			this.name = name;
			this.subject = subject;
			this.status = status;
		}
		public Integer getId() {
			return id;
		}
		public Complaint() {
			super();
			// TODO Auto-generated constructor stub
		}
		public void setId(Integer id) {
			this.id = id;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getSubject() {
			return subject;
		}
		public void setSubject(String subject) {
			this.subject = subject;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
	}
