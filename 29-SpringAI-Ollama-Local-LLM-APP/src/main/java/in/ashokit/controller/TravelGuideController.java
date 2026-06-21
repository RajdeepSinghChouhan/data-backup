package in.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokit.service.AskAnythingService;

@Controller
public class TravelGuideController {

	@Autowired
	private AskAnythingService openAiService;

	@GetMapping("/showTravelGuide")
	public String showTravelGuide() {
		return "travelGuide";
	}
	
	@PostMapping("/showTravelGuide")
	public String handleTravelGuaidance(@RequestParam String place, 
										@RequestParam String month, 
										@RequestParam String language, 
										@RequestParam String budget,
										Model model) {
		
		String travelGuidance = openAiService.getTravelGuidance(place, month, language, budget);
		
		model.addAttribute("response", travelGuidance);
		model.addAttribute("place", place);
		
		return "travelGuide";
	}
}