package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.models.faculty;

public interface facultyrepository extends JpaRepository<faculty, Integer> {

	void deleteByEmail(String email);

	void deleteByMobilenumber(Long mobilenumber);

	void deleteByUsername(String username);

	void deleteByFacultycode(String facultycode);

	faculty findByUsername(String username);

	faculty findByEmail(String email);

	faculty findByMobilenumber(Long mobilenumber);

	faculty findByFacultycode(String facultycode);

}
