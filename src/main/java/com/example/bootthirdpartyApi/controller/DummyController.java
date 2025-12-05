package com.example.bootthirdpartyApi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.example.bootthirdpartyApi.model.Dummy;
import com.example.bootthirdpartyApi.service.DummyService;

@RestController
public class DummyController {
	
	@Autowired
	DummyService dummyService;
	
	@PostMapping("/insert")
	public String abc() {
		RestTemplate restTemplate=new RestTemplate();
		Dummy[] d=restTemplate.getForObject("https://jsonplaceholder.typicode.com/users", Dummy[].class);
		
		dummyService.inserData(d);
		return "data inserted";
	}
	
	// ✅ NEW fetch API
		@GetMapping("/fetch")
		public Dummy[] fetchData() {
			RestTemplate restTemplate = new RestTemplate();
			Dummy[] d = restTemplate.getForObject("https://jsonplaceholder.typicode.com/users", Dummy[].class);
			return d;  // returning fetched JSON data
		}
	

}
