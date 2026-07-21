package com.klef.soa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.soa.entity.Patient;

//jpa repo contains all inbuilt methods we access methods through patient repo
public interface PatientRepository extends JpaRepository<Patient, Long>{

}
