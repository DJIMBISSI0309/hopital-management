package com.hopital.weLive.entities;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy=InheritanceType.JOINED)
public class Person {

  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long p_id;

    protected String nom;
    protected String email;
    protected String contact;
    public Person(Long p_id, String nom, String email, String contact){
        this.nom = nom;
        this.p_id = p_id;
        this.email = email;
        this.contact=contact;
    }
    public Person(){}


    public void setP_id(Long id) {
        this.p_id = id;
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

    public Long getP_id() {
        return p_id;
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


}
