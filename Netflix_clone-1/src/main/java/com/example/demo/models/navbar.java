package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;

@Entity
public class navbar {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Size(min = 3, max = 255)
	private String src;
	@Size(min = 3, max = 75)
	private String alt;
	@Size(min = 2, max = 100)
	private String home;
	@Size(min = 2, max = 100)
	private String aboutus;
	@Size(min = 2, max = 100)
	private String courses;
	@Size(min = 2, max = 100)
	private String department;
	@Size(min = 2, max = 100)
	private String button;

	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getSrc() {
		return src;
	}
	public void setSrc(String src) {
		this.src = src;
	}
	public String getAlt() {
		return alt;
	}
	public void setAlt(String alt) {
		this.alt = alt;
	}
	public String getHome() {
		return home;
	}
	public void setHome(String home) {
		this.home = home;
	}
	public String getAboutus() {
		return aboutus;
	}
	public void setAboutus(String aboutus) {
		this.aboutus = aboutus;
	}
	public String getCourses() {
		return courses;
	}
	public void setCourses(String courses) {
		this.courses = courses;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getButton() {
		return button;
	}
	public void setButton(String button) {
		this.button = button;
	}

	public navbar(Integer id, @Size(min = 3, max = 255) String src, @Size(min = 3, max = 75) String alt,
			@Size(min = 2, max = 100) String home, @Size(min = 2, max = 100) String aboutus,
			@Size(min = 2, max = 100) String courses, @Size(min = 2, max = 100) String department,
			@Size(min = 2, max = 100) String button) {
		super();
		this.id = id;
		this.src = src;
		this.alt = alt;
		this.home = home;
		this.aboutus = aboutus;
		this.courses = courses;
		this.department = department;
		this.button = button;
	}
	public navbar() {
		super();
	}

}
