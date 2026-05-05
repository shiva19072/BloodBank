package com.demo.bloodbankmanagement.Hospital;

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
@Table(name="hospitaladmin")
public class HospitalAdmin {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer hospitaladminid;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="organisationid", referencedColumnName="organisationid", nullable=true)
	RegisterAdmin registeradmin;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="hospitalid", referencedColumnName="hospitalid", nullable=true)
	Hospital hospital;

	public HospitalAdmin() {
		super();
		// TODO Auto-generated constructor stub
	}

	public HospitalAdmin(Integer hospitaladminid, RegisterAdmin registeradmin, Hospital hospital) {
		super();
		this.hospitaladminid = hospitaladminid;
		this.registeradmin = registeradmin;
		this.hospital = hospital;
	}

	@Override
	public String toString() {
		return "HospitalAdmin [hospitaladminid=" + hospitaladminid + ", registeradmin=" + registeradmin + ", hospital="
				+ hospital + "]";
	}

	public Integer getHospitaladminid() {
		return hospitaladminid;
	}

	public void setHospitaladminid(Integer hospitaladminid) {
		this.hospitaladminid = hospitaladminid;
	}

	public RegisterAdmin getRegisteradmin() {
		return registeradmin;
	}

	public void setRegisteradmin(RegisterAdmin registeradmin) {
		this.registeradmin = registeradmin;
	}

	public Hospital getHospital() {
		return hospital;
	}

	public void setHospital(Hospital hospital) {
		this.hospital = hospital;
	}
	
	
}
