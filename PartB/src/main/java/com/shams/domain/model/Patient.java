package com.shams.domain.model;

public class Patient extends User {
    private String dateOfBirth;
    private String insuranceDetails;
    
    public Patient(String userId, String name, String email, String phone, 
                  String dateOfBirth, String insuranceDetails) {
        super(userId, name, email, phone);
        this.dateOfBirth = dateOfBirth;
        this.insuranceDetails = insuranceDetails;
    }
    
    public String getDateOfBirth() { return dateOfBirth; }
    public String getInsuranceDetails() { return insuranceDetails; }
}