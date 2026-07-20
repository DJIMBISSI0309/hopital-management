package com.hopital.weLive.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.hopital.weLive.entities.Patient;

public interface PatientRepository extends JpaRepository<Patient,Long>{
    Page<Patient> findByNomContains(String kw,Pageable pageable);
}
