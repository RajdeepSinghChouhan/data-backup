package in.ssf.allServices.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ssf.allServices.client.ProviderServiceClient;
import in.ssf.allServices.model.AllService;
import in.ssf.allServices.service.AllServiceService;

@RestController
@RequestMapping("/services")
@RefreshScope
public class AllServiceRestController {

	@Autowired
	public AllServiceService allservice;
	
	@Autowired
	public ProviderServiceClient providerServiceClient;
	
	@PostMapping("/data")
	public String saveServiceData(@RequestBody AllService service)
	{
		return allservice.saveService(service);
	}
	
	@GetMapping("/data")
	public List<AllService> getAllService()
	{
		return allservice.getAllService();	
	}
	
	@GetMapping("/data/my-services")
	public List<AllService> getAllServiceOfProvider(@RequestHeader("X-User-Id") Long userId)
	{
		Long providerId = providerServiceClient.getProviderIdByUserId(userId);
		
		return allservice.getAllServiceOfProvider(providerId);
	}
	
	@GetMapping("/data/{serviceId}")
	public AllService getServiceById(@PathVariable Long serviceId)
	{
		return allservice.getServiceById(serviceId);
	}
	
	@PutMapping("/data/{serviceId}")
	public String updateServiceById(@PathVariable Long serviceId, @RequestBody AllService service)
	{
		return allservice.updateServiceById(serviceId,service);
	}
	
	@DeleteMapping("/data/{serviceId}")
	public String deleteServiceById(@PathVariable Long serviceId)
	{
		return allservice.deleteServiceById(serviceId);
	}
	
	@GetMapping("/provider/{serviceId}")
	public Long getProviderIdByServiceId(
	        @PathVariable Long serviceId)
	{
	    
	    AllService serviceById = allservice.getServiceById(serviceId);

	    return serviceById.getProviderId();
	}
}
