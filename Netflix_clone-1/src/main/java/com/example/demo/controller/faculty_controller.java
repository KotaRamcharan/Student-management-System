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

import com.example.demo.models.faculty;
import com.example.demo.service.faculty_service;

@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class faculty_controller {
	final faculty_service service;

	faculty_controller(faculty_service service) {
		this.service = service;
	}

	@PostMapping("/faculty")
	public String addfaculty(@RequestBody faculty f) {
		return service.addfaculty(f);
	}
	//multiple data insertions
	@PostMapping("/faculties")
	public String addfaculties(@RequestBody List<faculty> faculties) {
		return service.addfaculties(faculties);
	}
	//deleting
	@DeleteMapping("/deletefaculty/{id}")
	public String deletebyid(@PathVariable Integer id) {
		return service.deletebyid(id);
	}
	@DeleteMapping("/deletefacultyemail/{email}")
	public String deletebyemail(@PathVariable String email) {
		return service.deletebyemail(email);
	}
	@DeleteMapping("/deletefacultymobilenumber/{mobilenumber}")
	public String deletebymobilenumber(@PathVariable Long mobilenumber) {
		return service.deletebymobilenumber(mobilenumber);
	}
	@DeleteMapping("/deletefacultyusername/{username}")
	public String deletebyusername(@PathVariable String username) {
		return service.deletebyusername(username);
	}
	@DeleteMapping("/deletefacultycode/{facultycode}")
	public String deletebyfacultycode(@PathVariable String facultycode) {
		return service.deletebyfacultycode(facultycode);
	}
	//fetching
	@GetMapping("/facultyid/{id}")
	public Optional<faculty> facultydatabyid(@PathVariable Integer id) {
		return service.facultydatabyid(id);
	}
	@GetMapping("/facultyusername/{username}")
	public faculty facultydatabyusername(@PathVariable String username) {
		return service.facultydatabyusername(username);
	}
	@GetMapping("/facultyemail/{email}")
	public faculty facultydatabyemail(@PathVariable String email) {
		return service.facultydatabyemail(email);
	}
	@GetMapping("/facultymobilenumber/{mobilenumber}")
	public faculty facultydatabymobilenumber(@PathVariable Long mobilenumber) {
		return service.facultydatabymobilenumber(mobilenumber);
	}
	@GetMapping("/facultycode/{facultycode}")
	public faculty facultydatabyfacultycode(@PathVariable String facultycode) {
		return service.facultydatabyfacultycode(facultycode);
	}
	@GetMapping("/facultiesdata")
	public List<faculty> getallfaculties() {
		return service.getallfaculties();
	}
}
