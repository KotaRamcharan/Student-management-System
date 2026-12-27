package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

@Entity
public class course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String coursecode;
	@Size(min=3, max=100)
	private String coursename;
	@Size(min = 3,max = 100)
	private String department;
	@Min(1)
	@Max(10)
	private Integer credits;
	@Min(1)
	@Max(8)
	private Integer semester;
	@Size(max = 200)
	private String description;

	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getCoursecode() {
		return coursecode;
	}
	public void setCoursecode(String coursecode) {
		this.coursecode = coursecode;
	}
	public String getCoursename() {
		return coursename;
	}
	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public Integer getCredits() {
		return credits;
	}
	public void setCredits(Integer credits) {
		this.credits = credits;
	}
	public Integer getSemester() {
		return semester;
	}
	public void setSemester(Integer semester) {
		this.semester = semester;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}

	


	public course(Integer id, String coursecode, @Size(min = 3, max = 100) String coursename,
			@Size(min = 3, max = 100) String department, @Min(1) @Max(10) Integer credits,
			@Min(1) @Max(8) Integer semester, @Size(max = 200) String description) {
		super();
		this.id = id;
		this.coursecode = coursecode;
		this.coursename = coursename;
		this.department = department;
		this.credits = credits;
		this.semester = semester;
		this.description = description;
	}
	public course() {
		super();
	}

}
