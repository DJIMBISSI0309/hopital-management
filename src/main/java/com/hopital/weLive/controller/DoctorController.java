package com.hopital.weLive.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.hopital.weLive.entities.Doctor;
import com.hopital.weLive.repository.DoctorRepository;

import jakarta.validation.Valid;
@Controller
public class DoctorController {
    
@Autowired
private DoctorRepository doctorRepository;

       @GetMapping("/doctor/index")
       public String index(Model model,
         @RequestParam(name="page",defaultValue="0") int page,
         @RequestParam(name="size",defaultValue="5") int size,
         @RequestParam(name="keyword",defaultValue="")  String kw

       ){
        Page<Doctor> pageDoctor=doctorRepository.findByNomContains(kw, PageRequest.of(page,size));
        model.addAttribute("listDoctors",pageDoctor.getContent());
        model.addAttribute("pages", new int[pageDoctor.getTotalPages()] );
        model.addAttribute("currentPage",page);
        model.addAttribute("keyword",kw);
        return "doctors";


       }

        @GetMapping("/admin/deleteDoctor")
        public String deleteDoctor(@RequestParam(name="id") Long id,String keyword,int page){
        doctorRepository.deleteById(id);
        return  "redirect:/doctor/index?page="+page+"&keyword="+keyword; 
        }
        @GetMapping("/admin/formDoctor")
        public String formDoctor(Model model){
            model.addAttribute("doctor",new Doctor());
            return "formDoctor";

        }
        @PostMapping("/admin/saveDoctor")
        public String saveDoctor(@Valid Doctor doctor,BindingResult bindingResult){
            if(bindingResult.hasErrors()) return "formDoctor";
            doctorRepository.save(doctor);
            return "redirect:/doctor/index";
            
        }
        @GetMapping("/admin/editDoctor")
        public String editDoctor(@RequestParam(name="id") Long id ,Model model ){
           Doctor doctor=doctorRepository.findById(id).get();
           model.addAttribute("doctor",doctor) ;
           return "editDoctor";
        }
       


}
