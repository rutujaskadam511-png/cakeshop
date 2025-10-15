package com.cakeshop.CakeshopProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Adminlogin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int aid;

    @NotBlank(message = "Email id can not be blank")
    @Email(message = "Invalid email id")
    private String emailid;

    @NotBlank(message = "Password can not be blank")
    @Pattern(
        regexp = "^[a-zA-Z0-9@#$%^&+=]{8,15}$",
        message = "Enter a valid password (8–15 characters, letters, numbers, or special symbols)"
    )
    private String password;

    // Constructors
    public Adminlogin() {
    }

    public Adminlogin(String emailid, String password) {
        this.emailid = emailid;
        this.password = password;
    }

    // Getters and Setters
    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public String getEmailid() {
        return emailid;
    }

    public void setEmailid(String emailid) {
        this.emailid = emailid;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}