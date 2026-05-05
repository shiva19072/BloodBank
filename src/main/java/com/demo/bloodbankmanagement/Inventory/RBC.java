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
@Table(name="rbc")
public class RBC {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer rbcid;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="packetid", referencedColumnName="packetid", nullable=true)
	Inventory inventory;
	
	private String quantity;

	public RBC() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RBC(Integer rbcid, Inventory inventory, String quantity) {
		super();
		this.rbcid = rbcid;
		this.inventory = inventory;
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "RBC [rbcid=" + rbcid + ", inventory=" + inventory + ", quantity=" + quantity + "]";
	}

	public Integer getRbcid() {
		return rbcid;
	}

	public void setRbcid(Integer rbcid) {
		this.rbcid = rbcid;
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
