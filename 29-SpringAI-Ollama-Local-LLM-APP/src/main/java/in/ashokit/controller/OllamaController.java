package in.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokit.service.AskAnythingService;

@Controller
public class OllamaController {

	@Autowired
	private AskAnythingService openAiService;
	
	@GetMapping("/")
	public String index()
	{
		return "index";
	}
	
	@PostMapping("/askAnything")
	public String handleAskAnything(@RequestParam String question , Model model)
	{
		String answer = openAiService.askAnything(question);
		model.addAttribute("answer",answer);
		model.addAttribute("question",question);
		return "index";
	}
}
