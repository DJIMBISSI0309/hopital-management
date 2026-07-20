package com.hopital.weLive;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.hopital.weLive.entities.Doctor;
import com.hopital.weLive.entities.Patient;
import com.hopital.weLive.repository.DoctorRepository;
import com.hopital.weLive.repository.PatientRepository;
import java.util.Date;

@SpringBootApplication
public class WeLiveApplication {

	public static void main(String[] args) {
		SpringApplication.run(WeLiveApplication.class, args);
	}
@Bean
CommandLineRunner start(PatientRepository patientRepository,DoctorRepository doctorRepository){
	return args -> {
		    Patient p1=new Patient(null,"Hassan","hassan@example.com","123456789", new Date(),"Diagnosis 1");
			Patient p2=new Patient(null,"Sara","sara@example.com","987654321", new Date(),"Diagnosis 2");

			List<Patient>  patients=patientRepository.findAll();
			patients.forEach(p->{
				System.out.println(p.toString());
			});

			List<Doctor> doctors=doctorRepository.findAll();
			doctors.forEach(d->{
				System.out.println(d.toString());
			});


	};
}

@Bean 
  PasswordEncoder passwordEncoder(){
	return new BCryptPasswordEncoder();
}
}
