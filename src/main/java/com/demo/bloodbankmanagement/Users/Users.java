package com.demo.bloodbankmanagement.Users;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class Users {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer userid;
	private String name;
	private String username;
	private String password;
	private String mail;
	private Long phonenumber;
	private String usertype;
	
	public Users(Integer userid, String name, String username, String password, String mail, Long phonenumber,
			String usertype) {
		super();
		this.userid = userid;
		this.name = name;
		this.username = username;
		this.password = password;
		this.mail = mail;
		this.phonenumber = phonenumber;
		this.usertype = usertype;
	}

	public Users() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Users [userid=" + userid + ", name=" + name + ", username=" + username + ", password=" + password
				+ ", mail=" + mail + ", phonenumber=" + phonenumber + ", usertype=" + usertype + "]";
	}

	public Integer getUserid() {
		return userid;
	}

	public void setUserid(Integer userid) {
		this.userid = userid;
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
	
	
	
	

	
	
	

}
