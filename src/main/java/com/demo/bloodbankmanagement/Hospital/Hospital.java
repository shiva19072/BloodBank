package com.demo.bloodbankmanagement.Hospital;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="hospital")
public class Hospital {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer hospitalid;
	
	private String hospitalname;
	private Integer hospitalphonenumber;
	private String hospitaladdress;
	
	public Hospital() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Hospital(Integer hospitalid, String hospitalname, Integer hospitalphonenumber, String hospitaladdress) {
		super();
		this.hospitalid = hospitalid;
		this.hospitalname = hospitalname;
		this.hospitalphonenumber = hospitalphonenumber;
		this.hospitaladdress = hospitaladdress;
	}

	@Override
	public String toString() {
		return "Hospital [hospitalid=" + hospitalid + ", hospitalname=" + hospitalname + ", hospitalphonenumber="
				+ hospitalphonenumber + ", hospitaladdress=" + hospitaladdress + "]";
	}

	public Integer getHospitalid() {
		return hospitalid;
	}

	public void setHospitalid(Integer hospitalid) {
		this.hospitalid = hospitalid;
	}

	public String getHospitalname() {
		return hospitalname;
	}

	public void setHospitalname(String hospitalname) {
		this.hospitalname = hospitalname;
	}

	public Integer getHospitalphonenumber() {
		return hospitalphonenumber;
	}

	public void setHospitalphonenumber(Integer hospitalphonenumber) {
		this.hospitalphonenumber = hospitalphonenumber;
	}

	public String getHospitaladdress() {
		return hospitaladdress;
	}

	public void setHospitaladdress(String hospitaladdress) {
		this.hospitaladdress = hospitaladdress;
	}
	
	

	
	
}
