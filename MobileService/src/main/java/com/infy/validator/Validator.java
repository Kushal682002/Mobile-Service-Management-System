package com.infy.validator;

import java.util.List;


import com.infy.exception.MobileServiceException;
import com.infy.model.ServiceRequest;

public class Validator {

	public void validate(ServiceRequest service) throws MobileServiceException{	
		//your code goes here
		if(!isValidBrand(service.getBrand())) {
			throw new MobileServiceException("Validator.INVALID_BRAND");
		}
		if(!isValidIssues(service.getIssues())) {
			throw new MobileServiceException("Validator.INVALID_NO_OF_ISSUES");
		}
		if(!isValidIMEINumber(service.getiMEINumber())) {
			throw new MobileServiceException("Validator.INVALID_IMEI_NUMBER");
		}
		if(!isValidContactNumber(service.getContactNumber())) {
			throw new MobileServiceException("Validator.INVALID_CONTACT_NUMBER");
		}
		if(!isValidCustomerName(service.getCustomerName())) {
			throw new MobileServiceException("Validator.INVALID_CUSTOMER_NAME");
		}
		
	}	

	
	// validates the brand
	// brand should always start with a upper case alphabet 
	// and can be followed by one or more alphabets (lower case or upper case) 
	public Boolean isValidBrand(String brand){
		String regex = "^[A-Z][a-zA-Z]+$";
		return brand != null && brand.matches(regex);
	}
	
	
	// validates the list of issues
	// checks if the list is null or empty
	public Boolean isValidIssues(List<String> issues) {
		if(issues == null || issues.isEmpty()) {
			return false;
		}
		return true;
	}

	// validates the IMEINumber
	// it should be a 16 digit number 
	public Boolean isValidIMEINumber(Long iMEINumber) {
		if(iMEINumber == null) {
			return false;
		}
		
		return iMEINumber.toString().length() == 16;
	}
	
	// validates the contact number
	// should contain 10 numeric characters and should not contain 10 repetitive characters
	public Boolean isValidContactNumber(Long contactNumber) {
		if(contactNumber == null) {
			return false;
		}
		
		String number=  contactNumber.toString();
		
		if(number.length() != 10) {
			return false;
		}
		
		char first = number.charAt(0);
		
		for(int i=1;i<number.length();i++) {
			if(number.charAt(i)!=first) {
				return true;
			}
		}
		return false;
		
		// return !number.matches("^(\\d)\\1{9}$")
	}
	
	
	// validates the customer name
	// should contain at least one word and each word separated by a single space should contain at least one letter.
	// the first letter of every word should be an upper case character 
	public Boolean isValidCustomerName(String customerName) {
		if(customerName == null) {
			return false;
		}
		String regex = "^[A-Z][a-z]*( [A-Z][a-z]*)*$";
		return customerName.matches(regex);
	}
}
