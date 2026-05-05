package com.demo.bloodbankmanagement.Inventory;

import com.demo.bloodbankmanagement.BloodBank.BBManager;
import com.demo.bloodbankmanagement.MedicalReport.MedicalReport;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="medicalreport")
public class Inventory {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer packetid;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="managerid", referencedColumnName="managerid", nullable=true)
	BBManager bbmanager;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="specimenid", referencedColumnName="specimenid", nullable=true)
	MedicalReport medicalreport;
	
	private String quantity;
	private String status;
	private String storedbloodtype;
	
	public Inventory() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Inventory(Integer packetid, BBManager bbmanager, MedicalReport medicalreport, String quantity, String status,
			String storedbloodtype) {
		super();
		this.packetid = packetid;
		this.bbmanager = bbmanager;
		this.medicalreport = medicalreport;
		this.quantity = quantity;
		this.status = status;
		this.storedbloodtype = storedbloodtype;
	}

	@Override
	public String toString() {
		return "Inventory [packetid=" + packetid + ", medicalreport=" + medicalreport + ", quantity=" + quantity
				+ ", status=" + status + ", storedbloodtype=" + storedbloodtype + "]";
	}

	public Integer getPacketid() {
		return packetid;
	}

	public void setPacketid(Integer packetid) {
		this.packetid = packetid;
	}

	public BBManager getBbmanager() {
		return bbmanager;
	}

	public void setBbmanager(BBManager bbmanager) {
		this.bbmanager = bbmanager;
	}

	public MedicalReport getMedicalreport() {
		return medicalreport;
	}

	public void setMedicalreport(MedicalReport medicalreport) {
		this.medicalreport = medicalreport;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStoredbloodtype() {
		return storedbloodtype;
	}

	public void setStoredbloodtype(String storedbloodtype) {
		this.storedbloodtype = storedbloodtype;
	}
	
	

}
