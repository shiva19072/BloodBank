package com.demo.bloodbankmanagement.Inventory;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="platelets")
public class Platelets {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer plateletsid;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="packetid", referencedColumnName="packetid", nullable=true)
	Inventory inventory;
	
	private String quantity;

	public Platelets() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Platelets(Integer plateletsid, Inventory inventory, String quantity) {
		super();
		this.plateletsid = plateletsid;
		this.inventory = inventory;
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "Platelets [plateletsid=" + plateletsid + ", inventory=" + inventory + ", quantity=" + quantity + "]";
	}

	public Integer getPlateletsid() {
		return plateletsid;
	}

	public void setPlateletsid(Integer plateletsid) {
		this.plateletsid = plateletsid;
	}

	public Inventory getInventory() {
		return inventory;
	}

	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	
	

}
