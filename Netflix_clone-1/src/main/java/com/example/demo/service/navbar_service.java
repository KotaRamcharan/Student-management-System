package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.models.navbar;

public interface navbar_service {
	public String addnavbar(navbar nav);
	//multiple data insertions
	public String addnavbars(List<navbar> navs);
	//deleting
	public String deletebyid(Integer id);
	public String deletebyalt(String alt);
	public String deletebydepartment(String department);
	//fetching
	public Optional<navbar> navbardatabyid(Integer id);
	public navbar navbardatabyalt(String alt);
	public List<navbar> navbardatabydepartment(String department);
	public List<navbar> navbardatabycourses(String courses);
	public List<navbar> navbardatabybutton(String button);
	public List<navbar> getallnavbar();
	//updating the data
	public String updatenavbarbyid(Integer id, navbar nav);
}
