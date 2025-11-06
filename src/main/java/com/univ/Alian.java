package com.univ;

import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="alian_table")
public class Alian {
	@Id
	private int aid;
	@Embedded
	private  AlianName aname;
	private String color;
	
	public Alian(int aid, AlianName aname, String color) {
		super();
		this.aid = aid;
		this.aname = aname;
		this.color = color;
	}

	public Alian() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	
	public AlianName getAname() {
		return aname;
	}

	public void setAname(AlianName aname) {
		this.aname = aname;
	}


	

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	@Override
	public String toString() {
		return "Alian [aid=" + aid + ", aname=" + aname + ", color=" + color + "]";
	}
	
	
}
