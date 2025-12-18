package com.insurance.healthinc.dto;

import lombok.Data;

public class HealthInsuranceRequestDTO {

	private HealthPersonalDetailsDTO personalDetails;
	private HealthLocationDetailsDTO locationDetails;
	private HealthAdditionalDetailsDTO additionalDetails;

	public HealthPersonalDetailsDTO getPersonalDetails() {
		return personalDetails;
	}

	public void setPersonalDetails(HealthPersonalDetailsDTO personalDetails) {
		this.personalDetails = personalDetails;
	}

	public HealthLocationDetailsDTO getLocationDetails() {
		return locationDetails;
	}

	public void setLocationDetails(HealthLocationDetailsDTO locationDetails) {
		this.locationDetails = locationDetails;
	}

	public HealthAdditionalDetailsDTO getAdditionalDetails() {
		return additionalDetails;
	}

	public void setAdditionalDetails(HealthAdditionalDetailsDTO additionalDetails) {
		this.additionalDetails = additionalDetails;
	}

}
