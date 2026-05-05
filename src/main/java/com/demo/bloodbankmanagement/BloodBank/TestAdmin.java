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
@Table(name="testadmin")
public class TestAdmin {

	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer testadminid;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="organisationid", referencedColumnName="organisationid", nullable=true)
	RegisterAdmin registeradmin;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="bloodbankid", referencedColumnName="bloodbankid", nullable=true)
	BloodBank bloodbank;

	public TestAdmin() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TestAdmin(Integer testadminid, RegisterAdmin registeradmin, BloodBank bloodbank) {
		super();
		this.testadminid = testadminid;
		this.registeradmin = registeradmin;
		this.bloodbank = bloodbank;
	}

	@Override
	public String toString() {
		return "TestAdmin [testadminid=" + testadminid + ", registeradmin=" + registeradmin + ", bloodbank=" + bloodbank
				+ "]";
	}

	public Integer getTestadminid() {
		return testadminid;
	}

	public void setTestadminid(Integer testadminid) {
		this.testadminid = testadminid;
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
