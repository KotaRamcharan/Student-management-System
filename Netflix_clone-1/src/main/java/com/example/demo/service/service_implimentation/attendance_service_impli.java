package com.example.demo.service.service_implimentation;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.demo.models.attendance;
import com.example.demo.repository.attendancerepository;
import com.example.demo.service.attendance_service;

@Service
public class attendance_service_impli implements attendance_service {
	final attendancerepository repo;

	attendance_service_impli(attendancerepository repo) {
		this.repo = repo;
	}

	@Override
	public String addattendance(attendance a) {
		repo.save(a);
		return "Successfully inserted";
	}

	@Override
	public String addattendances(List<attendance> attendances) {
		repo.saveAll(attendances);
		return "Successfully inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "Successfully Deleted:"+id;
	}

	@Override
	public String deletebyrollnumber(String rollnumber) {
		repo.deleteByRollnumber(rollnumber);
		return "Successfully Deleted:"+rollnumber;
	}

	@Override
	public String deletebycoursecode(String coursecode) {
		repo.deleteByCoursecode(coursecode);
		return "Successfully Deleted:"+coursecode;
	}

	@Override
	public Optional<attendance> attendancedatabyid(Integer id) {
		return repo.findById(id);
	}

	@Override
	public List<attendance> attendancedatabyrollnumber(String rollnumber) {
		return repo.findByRollnumber(rollnumber);
	}

	@Override
	public List<attendance> attendancedatabycoursecode(String coursecode) {
		return repo.findByCoursecode(coursecode);
	}

	@Override
	public List<attendance> getallattendances() {
		return repo.findAll();
	}

}
