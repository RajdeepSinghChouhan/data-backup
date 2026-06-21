package com.tsc;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Service;

@Service
public class ReportService {

	public ReportService() 
	{
		System.out.println("*** ReportService :: Constructor");
	}

}
//base package ke bahar bani hai ye class toh ise configutartion me beans ki help se
//explixitly jodna badega----Component Scanning
//if we want this so we need to add @ComponentScan(basePackages = {"in.ashokit","com.tcs"})