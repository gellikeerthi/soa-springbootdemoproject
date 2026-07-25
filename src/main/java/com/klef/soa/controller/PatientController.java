package com.klef.soa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klef.soa.entity.Patient;
import com.klef.soa.service.PatientService;
//restcontroller=controller+response body 
@RestController
public class PatientController {
	@Autowired
	private PatientService service;
	@GetMapping("/")
       public String test() {	
		return "SOA programming & Microservices";
	}
	@GetMapping("/displayall")
	//response entity has body and status
	//here return type is response entity
	public ResponseEntity<List<Patient>> displayallpatients() {
		List<Patient> patients=service.displayAllPatients();
		return ResponseEntity.status(200).body(patients);
	}
	//requestbody=>carries information sent from a client to a server
	//responsebody=>server to a client
@PostMapping("/add")
public ResponseEntity<Patient> addpatient(@RequestBody Patient p) {
	Patient patient=service.addPatient(p);
	return ResponseEntity.status(201).body(patient);
}
	
	
}
