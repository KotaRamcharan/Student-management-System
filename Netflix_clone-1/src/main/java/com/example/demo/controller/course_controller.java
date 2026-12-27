package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.course;
import com.example.demo.service.course_service;

@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class course_controller {
	final course_service service;

	course_controller(course_service service) {
		this.service = service;
	}

	@PostMapping("/course")
	public String addcourse(@RequestBody course c) {
		return service.addcourse(c);
	}
	//multiple data insertions
	@PostMapping("/courses")
	public String addcourses(@RequestBody List<course> courses) {
		return service.addcourses(courses);
	}
	//deleting
	@DeleteMapping("/deletecourse/{id}")
	public String deletebyid(@PathVariable Integer id) {
		return service.deletebyid(id);
	}
	@DeleteMapping("/deletecoursecode/{coursecode}")
	public String deletebycoursecode(@PathVariable String coursecode) {
		return service.deletebycoursecode(coursecode);
	}
	@DeleteMapping("/deletecoursename/{coursename}")
	public String deletebycoursename(@PathVariable String coursename) {
		return service.deletebycoursename(coursename);
	}
	//fetching
	@GetMapping("/courseid/{id}")
	public Optional<course> coursedatabyid(@PathVariable Integer id) {
		return service.coursedatabyid(id);
	}
	@GetMapping("/coursecode/{coursecode}")
	public course coursedatabycoursecode(@PathVariable String coursecode) {
		return service.coursedatabycoursecode(coursecode);
	}
	@GetMapping("/coursename/{coursename}")
	public course coursedatabycoursename(@PathVariable String coursename) {
		return service.coursedatabycoursename(coursename);
	}
	@GetMapping("/coursedepartment/{department}")
	public List<course> coursedatabydepartment(@PathVariable String department) {
		return service.coursedatabydepartment(department);
	}
	@GetMapping("/coursesdata")
	public List<course> getallcourses() {
		return service.getallcourses();
	}
}
