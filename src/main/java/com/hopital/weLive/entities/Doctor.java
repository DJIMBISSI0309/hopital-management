package com.hopital.weLive.entities;

import jakarta.persistence.*;

@Entity
public class Doctor {
 @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long dr_id;
    private String nom;
    private String email;
    private String contact;
    private String specialisation;

    public Doctor(Long p_id, String nom, String email, String contact,String specialisation){
        this.nom = nom;
        this.dr_id = p_id;
        this.email = email;
        this.contact=contact;
        this.specialisation=specialisation;
    }
    public Doctor(){}
    
    @Override
    public String toString(){
        return "Doctor{" +
        "dr_id=" + dr_id +
        ",email=" + email +
        ", nom='" + nom + '\'' +
        ",specialisation=" + specialisation +
        ",contact=" + contact +
        '}';
    }

    public void setDr_id(Long id) {
        this.dr_id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

   

    public void setEmail(String email) {
        this.email = email;
    }

    public void setContact(String  contact) {
        this.contact = contact;
    }
    public void setSpecialisation(String  specialisation) {
        this.specialisation = specialisation;
    }

    public Long getDr_id() {
        return dr_id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public String getContact() {
        return contact;
    }
     public String getSpecialisation() {
        return specialisation;
    }
}
