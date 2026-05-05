package com.demo.bloodbankmanagement.RegisterGenUsers;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.demo.bloodbankmanagement.Users.Users;

import jakarta.persistence.Column;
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
@Table(name="registergenuser")
public class RegisterGenUser {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer userregisterid;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "userid", referencedColumnName = "userid",nullable=true,unique = true)
	private Users user;
	@Column(name = "userid", insertable = false, updatable = false)
    private Integer userid; 
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateofbirth;
	
	private String gender;
	private String bloodgroup;
	private Long governmentid;
	
	public RegisterGenUser() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RegisterGenUser(Integer userregisterid, Users user, LocalDate dateofbirth, String gender, String bloodgroup,
			Long governmentid) {
		super();
		this.userregisterid = userregisterid;
		this.user = user;
		this.dateofbirth = dateofbirth;
		this.gender = gender;
		this.bloodgroup = bloodgroup;
		this.governmentid = governmentid;
	}

	@Override
	public String toString() {
		return "RegisterGenUser [userregisterid=" + userregisterid + ", user=" + user + ", dateofbirth=" + dateofbirth
				+ ", gender=" + gender + ", bloodgroup=" + bloodgroup + ", governmentid=" + governmentid + "]";
	}

	public Integer getUserregisterid() {
		return userregisterid;
	}

	public void setUserregisterid(Integer userregisterid) {
		this.userregisterid = userregisterid;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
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
