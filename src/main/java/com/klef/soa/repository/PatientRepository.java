package com.klef.soa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klef.soa.entity.Patient;
//@Repository represnts database logic
//jpa repo contains all inbuilt methods we access methods through patient repo
import java.util.List;

@Repository //represnts database logic
public interface PatientRepository extends JpaRepository<Patient, Long>{

	//from patient p where p.gender=?1
	List<Patient> findByGender(String gender);
	
	
	
	
	
	
}
