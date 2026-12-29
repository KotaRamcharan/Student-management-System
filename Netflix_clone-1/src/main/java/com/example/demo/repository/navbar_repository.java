package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.navbar;

public interface navbar_repository extends JpaRepository<navbar, Integer> {

	void deleteByAlt(String alt);

	void deleteByDepartment(String department);

	navbar findByAlt(String alt);

	List<navbar> findByDepartment(String department);

	List<navbar> findByCourses(String courses);

	List<navbar> findByButton(String button);

}
