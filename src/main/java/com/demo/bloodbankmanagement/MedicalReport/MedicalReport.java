package com.demo.bloodbankmanagement.MedicalReport;

import com.demo.bloodbankmanagement.BloodBank.TestAdmin;
import com.demo.bloodbankmanagement.GenUserDonations.GenUserDonations;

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
public class MedicalReport {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer specimenid;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "testadminid", referencedColumnName = "testadminid",nullable=true)
	private TestAdmin testadmin;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "donationid", referencedColumnName = "donationid",nullable=true)
	private GenUserDonations genuserdonations;
	
	private Integer weight;
	private Integer pulse;
	private Integer bodytemperature;
	private Integer systolicbp;
	private Integer diastolicbp;
	private Integer hemoglobin;
	private String diseasefound;
	private String bloodgroup;
	private String donationstatus;
	
	public MedicalReport() {
		super();
		// TODO Auto-generated constructor stub
	}

	public MedicalReport(Integer specimenid, TestAdmin testadmin, GenUserDonations genuserdonations, Integer weight,
			Integer pulse, Integer bodytemperature, Integer systolicbp, Integer diastolicbp, Integer hemoglobin,
			String diseasefound, String bloodgroup, String donationstatus) {
		super();
		this.specimenid = specimenid;
		this.testadmin = testadmin;
		this.genuserdonations = genuserdonations;
		this.weight = weight;
		this.pulse = pulse;
		this.bodytemperature = bodytemperature;
		this.systolicbp = systolicbp;
		this.diastolicbp = diastolicbp;
		this.hemoglobin = hemoglobin;
		this.diseasefound = diseasefound;
		this.bloodgroup = bloodgroup;
		this.donationstatus = donationstatus;
	}

	@Override
	public String toString() {
		return "MedicalReport [specimenid=" + specimenid + ", genuserdonations=" + genuserdonations + ", weight="
				+ weight + ", pulse=" + pulse + ", bodytemperature=" + bodytemperature + ", systolicbp=" + systolicbp
				+ ", diastolicbp=" + diastolicbp + ", hemoglobin=" + hemoglobin + ", diseasefound=" + diseasefound
				+ ", bloodgroup=" + bloodgroup + ", donationstatus=" + donationstatus + "]";
	}

	public Integer getSpecimenid() {
		return specimenid;
	}

	public void setSpecimenid(Integer specimenid) {
		this.specimenid = specimenid;
	}

	public TestAdmin getTestadmin() {
		return testadmin;
	}

	public void setTestadmin(TestAdmin testadmin) {
		this.testadmin = testadmin;
	}

	public GenUserDonations getGenuserdonations() {
		return genuserdonations;
	}

	public void setGenuserdonations(GenUserDonations genuserdonations) {
		this.genuserdonations = genuserdonations;
	}

	public Integer getWeight() {
		return weight;
	}

	public void setWeight(Integer weight) {
		this.weight = weight;
	}

	public Integer getPulse() {
		return pulse;
	}

	public void setPulse(Integer pulse) {
		this.pulse = pulse;
	}

	public Integer getBodytemperature() {
		return bodytemperature;
	}

	public void setBodytemperature(Integer bodytemperature) {
		this.bodytemperature = bodytemperature;
	}

	public Integer getSystolicbp() {
		return systolicbp;
	}

	public void setSystolicbp(Integer systolicbp) {
		this.systolicbp = systolicbp;
	}

	public Integer getDiastolicbp() {
		return diastolicbp;
	}

	public void setDiastolicbp(Integer diastolicbp) {
		this.diastolicbp = diastolicbp;
	}

	public Integer getHemoglobin() {
		return hemoglobin;
	}

	public void setHemoglobin(Integer hemoglobin) {
		this.hemoglobin = hemoglobin;
	}

	public String getDiseasefound() {
		return diseasefound;
	}

	public void setDiseasefound(String diseasefound) {
		this.diseasefound = diseasefound;
	}

	public String getBloodgroup() {
		return bloodgroup;
	}

	public void setBloodgroup(String bloodgroup) {
		this.bloodgroup = bloodgroup;
	}

	public String getDonationstatus() {
		return donationstatus;
	}

	public void setDonationstatus(String donationstatus) {
		this.donationstatus = donationstatus;
	}
	
	
	
	
	
	




	
	
}
