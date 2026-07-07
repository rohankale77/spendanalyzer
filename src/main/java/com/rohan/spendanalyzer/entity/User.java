package com.rohan.spendanalyzer.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name="users")
public class User {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
	 private long Id;
     
     @Column(nullable=false,length=100)
	 private String name;
	 
     @Column(nullable=false,unique=true,length=150)
	 private String email;
     
     @Column(nullable=false)
	 private String password;
     
     public long getId() {
		return Id;
	}

	public void setId(long id) {
		Id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	@Enumerated(EnumType.STRING)
     @Column(nullable=false)
     private Role role = Role.USER;
     
     @Column(name="created_At")
     private LocalDateTime createdAt=LocalDateTime.now();
     
     public enum Role{
    	 USER,ADMIN
     }
}
