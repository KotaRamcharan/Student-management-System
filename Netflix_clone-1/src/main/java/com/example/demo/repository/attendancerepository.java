package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.models.attendance;

public interface attendancerepository extends JpaRepository<attendance, Integer> {

	void deleteByRollnumber(String rollnumber);

	void deleteByCoursecode(String coursecode);

	List<attendance> findByRollnumber(String rollnumber);

	List<attendance> findByCoursecode(String coursecode);

}
