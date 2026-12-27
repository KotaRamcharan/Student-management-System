package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

@Entity
public class faculty {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String facultycode;
	@Size(min = 4, max = 35)
	private String firstname;
	@Size(min = 4, max = 35)
	private String lastname;
	@Size(min = 8, max = 35)
	private String username;
	@Size(min = 6, max = 15)
	private String password;
	private Boolean gender;
	@Min(10)
	@Max(12)
	private Long mobilenumber;
	@Email
	private String email;
	@Size(min = 2, max = 50)
	private String department;
	@Size(min = 2, max = 50)
	private String designation;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getFacultycode() {
		return facultycode;
	}

	public void setFacultycode(String facultycode) {
		this.facultycode = facultycode;
	}

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Boolean getGender() {
		return gender;
	}

	public void setGender(Boolean gender) {
		this.gender = gender;
	}

	public Long getMobilenumber() {
		return mobilenumber;
	}

	public void setMobilenumber(Long mobilenumber) {
		this.mobilenumber = mobilenumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}




	public faculty(Integer id, String facultycode, @Size(min = 4, max = 35) String firstname,
			@Size(min = 4, max = 35) String lastname, @Size(min = 8, max = 35) String username,
			@Size(min = 6, max = 15) String password, Boolean gender, @Min(10) @Max(12) Long mobilenumber,
			@Email String email, @Size(min = 2, max = 50) String department,
			@Size(min = 2, max = 50) String designation) {
		super();
		this.id = id;
		this.facultycode = facultycode;
		this.firstname = firstname;
		this.lastname = lastname;
		this.username = username;
		this.password = password;
		this.gender = gender;
		this.mobilenumber = mobilenumber;
		this.email = email;
		this.department = department;
		this.designation = designation;
	}

	public faculty() {
		super();
	}

}
