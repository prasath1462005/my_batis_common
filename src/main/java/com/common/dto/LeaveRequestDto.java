package com.common.dto;

import java.io.Serializable;
import java.time.LocalDate;
import com.common.enums.LeaveRequestStatus;

public class LeaveRequestDto implements Serializable{

	 	private int id;

	    private LeaveRequestStatus leaveRequestStatus;

	    private LocalDate appliedFrom;

	    private LocalDate appliedTo;

	    private String reason;

	    private int appliedBy;

	    private int approveBy;

	    public LeaveRequestDto() {
	    }

	    public LeaveRequestDto(int id,
	            LeaveRequestStatus leaveRequestStatus,
	            LocalDate from,
	            LocalDate to,
	            String reason,
	            int appliedBy,
	            int approveBy) {

	        this.id = id;
	        this.leaveRequestStatus = leaveRequestStatus;
	        this.appliedFrom = from;
	        this.appliedTo = to;
	        this.reason = reason;
	        this.appliedBy = appliedBy;
	        this.approveBy = approveBy;
	    }

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public LeaveRequestStatus getLeaveRequestStatus() {
	        return leaveRequestStatus;
	    }

	    public void setLeaveRequestStatus(
	            LeaveRequestStatus leaveRequestStatus) {

	        this.leaveRequestStatus = leaveRequestStatus;
	    }

	    public LocalDate getAppliedFrom() {
	        return appliedFrom;
	    }

	    public void setAppliedFrom(LocalDate from) {
	        this.appliedFrom = from;
	    }

	    public LocalDate getAppliedTo() {
	        return appliedTo;
	    }

	    public void setAppliedTo(LocalDate to) {
	        this.appliedTo = to;
	    }

	    public String getReason() {
	        return reason;
	    }

	    public void setReason(String reason) {
	        this.reason = reason;
	    }

	    public int getAppliedBy() {
	        return appliedBy;
	    }

	    public void setAppliedBy(int appliedBy) {
	        this.appliedBy = appliedBy;
	    }

	    public int getApproveBy() {
	        return approveBy;
	    }

	    public void setApproveBy(int approveBy) {
	        this.approveBy = approveBy;
	    }

		@Override
		public String toString() {
			return "LeaveResponseDto [id=" + id + ", leaveRequestStatus=" + leaveRequestStatus + ", appliedFrom="
					+ appliedFrom + ", appliedTo=" + appliedTo + ", reason=" + reason + ", appliedBy=" + appliedBy
					+ ", approveBy=" + approveBy + "]";
		}
}