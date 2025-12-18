package com.insurance.healthinc.dto;

import java.util.List;

import lombok.Data;

public class HealthPersonalDetailsDTO {

	private String firstName;
	private String lastName;
	private String gender; // MALE / FEMALE / OTHER
	private Integer age;
	private String dob; // yyyy-MM-dd
	private Boolean smoker;
	private Boolean alcoholConsumption;
	private List<String> preExistingDiseases; // Diabetes, Hypertension, etc.
	private String bloodGroup;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public Boolean getSmoker() {
		return smoker;
	}

	public void setSmoker(Boolean smoker) {
		this.smoker = smoker;
	}

	public Boolean getAlcoholConsumption() {
		return alcoholConsumption;
	}

	public void setAlcoholConsumption(Boolean alcoholConsumption) {
		this.alcoholConsumption = alcoholConsumption;
	}

	public List<String> getPreExistingDiseases() {
		return preExistingDiseases;
	}

	public void setPreExistingDiseases(List<String> preExistingDiseases) {
		this.preExistingDiseases = preExistingDiseases;
	}

	public String getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}

}
