package com.insurance.healthinc.dto;

import java.util.List;

import lombok.Data;

@Data
public class HealthAdditionalDetailsDTO {

	private String policyType; // INDIVIDUAL / FAMILY_FLOATER / SENIOR
	private List<HealthPersonalDetailsDTO> members; // Family members
	private Integer sumInsured;
	private Boolean maternityCover;
	private Boolean opdCover;
	private Boolean roomRentNoCap;
	private Boolean porting;
	private String priority; // LOW_PREMIUM / BALANCED / MAX_COVER
	private Integer annualBudget;

	public String getPolicyType() {
		return policyType;
	}

	public void setPolicyType(String policyType) {
		this.policyType = policyType;
	}

	public List<HealthPersonalDetailsDTO> getMembers() {
		return members;
	}

	public void setMembers(List<HealthPersonalDetailsDTO> members) {
		this.members = members;
	}

	public Integer getSumInsured() {
		return sumInsured;
	}

	public void setSumInsured(Integer sumInsured) {
		this.sumInsured = sumInsured;
	}

	public Boolean getMaternityCover() {
		return maternityCover;
	}

	public void setMaternityCover(Boolean maternityCover) {
		this.maternityCover = maternityCover;
	}

	public Boolean getOpdCover() {
		return opdCover;
	}

	public void setOpdCover(Boolean opdCover) {
		this.opdCover = opdCover;
	}

	public Boolean getRoomRentNoCap() {
		return roomRentNoCap;
	}

	public void setRoomRentNoCap(Boolean roomRentNoCap) {
		this.roomRentNoCap = roomRentNoCap;
	}

	public Boolean getPorting() {
		return porting;
	}

	public void setPorting(Boolean porting) {
		this.porting = porting;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public Integer getAnnualBudget() {
		return annualBudget;
	}

	public void setAnnualBudget(Integer annualBudget) {
		this.annualBudget = annualBudget;
	}

}
