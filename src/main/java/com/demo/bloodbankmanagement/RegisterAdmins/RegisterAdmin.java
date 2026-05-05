package com.demo.bloodbankmanagement.RegisterAdmins;

import com.demo.bloodbankmanagement.Users.Users;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="registeradmin")
public class RegisterAdmin {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer requestid;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "userid", referencedColumnName = "userid",nullable=true,unique = true)
	private Users user;
	private String name;
	private String username;
	private String password;
	private String mail;
	private Long phonenumber;
	private String usertype;
	private Long organisationid;
	private String organisationname;
	private String requeststatus="PENDING";
	
	public RegisterAdmin(Integer requestid, Users user, String name, String username, String password, String mail,
			Long phonenumber, String usertype, Long organisationid, String organisationname,
			String requeststatus) {
		super();
		this.requestid = requestid;
		this.user = user;
		this.name = name;
		this.username = username;
		this.password = password;
		this.mail = mail;
		this.phonenumber = phonenumber;
		this.usertype = usertype;
		this.organisationid = organisationid;
		this.organisationname = organisationname;
		this.requeststatus = requeststatus;
	}

	public RegisterAdmin() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "RegisterAdmin [requestid=" + requestid + ", user=" + user + ", name=" + name + ", username=" + username
				+ ", password=" + password + ", mail=" + mail + ", phonenumber=" + phonenumber + ", usertype="
				+ usertype + ", organisationid=" + organisationid + ", organisationname=" + organisationname
				+ ", requeststatus=" + requeststatus + "]";
	}

	public Integer getRequestid() {
		return requestid;
	}

	public void setRequestid(Integer requestid) {
		this.requestid = requestid;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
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

	public Long getOrganisationid() {
		return organisationid;
	}

	public void setOrganisationid(Long organisationid) {
		this.organisationid = organisationid;
	}

	public String getOrganisationname() {
		return organisationname;
	}

	public void setOrganisationname(String organisationname) {
		this.organisationname = organisationname;
	}

	public String getRequeststatus() {
		return requeststatus;
	}

	public void setRequeststatus(String requeststatus) {
		this.requeststatus = requeststatus;
	}
	
	



}
