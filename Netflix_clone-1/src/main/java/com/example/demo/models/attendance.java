package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;

@Entity
public class attendance {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Size(min=3, max=20)
	private String rollnumber;
	@Size(min=3, max=20)
	private String coursecode;
	private Boolean present;
	@Size(max=255)
	private String remarks;

	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getRollnumber() {
		return rollnumber;
	}
	public void setRollnumber(String rollnumber) {
		this.rollnumber = rollnumber;
	}
	public String getCoursecode() {
		return coursecode;
	}
	public void setCoursecode(String coursecode) {
		this.coursecode = coursecode;
	}
	public Boolean getPresent() {
		return present;
	}
	public void setPresent(Boolean present) {
		this.present = present;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public attendance(Integer id, @Size(min = 3, max = 20) String rollnumber,
			@Size(min = 3, max = 20) String coursecode, Boolean present,
			@Size(max = 255) String remarks) {
		super();
		this.id = id;
		this.rollnumber = rollnumber;
		this.coursecode = coursecode;
		this.present = present;
		this.remarks = remarks;
	}

	public attendance() {
		super();
	}

}
