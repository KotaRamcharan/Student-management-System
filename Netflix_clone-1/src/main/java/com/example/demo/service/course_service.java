package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.models.course;

public interface course_service {
	public String addcourse(course c);

	// multiple data insertions
	public String addcourses(List<course> courses);

	// deleting
	public String deletebyid(Integer id);

	public String deletebycoursecode(String coursecode);

	public String deletebycoursename(String coursename);

	// fetching
	public Optional<course> coursedatabyid(Integer id);

	public course coursedatabycoursecode(String coursecode);

	public course coursedatabycoursename(String coursename);

	public List<course> coursedatabydepartment(String department);

	public List<course> getallcourses();

	// updating the data

}
