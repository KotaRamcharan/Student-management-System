package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.models.course;

public interface courserepository extends JpaRepository<course, Integer> {

	void deleteByCoursecode(String coursecode);

	void deleteByCoursename(String coursename);

	course findByCoursecode(String coursecode);

	course findByCoursename(String coursename);

	List<course> findByDepartment(String department);

}
