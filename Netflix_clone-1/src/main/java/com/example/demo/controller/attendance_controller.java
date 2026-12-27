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

import com.example.demo.models.attendance;
import com.example.demo.service.attendance_service;

@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class attendance_controller {
	final attendance_service service;

	attendance_controller(attendance_service service) {
		this.service = service;
	}

	@PostMapping("/attendance")
	public String addattendance(@RequestBody attendance a) {
		return service.addattendance(a);
	}
	//multiple data insertions
	@PostMapping("/attendances")
	public String addattendances(@RequestBody List<attendance> attendances) {
		return service.addattendances(attendances);
	}
	//deleting
	@DeleteMapping("/deleteattendance/{id}")
	public String deletebyid(@PathVariable Integer id) {
		return service.deletebyid(id);
	}
	@DeleteMapping("/deleteattendancerollnumber/{rollnumber}")
	public String deletebyrollnumber(@PathVariable String rollnumber) {
		return service.deletebyrollnumber(rollnumber);
	}
	@DeleteMapping("/deleteattendancecoursecode/{coursecode}")
	public String deletebycoursecode(@PathVariable String coursecode) {
		return service.deletebycoursecode(coursecode);
	}
	//fetching
	@GetMapping("/attendanceid/{id}")
	public Optional<attendance> attendancedatabyid(@PathVariable Integer id) {
		return service.attendancedatabyid(id);
	}
	@GetMapping("/attendancerollnumber/{rollnumber}")
	public List<attendance> attendancedatabyrollnumber(@PathVariable String rollnumber) {
		return service.attendancedatabyrollnumber(rollnumber);
	}
	@GetMapping("/attendancecoursecode/{coursecode}")
	public List<attendance> attendancedatabycoursecode(@PathVariable String coursecode) {
		return service.attendancedatabycoursecode(coursecode);
	}
	@GetMapping("/attendancesdata")
	public List<attendance> getallattendances() {
		return service.getallattendances();
	}
}
