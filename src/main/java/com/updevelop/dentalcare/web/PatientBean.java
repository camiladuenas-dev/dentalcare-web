package com.updevelop.dentalcare.web;

public class PatientBean {
  private String document, fullName, phone, email;
  public PatientBean(String document, String fullName, String phone, String email){
    this.document=document; this.fullName=fullName; this.phone=phone; this.email=email;
  }
  public String getDocument(){ return document; }
  public String getFullName(){ return fullName; }
  public String getPhone(){ return phone; }
  public String getEmail(){ return email; }
}
