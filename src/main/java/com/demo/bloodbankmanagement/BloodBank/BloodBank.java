package com.demo.bloodbankmanagement.BloodBank;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="bloodbank")
public class BloodBank {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer bloodbankid;
	
	private String bloodbankname;
	private Integer bloodbankphonenumber;
	private String bloodbankaddress;
	
	public BloodBank() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BloodBank(Integer bloodbankid, String bloodbankname, Integer bloodbankphonenumber, String bloodbankaddress) {
		super();
		this.bloodbankid = bloodbankid;
		this.bloodbankname = bloodbankname;
		this.bloodbankphonenumber = bloodbankphonenumber;
		this.bloodbankaddress = bloodbankaddress;
	}

	@Override
	public String toString() {
		return "BloodBank [bloodbankid=" + bloodbankid + ", bloodbankname=" + bloodbankname + ", bloodbankphonenumber="
				+ bloodbankphonenumber + ", bloodbankaddress=" + bloodbankaddress + "]";
	}

	public Integer getBloodbankid() {
		return bloodbankid;
	}

	public void setBloodbankid(Integer bloodbankid) {
		this.bloodbankid = bloodbankid;
	}

	public String getBloodbankname() {
		return bloodbankname;
	}

	public void setBloodbankname(String bloodbankname) {
		this.bloodbankname = bloodbankname;
	}

	public Integer getBloodbankphonenumber() {
		return bloodbankphonenumber;
	}

	public void setBloodbankphonenumber(Integer bloodbankphonenumber) {
		this.bloodbankphonenumber = bloodbankphonenumber;
	}

	public String getBloodbankaddress() {
		return bloodbankaddress;
	}

	public void setBloodbankaddress(String bloodbankaddress) {
		this.bloodbankaddress = bloodbankaddress;
	}
	
	

	
	
}
