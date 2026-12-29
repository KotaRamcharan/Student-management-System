package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.example.demo.models.registration;

public interface registration_service {
public String registration(registration r);
//multiple data insertions
public String registrations(ArrayList<registration> reg);
//deleting
 public String deletebyid(Integer id);
 public String deletebyemail(String email);
 public String deletebymobilenumber(Long mobilenumber);
 public String deletebyusername(String username);
 //fetching
 public  Optional<registration> registrationdatabyid (Integer id);
 public registration registrationdatabyusername(String username);
 public registration regsitrationdatabyemail(String email);
 public registration registrationdatabymobilenumber(Long mobilenumber);
  public List<registration>getalldetails();
 
//updating the data
  public String updateregistrationbyid(Integer id, registration r);
 
}