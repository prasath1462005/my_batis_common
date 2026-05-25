package com.common.model;

import java.io.Serializable;

public class LeaveBalance implements  Serializable{
	
	private static final long serialVersionUID = 1L;

	private int id;
	
	private int totalLeave;
	
	private int remaingLeave;
	
	private int employeeId;

	public LeaveBalance() {
		super();
	}

	public LeaveBalance(int id, int totalLeave, int remaingLeave, int employeeId) {
		super();
		this.id = id;
		this.totalLeave = totalLeave;
		this.remaingLeave = remaingLeave;
		this.employeeId = employeeId;
	}



	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getTotalLeave() {
		return totalLeave;
	}

	public void setTotalLeave(int totalLeave) {
		this.totalLeave = totalLeave;
	}

	public int getRemaingLeave() {
		return remaingLeave;
	}

	public void setRemaingLeave(int remaingLeave) {
		this.remaingLeave = remaingLeave;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	
}
