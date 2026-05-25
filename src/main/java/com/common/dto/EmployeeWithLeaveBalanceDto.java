package com.common.dto;
import java.io.Serializable;

public class EmployeeWithLeaveBalanceDto implements Serializable{

	private static final long serialVersionUID = 1L;

	private int id;

    private String name;

    private LeaveRequestDto leaveResponse;

    private int leaveBalance;

    public EmployeeWithLeaveBalanceDto() {
        super();
    }

    public EmployeeWithLeaveBalanceDto(int id, String name,LeaveRequestDto leaveResponse,int leaveBalance) {
        super();
        this.id = id;
        this.name = name;
        this.leaveResponse = leaveResponse;
        this.leaveBalance = leaveBalance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LeaveRequestDto getLeaveResponse() {
        return leaveResponse;
    }

    public void setLeaveRequest(LeaveRequestDto leaveResponse) {
        this.leaveResponse = leaveResponse;
    }

    public int getLeaveBalance() {
        return leaveBalance;
    }

    public void setLeaveBalance(int leaveBalance) {
        this.leaveBalance = leaveBalance;
    }

	@Override
	public String toString() {
		return "EmployeeWithLeaveBalanceDto [id=" + id + ", name=" + name + ", leaveResponse=" + leaveResponse
				+ ", leaveBalance=" + leaveBalance + ", getId()=" + getId() + ", getName()=" + getName()
				+ ", getLeaveResponse()=" + getLeaveResponse() + ", getLeaveBalance()=" + getLeaveBalance()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}
    
    
}