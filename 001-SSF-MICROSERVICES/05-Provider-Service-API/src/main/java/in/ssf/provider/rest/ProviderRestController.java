package in.ssf.provider.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ssf.provider.model.ProviderService;
import in.ssf.provider.service.ProviderServiceService;

@RestController
@RequestMapping("/provider")
public class ProviderRestController {

	@Autowired
	private ProviderServiceService service;
	
	@PostMapping("/data")
	public String saveProviderDetails(@RequestBody ProviderService request,@RequestHeader("X-User-Id") Long userId)
	{
		request.setUserId(userId);
		return service.saveProvider(request);
	}
	
	@GetMapping("/data")
	public ProviderService getProviderDetails(@RequestHeader("X-User-Id") Long userId)
	{
		return service.getProvider(userId);	
	}
	
	@PutMapping("/data")
	public String updateProviderDetails(@RequestBody ProviderService request,
								@RequestHeader("X-User-Id") Long  userId)
	{
		return service.updateProvider(request,userId);
	}
	
	@DeleteMapping("/data")
	public String deleteProvider(@RequestHeader("X-User-Id") Long userId)
	{
		return service.deleteProvider(userId);
	}
	
	@GetMapping("/getId")
	public Long getProviderIdByUserId(@RequestHeader("X-User-Id") Long userId)
	{
		return service.getProviderId(userId);	
	}
}
