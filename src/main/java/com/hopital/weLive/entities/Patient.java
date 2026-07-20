package com.hopital.weLive.entities;

import java.util.Date;

import jakarta.persistence.*;


@Entity
public class Patient extends Person{
   

    private String diagnostique;
    @Temporal(TemporalType.DATE)
    private Date admission_date;
   

    public Patient (Long patient_id,String nom ,String email,String contact, Date admission_date,String  diagnostique){
        super(patient_id,nom,email,contact);
        this.admission_date=admission_date;
        this.diagnostique = diagnostique;
    } 
    public Patient(){}
    @Override
    public String toString(){
        return "Patient{" +
        "p_id=" + p_id +
        ",email=" + email +
        ", nom='" + nom + '\'' +
        ",dateAdmission=" + admission_date +
        ",diagnostique=" + diagnostique +
        ",contact=" + contact +
        '}';
    }
 
     public void setDiagnostique(String diagnostique) {
        this.diagnostique = diagnostique;
    }
    
    

    public void setAdmission_date(Date admission_date) {
        this.admission_date = admission_date;
    }

    public String getDiagnostique() {
        return diagnostique;
    }
    
    public Date getAdmission_date() {
        return admission_date;
    }



}
