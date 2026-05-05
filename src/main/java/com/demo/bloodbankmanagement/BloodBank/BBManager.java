package com.demo.bloodbankmanagement.BloodBank;

import com.demo.bloodbankmanagement.RegisterAdmins.RegisterAdmin;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="bbmanager")
public class BBManager {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer managerid;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="organisationid", referencedColumnName="organisationid", nullable=true)
	RegisterAdmin registeradmin;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="bloodbankid", referencedColumnName="bloodbankid", nullable=true)
	BloodBank bloodbank;

	public BBManager() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BBManager(Integer managerid, RegisterAdmin registeradmin, BloodBank bloodbank) {
		super();
		this.managerid = managerid;
		this.registeradmin = registeradmin;
		this.bloodbank = bloodbank;
	}

	@Override
	public String toString() {
		return "BBManager [managerid=" + managerid + ", registeradmin=" + registeradmin + ", bloodbank=" + bloodbank
				+ "]";
	}

	public Integer getManagerid() {
		return managerid;
	}

	public void setManagerid(Integer managerid) {
		this.managerid = managerid;
	}

	public RegisterAdmin getRegisteradmin() {
		return registeradmin;
	}

	public void setRegisteradmin(RegisterAdmin registeradmin) {
		this.registeradmin = registeradmin;
	}

	public BloodBank getBloodbank() {
		return bloodbank;
	}

	public void setBloodbank(BloodBank bloodbank) {
		this.bloodbank = bloodbank;
	}
	
	
	

}
