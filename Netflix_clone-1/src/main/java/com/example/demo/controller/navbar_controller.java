package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.navbar;
import com.example.demo.service.navbar_service;

@RestController
@CrossOrigin("http://localhost:4200")
@RequestMapping("/api/v1")
public class navbar_controller {
	final navbar_service service;

	navbar_controller(navbar_service service) {
		this.service = service;
	}

	@PostMapping("/navbar")
	public String addnavbar(@RequestBody navbar nav) {
		return service.addnavbar(nav);
	}
	//multiple data insertions
	@PostMapping("/navbars")
	public String addnavbars(@RequestBody List<navbar> navs) {
		return service.addnavbars(navs);
	}
	//deleting
	@DeleteMapping("/deletenavbar/{id}")
	public String deletebyid(@PathVariable Integer id) {
		return service.deletebyid(id);
	}
	@DeleteMapping("/deletenavbaralt/{alt}")
	public String deletebyalt(@PathVariable String alt) {
		return service.deletebyalt(alt);
	}
	@DeleteMapping("/deletenavbardepartment/{department}")
	public String deletebydepartment(@PathVariable String department) {
		return service.deletebydepartment(department);
	}
	//fetching
	@GetMapping("/navbarid/{id}")
	public Optional<navbar> navbardatabyid(@PathVariable Integer id) {
		return service.navbardatabyid(id);
	}
	@GetMapping("/navbaralt/{alt}")
	public navbar navbardatabyalt(@PathVariable String alt) {
		return service.navbardatabyalt(alt);
	}
	@GetMapping("/navbardepartment/{department}")
	public List<navbar> navbardatabydepartment(@PathVariable String department) {
		return service.navbardatabydepartment(department);
	}
	@GetMapping("/navbarcourses/{courses}")
	public List<navbar> navbardatabycourses(@PathVariable String courses) {
		return service.navbardatabycourses(courses);
	}
	@GetMapping("/navbarbutton/{button}")
	public List<navbar> navbardatabybutton(@PathVariable String button) {
		return service.navbardatabybutton(button);
	}
	@GetMapping("/navbardata")
	public List<navbar> getallnavbar() {
		return service.getallnavbar();
	}
	//updating the data
	@PutMapping("/navbarupdate/{id}")
	public String updatenavbarbyid(@PathVariable Integer id, @RequestBody navbar nav) {
		return service.updatenavbarbyid(id, nav);
	}
}
