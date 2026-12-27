package com.example.demo.service.service_implimentation;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.demo.models.course;
import com.example.demo.repository.courserepository;
import com.example.demo.service.course_service;

@Service
public class course_service_impli implements course_service {
	final courserepository repo;

	course_service_impli(courserepository repo) {
		this.repo = repo;
	}

	@Override
	public String addcourse(course c) {
		repo.save(c);
		return "Successfully inserted";
	}

	@Override
	public String addcourses(List<course> courses) {
		repo.saveAll(courses);
		return "Successfully inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "Successfully Deleted:"+id;
	}

	@Override
	public String deletebycoursecode(String coursecode) {
		repo.deleteByCoursecode(coursecode);
		return "Successfully Deleted:"+coursecode;
	}

	@Override
	public String deletebycoursename(String coursename) {
		repo.deleteByCoursename(coursename);
		return "Successfully Deleted:"+coursename;
	}

	@Override
	public Optional<course> coursedatabyid(Integer id) {
		return repo.findById(id);
	}

	@Override
	public course coursedatabycoursecode(String coursecode) {
		return repo.findByCoursecode(coursecode);
	}

	@Override
	public course coursedatabycoursename(String coursename) {
		return repo.findByCoursename(coursename);
	}

	@Override
	public List<course> coursedatabydepartment(String department) {
		return repo.findByDepartment(department);
	}

	@Override
	public List<course> getallcourses() {
		return repo.findAll();
	}

}
