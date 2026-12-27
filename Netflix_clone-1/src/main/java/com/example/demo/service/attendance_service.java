package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.models.attendance;

public interface attendance_service {
	public String addattendance(attendance a);
	//multiple data insertions
	public String addattendances(List<attendance> attendances);
	//deleting
	public String deletebyid(Integer id);
	public String deletebyrollnumber(String rollnumber);
	public String deletebycoursecode(String coursecode);
	//fetching
	public Optional<attendance> attendancedatabyid(Integer id);
	public List<attendance> attendancedatabyrollnumber(String rollnumber);
	public List<attendance> attendancedatabycoursecode(String coursecode);
	public List<attendance> getallattendances();

//updating the data

}
