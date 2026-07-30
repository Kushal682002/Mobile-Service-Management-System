package com.infy.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.infy.dao.MobileServiceDAO;
import com.infy.dao.MobileServiceDAOImpl;
import com.infy.exception.MobileServiceException;
import com.infy.model.ServiceReport;
import com.infy.model.ServiceRequest;
import com.infy.model.Status;
import com.infy.validator.Validator;

public class MobileServiceImpl implements MobileService{
	
	private MobileServiceDAO dao=new MobileServiceDAOImpl();
	
	private Validator validator=new Validator();
	
	private static final Logger LOGGER = LogManager.getLogger(MobileServiceImpl.class);
	
	@Override
	public ServiceRequest registerRequest(ServiceRequest service) throws MobileServiceException {
		try {
			validator.validate(service);
			
			Float cost = calculateEstimateCost(service.getIssues());
			
			if(cost <= 0) {
				throw new MobileServiceException("Service.INVALID_ISSUES");
			}
			
			service.setServiceFee(cost);
			service.setStatus(Status.ACCEPTED);
			service.setTimeOfRequest(LocalDateTime.now());
			
			ServiceRequest savedService = dao.registerRequest(service);
			
			return savedService;
		}catch(MobileServiceException e) {
			LOGGER.error(e.getMessage(),e);
			throw e;
		}
	}

	@Override
	public Float calculateEstimateCost(List<String> issues) throws MobileServiceException {
			Float totalCost = 0f;
			
			for(String issue : issues) {
				if(issue.equalsIgnoreCase("BATTERY")) {
					totalCost += 10;
				}else if(issue.equalsIgnoreCase("CAMERA")) {
					totalCost += 5;
				}else if(issue.equalsIgnoreCase("SCREEN")) {
					totalCost += 15;
				}
			}
			return totalCost;
		
	}

	@Override
	public List<ServiceReport> getServices(Status status) throws MobileServiceException {
		try {
			List<ServiceReport> report = new ArrayList<>();
			List<ServiceRequest> services = dao.getServices();
			report = services.stream().filter(service->service.getStatus() == status).map(service->new ServiceReport(service.getServiceId(),service.getBrand(),service.getIssues(),service.getServiceFee())).collect(Collectors.toList());
			if(report.isEmpty()) {
				throw new MobileServiceException("Service.NO_RECORDS_FOUND");
			}
			
			return report;
		}catch(MobileServiceException e) {
			LOGGER.error(e.getMessage(),e);
			throw e;
		}
	}

}
