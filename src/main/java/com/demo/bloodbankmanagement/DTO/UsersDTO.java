package com.demo.bloodbankmanagement.DTO;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

public class UsersDTO {

	private String name;
	private String username;
	private String password;
	private String mail;
	private Long phonenumber;
	private String usertype;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateofbirth;
	private String gender;
	private String bloodgroup;
	private Long governmentid;
	
	public UsersDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UsersDTO(String name, String username, String password, String mail, Long phonenumber, String usertype,
			LocalDate dateofbirth, String gender, String bloodgroup, Long governmentid) {
		super();
		this.name = name;
		this.username = username;
		this.password = password;
		this.mail = mail;
		this.phonenumber = phonenumber;
		this.usertype = usertype;
		this.dateofbirth = dateofbirth;
		this.gender = gender;
		this.bloodgroup = bloodgroup;
		this.governmentid = governmentid;
	}

	@Override
	public String toString() {
		return "UsersDTO [name=" + name + ", username=" + username + ", password=" + password + ", mail=" + mail
				+ ", phonenumber=" + phonenumber + ", usertype=" + usertype + ", dateofbirth=" + dateofbirth
				+ ", gender=" + gender + ", bloodgroup=" + bloodgroup + ", governmentid=" + governmentid + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public Long getPhonenumber() {
		return phonenumber;
	}

	public void setPhonenumber(Long phonenumber) {
		this.phonenumber = phonenumber;
	}

	public String getUsertype() {
		return usertype;
	}

	public void setUsertype(String usertype) {
		this.usertype = usertype;
	}

	public LocalDate getDateofbirth() {
		return dateofbirth;
	}

	public void setDateofbirth(LocalDate dateofbirth) {
		this.dateofbirth = dateofbirth;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getBloodgroup() {
		return bloodgroup;
	}

	public void setBloodgroup(String bloodgroup) {
		this.bloodgroup = bloodgroup;
	}

	public Long getGovernmentid() {
		return governmentid;
	}

	public void setGovernmentid(Long governmentid) {
		this.governmentid = governmentid;
	}
	
	



	
}
