package com.example.demo.service.service_implimentation;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.models.navbar;
import com.example.demo.repository.navbar_repository;
import com.example.demo.service.navbar_service;

import jakarta.transaction.Transactional;

@Service
public class navbar_service_impli implements navbar_service {
	final navbar_repository repo;

	navbar_service_impli(navbar_repository repo) {
		this.repo = repo;
	}

	@Override
	public String addnavbar(navbar nav) {
		repo.save(nav);
		return "Successfully inserted";
	}

	@Override
	public String addnavbars(List<navbar> navs) {
		repo.saveAll(navs);
		return "Successfully inserted";
	}

	@Transactional
	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "Successfully Deleted:"+id;
	}

	@Transactional
	@Override
	public String deletebyalt(String alt) {
		repo.deleteByAlt(alt);
		return "Successfully Deleted:"+alt;
	}

	@Transactional
	@Override
	public String deletebydepartment(String department) {
		repo.deleteByDepartment(department);
		return "Successfully Deleted:"+department;
	}

	@Override
	public Optional<navbar> navbardatabyid(Integer id) {
		return repo.findById(id);
	}

	@Override
	public navbar navbardatabyalt(String alt) {
		return repo.findByAlt(alt);
	}

	@Override
	public List<navbar> navbardatabydepartment(String department) {
		return repo.findByDepartment(department);
	}

	@Override
	public List<navbar> navbardatabycourses(String courses) {
		return repo.findByCourses(courses);
	}

	@Override
	public List<navbar> navbardatabybutton(String button) {
		return repo.findByButton(button);
	}

	@Override
	public List<navbar> getallnavbar() {
		return repo.findAll();
	}

	@Override
	public String updatenavbarbyid(Integer id, navbar nav) {
		Optional<navbar> olddata = repo.findById(id);
		if(olddata.isPresent()) {
			navbar existingdata = olddata.get();
			existingdata.setSrc(nav.getSrc());
			existingdata.setAlt(nav.getAlt());
			existingdata.setHome(nav.getHome());
			existingdata.setAboutus(nav.getAboutus());
			existingdata.setCourses(nav.getCourses());
			existingdata.setDepartment(nav.getDepartment());
			existingdata.setButton(nav.getButton());
			repo.save(existingdata);
			return "Successfully updated";
		}
		else {
			System.out.println("Data not found");
			return "Data not found";
		}
	}

}
