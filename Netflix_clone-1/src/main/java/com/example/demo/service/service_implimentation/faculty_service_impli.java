package com.example.demo.service.service_implimentation;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.demo.models.faculty;
import com.example.demo.repository.facultyrepository;
import com.example.demo.service.faculty_service;

@Service
public class faculty_service_impli implements faculty_service {
	final facultyrepository repo;

	faculty_service_impli(facultyrepository repo) {
		this.repo = repo;
	}

	@Override
	public String addfaculty(faculty f) {
		repo.save(f);
		return "Successfully inserted";
	}

	@Override
	public String addfaculties(List<faculty> faculties) {
		repo.saveAll(faculties);
		return "Successfully inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "Successfully Deleted:"+id;
	}

	@Override
	public String deletebyemail(String email) {
		repo.deleteByEmail(email);
		return "Successfully Deleted:"+email;
	}

	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "Successfully Deleted:"+mobilenumber;
	}

	@Override
	public String deletebyusername(String username) {
		repo.deleteByUsername(username);
		return "Successfully Deleted:"+username;
	}

	@Override
	public String deletebyfacultycode(String facultycode) {
		repo.deleteByFacultycode(facultycode);
		return "Successfully Deleted:"+facultycode;
	}

	@Override
	public Optional<faculty> facultydatabyid(Integer id) {
		return repo.findById(id);
	}

	@Override
	public faculty facultydatabyusername(String username) {
		return repo.findByUsername(username);
	}

	@Override
	public faculty facultydatabyemail(String email) {
		return repo.findByEmail(email);
	}

	@Override
	public faculty facultydatabymobilenumber(Long mobilenumber) {
		return repo.findByMobilenumber(mobilenumber);
	}

	@Override
	public faculty facultydatabyfacultycode(String facultycode) {
		return repo.findByFacultycode(facultycode);
	}

	@Override
	public List<faculty> getallfaculties() {
		return repo.findAll();
	}

}
