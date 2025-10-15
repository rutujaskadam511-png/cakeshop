package com.cakeshop.CakeshopProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Feedback {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	@NotBlank(message = "Name can not be blank")
    @Pattern(regexp = "^[a-zA-Z\s]+$", message = "Name can contain only alphabets")
    private String name;
	@NotBlank(message = "Email Id can not be blank")
	@Email(message ="Invalid Emailid")
    private String emailid;
	private String rating;
	private String msg;
	public int getId() {
		return id;
	}
	public void setId(int fid) {
		this.id = fid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public String getRating() {
		return rating;
	}
	public void setRating(String rating) {
		this.rating = rating;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}

}
