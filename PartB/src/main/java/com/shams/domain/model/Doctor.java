package com.shams.domain.model;

public class Doctor extends User {
    private String specialization;
    private String qualifications;
    
    public Doctor(String userId, String name, String email, String phone, 
                  String specialization, String qualifications) {
        super(userId, name, email, phone);
        this.specialization = specialization;
        this.qualifications = qualifications;
    }
    
    public String getSpecialization() { return specialization; }
    public String getQualifications() { return qualifications; }
}