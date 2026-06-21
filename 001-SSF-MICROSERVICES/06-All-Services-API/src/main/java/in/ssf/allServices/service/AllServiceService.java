package in.ssf.allServices.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ssf.allServices.model.AllService;
import in.ssf.allServices.repo.AllServicesRepo;

@Service
public class AllServiceService {

	@Autowired
	public AllServicesRepo serviceRepo;
	
	
	public String saveService(AllService service)
	{
		serviceRepo.save(service);
		return "Service Saved";
	}
	
	public List<AllService> getAllService()
	{
		return serviceRepo.findAll();
	}
	
	public List<AllService> getAllServiceOfProvider(Long providerId)
	{
		
		return serviceRepo.findAllByProviderId(providerId);	
	}
	
	public AllService getServiceById(Long serviceId)
	{
		return serviceRepo.findById(serviceId).orElseThrow(
				()-> new RuntimeException("Service Not Found for serviceId = "+serviceId));
	}
	
	public String updateServiceById(Long serviceId,AllService request)
	{
		AllService service = serviceRepo.findById(serviceId).orElseThrow(
				()-> new RuntimeException("Service Not Found for serviceId = "+serviceId));
		
		if(request.getAvailable()!=null)
			service.setAvailable(request.getAvailable());
		if(request.getDescription()!=null)
			service.setDescription(request.getDescription());
		if(request.getPrice()!=null)
			service.setPrice(request.getPrice());
		if(request.getTitle()!=null)
			service.setTitle(request.getTitle());
		serviceRepo.save(service);
		return "Service Updated Successfully";
	}
	
	public String deleteServiceById(Long serviceId)
	{
		serviceRepo.deleteById(serviceId);
		return "Service Deleted Successfully";
	}
}
