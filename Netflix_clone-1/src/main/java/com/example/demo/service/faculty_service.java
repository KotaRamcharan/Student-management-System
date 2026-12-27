package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.models.faculty;

public interface faculty_service {
	public String addfaculty(faculty f);

	// multiple data insertions
	public String addfaculties(List<faculty> faculties);

	// deleting
	public String deletebyid(Integer id);

	public String deletebyemail(String email);

	public String deletebymobilenumber(Long mobilenumber);

	public String deletebyusername(String username);

	public String deletebyfacultycode(String facultycode);

	// fetching
	public Optional<faculty> facultydatabyid(Integer id);

	public faculty facultydatabyusername(String username);

	public faculty facultydatabyemail(String email);

	public faculty facultydatabymobilenumber(Long mobilenumber);

	public faculty facultydatabyfacultycode(String facultycode);

	public List<faculty> getallfaculties();

	// updating the data

}
