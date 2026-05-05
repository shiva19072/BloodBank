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
@Table(name="plasma")
public class Plasma {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer plasmaid;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="packetid", referencedColumnName="packetid", nullable=true)
	Inventory inventory;
	
	private String quantity;

	public Plasma() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Plasma(Integer plasmaid, Inventory inventory, String quantity) {
		super();
		this.plasmaid = plasmaid;
		this.inventory = inventory;
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "Plasma [plasmaid=" + plasmaid + ", inventory=" + inventory + ", quantity=" + quantity + "]";
	}

	public Integer getPlasmaid() {
		return plasmaid;
	}

	public void setPlasmaid(Integer plasmaid) {
		this.plasmaid = plasmaid;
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
