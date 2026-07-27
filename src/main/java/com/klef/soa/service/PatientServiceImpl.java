package com.klef.soa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.entity.Patient;
import com.klef.soa.repository.PatientRepository;
@Service //represents business logic
public class PatientServiceImpl implements PatientService{

	@Autowired 
	//comm btw two managed objects (manged objects=beans) (controlled  by spring ioc container ) (container contains beans)
	private PatientRepository repo;
	@Override
	public Patient addPatient(Patient patient) {
		// TODO Auto-generated method stub
		return repo.save(patient);
		}

	@Override
	public List<Patient> displayAllPatients() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Patient updatePatient(Patient p) {
		//Patient is the existing object and p is the input
		// TODO Auto-generated method stub
		Optional<Patient> optional=repo.findById(p.getId());
		if(optional.isPresent()) { //isPresnet obj will be returned and if not present null will be returned
			Patient patient=optional.get();
			patient.setName(p.getName());
			patient.setAge(p.getAge());
			patient.setContact(p.getContact());
			patient.setRemarks(p.getRemarks());
		return repo.save(patient);
		}
		return null;
	}

	@Override
	public Patient displayPatientById(long id) {
		// TODO Auto-generated method stub
		//optional class is a container ,may or may not contain object 
		//if id is there object will be returned else null will be returned
		//findById method returns optional class
		return repo.findById(id).orElse(null);
	}

	@Override
	public String deletePatientById(Long id) {
		// TODO Auto-generated method stub
		boolean status=repo.existsById(id);
		if(status) {
			repo.deleteById(id);
			return "Patient deleted Successfully";
		}else {
			return "Patient Id Not Found";
		}
	}

	@Override
	public List<Patient> displaypatientsByGender(String gender) {
		// TODO Auto-generated method stub
		return repo.findByGender(gender);
	}

	@Override
	public Long displayPatientCount() {
		// TODO Auto-generated method stub
		return repo.count();
	}

}
