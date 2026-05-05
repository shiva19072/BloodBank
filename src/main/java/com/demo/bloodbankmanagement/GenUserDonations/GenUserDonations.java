package com.demo.bloodbankmanagement.GenUserDonations;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.demo.bloodbankmanagement.RegisterGenUsers.RegisterGenUser;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="genuserdonations")
public class GenUserDonations {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer donationid;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "userid", referencedColumnName = "userid",nullable=true)
	private RegisterGenUser registergenuser;
	
	private String venue;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate bookingdate;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate donationdate;

	public GenUserDonations() {
		super();
		// TODO Auto-generated constructor stub
	}

	public GenUserDonations(Integer donationid, RegisterGenUser registergenuser, String venue, LocalDate bookingdate,
			LocalDate donationdate) {
		super();
		this.donationid = donationid;
		this.registergenuser = registergenuser;
		this.venue = venue;
		this.bookingdate = bookingdate;
		this.donationdate = donationdate;
	}

	@Override
	public String toString() {
		return "GenUserDonations [donationid=" + donationid + ", registergenuser=" + registergenuser + ", venue="
				+ venue + ", bookingdate=" + bookingdate + ", donationdate=" + donationdate + "]";
	}

	public Integer getDonationid() {
		return donationid;
	}

	public void setDonationid(Integer donationid) {
		this.donationid = donationid;
	}

	public RegisterGenUser getRegistergenuser() {
		return registergenuser;
	}

	public void setRegistergenuser(RegisterGenUser registergenuser) {
		this.registergenuser = registergenuser;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public LocalDate getBookingdate() {
		return bookingdate;
	}

	public void setBookingdate(LocalDate bookingdate) {
		this.bookingdate = bookingdate;
	}

	public LocalDate getDonationdate() {
		return donationdate;
	}

	public void setDonationdate(LocalDate donationdate) {
		this.donationdate = donationdate;
	}
	
	
	

}
