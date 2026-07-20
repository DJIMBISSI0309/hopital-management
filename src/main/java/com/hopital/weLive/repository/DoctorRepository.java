package com.hopital.weLive.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.hopital.weLive.entities.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Long>{
 Page<Doctor> findByNomContains(String kw, Pageable pageable);  

}
