package com.infy.test;

import java.util.List;

import com.infy.exception.MobileServiceException;
import com.infy.model.ServiceRequest;
import com.infy.service.MobileService;
import com.infy.service.MobileServiceImpl;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MobileServiceTest {

    private MobileService mobileService= new MobileServiceImpl();
    @Test
	public void registerRequestInvalidBrandTest() {
		ServiceRequest service = new ServiceRequest();
		
		service.setBrand("abc");
		service.setCustomerName("John");
		service.setContactNumber(9876765487L);
	    service.setiMEINumber(1234567890123456L);
	    service.setIssues(List.of("Battery"));
	    
	    assertThrows(MobileServiceException.class,()->mobileService.registerRequest(service));
	}

    @Test
	public void registerRequestInvalidContactNumberTest() {
		ServiceRequest service = new ServiceRequest();
		
		service.setBrand("Twoplusone");
	    service.setCustomerName("John");
	    service.setContactNumber(78757L);
	    service.setiMEINumber(1234567890123456L);
	    service.setIssues(List.of("Battery"));
	    
	    assertThrows(MobileServiceException.class,()->mobileService.registerRequest(service));
	}

    @Test
	public void registerRequestInvalidIssuesTest() {
		ServiceRequest service = new ServiceRequest();
		
		service.setBrand("Twoplusone");
	    service.setCustomerName("John");
	    service.setContactNumber(9876765487L);
	    service.setiMEINumber(1234567890123456L);
	    service.setIssues(List.of("Broken Screen"));
	    
	    assertThrows(MobileServiceException.class,()->mobileService.registerRequest(service));
	}

}
