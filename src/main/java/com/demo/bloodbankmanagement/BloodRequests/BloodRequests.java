package com.demo.bloodbankmanagement.BloodRequests;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.demo.bloodbankmanagement.Inventory.Inventory;
import com.demo.bloodbankmanagement.Users.Users;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="bloodrequests")
public class BloodRequests {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer brequestid;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "userid", referencedColumnName = "userid",nullable=true)
	private Users user;

	private Integer patientid;
	private Integer patientgovernmentid;
	private String patientname;
	private Integer patientage;
	private String patientgender;
	private String patientbloodgroup;
	private String bloodtype;
	private String quantity;
	private String diagnosis;
	private String doctorname;
	private String deliverylocation;
	private String urgency;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate requestdate;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate deliverydate;
	private String status;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "packetid", referencedColumnName = "packetid",nullable=true)
	private Inventory inventory;
	
	public BloodRequests() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BloodRequests(Integer brequestid, Users user, Integer patientid, Integer patientgovernmentid,
			String patientname, Integer patientage, String patientgender, String patientbloodgroup, String bloodtype,
			String quantity, String diagnosis, Integer doctorid, String doctorname, String deliverylocation,
			String urgency, LocalDate requestdate, LocalDate deliverydate, String status, Inventory inventory) {
		super();
		this.brequestid = brequestid;
		this.user = user;
		this.patientid = patientid;
		this.patientgovernmentid = patientgovernmentid;
		this.patientname = patientname;
		this.patientage = patientage;
		this.patientgender = patientgender;
		this.patientbloodgroup = patientbloodgroup;
		this.bloodtype = bloodtype;
		this.quantity = quantity;
		this.diagnosis = diagnosis;
		this.doctorname = doctorname;
		this.deliverylocation = deliverylocation;
		this.urgency = urgency;
		this.requestdate = requestdate;
		this.deliverydate = deliverydate;
		this.status = status;
		this.inventory = inventory;
	}

	@Override
	public String toString() {
		return "BloodRequests [brequestid=" + brequestid + ", user=" + user + ", patientid=" + patientid
				+ ", patientgovernmentid=" + patientgovernmentid + ", patientname=" + patientname + ", patientage="
				+ patientage + ", patientgender=" + patientgender + ", patientbloodgroup=" + patientbloodgroup
				+ ", bloodtype=" + bloodtype + ", quantity=" + quantity + ", diagnosis=" + diagnosis + ", doctorname=" + doctorname + ", deliverylocation=" + deliverylocation + ", urgency="
				+ urgency + ", requestdate=" + requestdate + ", deliverydate=" + deliverydate + ", status=" + status
				+ "]";
	}

	public Integer getBrequestid() {
		return brequestid;
	}

	public void setBrequestid(Integer brequestid) {
		this.brequestid = brequestid;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public Integer getPatientid() {
		return patientid;
	}

	public void setPatientid(Integer patientid) {
		this.patientid = patientid;
	}

	public Integer getPatientgovernmentid() {
		return patientgovernmentid;
	}

	public void setPatientgovernmentid(Integer patientgovernmentid) {
		this.patientgovernmentid = patientgovernmentid;
	}

	public String getPatientname() {
		return patientname;
	}

	public void setPatientname(String patientname) {
		this.patientname = patientname;
	}

	public Integer getPatientage() {
		return patientage;
	}

	public void setPatientage(Integer patientage) {
		this.patientage = patientage;
	}

	public String getPatientgender() {
		return patientgender;
	}

	public void setPatientgender(String patientgender) {
		this.patientgender = patientgender;
	}

	public String getPatientbloodgroup() {
		return patientbloodgroup;
	}

	public void setPatientbloodgroup(String patientbloodgroup) {
		this.patientbloodgroup = patientbloodgroup;
	}

	public String getBloodtype() {
		return bloodtype;
	}

	public void setBloodtype(String bloodtype) {
		this.bloodtype = bloodtype;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public String getDoctorname() {
		return doctorname;
	}

	public void setDoctorname(String doctorname) {
		this.doctorname = doctorname;
	}

	public String getDeliverylocation() {
		return deliverylocation;
	}

	public void setDeliverylocation(String deliverylocation) {
		this.deliverylocation = deliverylocation;
	}

	public String getUrgency() {
		return urgency;
	}

	public void setUrgency(String urgency) {
		this.urgency = urgency;
	}

	public LocalDate getRequestdate() {
		return requestdate;
	}

	public void setRequestdate(LocalDate requestdate) {
		this.requestdate = requestdate;
	}

	public LocalDate getDeliverydate() {
		return deliverydate;
	}

	public void setDeliverydate(LocalDate deliverydate) {
		this.deliverydate = deliverydate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Inventory getInventory() {
		return inventory;
	}

	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}
	
	

	
	
		
	}



