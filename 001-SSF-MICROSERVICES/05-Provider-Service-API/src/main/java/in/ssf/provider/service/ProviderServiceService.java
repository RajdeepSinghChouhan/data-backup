package in.ssf.provider.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ssf.provider.model.ProviderService;
import in.ssf.provider.repo.ProviderServiceRepo;

@Service
public class ProviderServiceService {
	
	@Autowired
	public ProviderServiceRepo providerRepo;

	//register Provider
	public String saveProvider(ProviderService dto)
	{
		providerRepo.save(dto);
		return "Provider saved";
	}
	
	//Send Provider Data
	public ProviderService getProvider(Long userId)
	{
		ProviderService provider = providerRepo.findByUserId(userId)
									.orElseThrow(
											()->
											new RuntimeException("Provider Not Found By Username")
											);
		return provider;
	}
	
	//Update Provider
	public String updateProvider(ProviderService dto,Long userId)
	{
		
		ProviderService provider = providerRepo.findByUserId(userId)
				.orElseThrow(
						()->
						new RuntimeException("Provider Not Found By Username")
						);
		if(dto.getBusinessName()!=null)
			provider.setBusinessName(dto.getBusinessName());
		if(dto.getDescription()!=null)
			provider.setDescription(dto.getDescription());
		if(dto.getExperience()!=null)
			provider.setExperience(dto.getExperience());
		if(dto.getRating()!=null)
			provider.setRating(dto.getRating());
		
		providerRepo.save(provider);
		return "Provider updated";
	}
	
	//delete Provider
	public String deleteProvider(Long userId)
	{
		ProviderService provider = providerRepo.findByUserId(userId)
				.orElseThrow(
						()->
						new RuntimeException("Provider Not Found By Username")
						);
		providerRepo.delete(provider);
		return "Provider Deleted";
	}
	
	//Send Provider Data
		public Long getProviderId(Long userId)
		{
			ProviderService provider = providerRepo.findByUserId(userId)
										.orElseThrow(
												()->
												new RuntimeException("Provider Not Found By Username")
												);
			return provider.getId();
		}
}
