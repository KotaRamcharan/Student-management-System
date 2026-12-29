package com.example.demo.service.service_implimentation;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.example.demo.models.registration;
import com.example.demo.repository.registrationrepository;
import com.example.demo.service.registration_service;

import jakarta.transaction.Transactional;
@Service
public class registration_service_impli implements registration_service {
	final registrationrepository repo;

	registration_service_impli(registrationrepository repo) {
		this.repo = repo;
	}
	@Override
	public String registration(registration r) {
		repo.save(r);
		return "Successfully inserted";
	}

	@Override
	public String registrations(ArrayList<registration> reg) {
		repo.saveAll(reg);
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
	public String deletebyemail(String email) {
		repo.deleteByEmail(email);
		return "Successfully Deleted:"+email;
	}
	@Transactional
	@Override
	public String deletebymobilenumber(Long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "Successfully Deleted:"+mobilenumber;
	}
	@Transactional
	@Override
	public String deletebyusername(String username) {
		repo.deleteByUsername(username);
		return "Successfully Deleted:"+username;
	}

	
	@Override
	public Optional<registration> registrationdatabyid(Integer id) {
		
		return repo.findById(id); 
	}

	@Override
	public registration registrationdatabyusername(String username) {
		
		return repo.findByUsername(username);
	}

	@Override
	public registration regsitrationdatabyemail(String email) {
		
		return repo.findByEmail(email);
	}

	@Override
	public registration registrationdatabymobilenumber(Long mobilenumber) {
	
		return repo.findByMobilenumber(mobilenumber);
	}
	@Override
	 public List<registration>getalldetails(){
		 return repo.findAll();
	 }
	 @Override
	 public String updateregistrationbyid(Integer id, registration r) {
		 Optional<registration> olddata = repo.findById(id);
		 if(olddata.isPresent()) {
			 registration existingdata = olddata.get();
			 existingdata.setFirstname(r.getFirstname());
			 existingdata.setLastname(r.getLastname());
			 existingdata.setEmail(r.getEmail());
			 existingdata.setMobilenumber(r.getMobilenumber());
			 existingdata.setPassword(r.getPassword());
			 existingdata.setUsername(r.getUsername());
			 existingdata.setGender(r.getGender());
			 repo.save(existingdata);
			 
		 }
		 else {
			System.out.println("Data not found");
		 }
		 return "Successfully updated";
	 }
}
