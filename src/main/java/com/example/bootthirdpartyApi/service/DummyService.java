package com.example.bootthirdpartyApi.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bootthirdpartyApi.model.Dummy;
import com.example.bootthirdpartyApi.repositary.DummyRepositary;

@Service
public class DummyService {
	
	@Autowired
	DummyRepositary dummyRepositary;
	
	public void inserData(Dummy[] d) {
		List<Dummy> list=new ArrayList<Dummy>();
		for(Dummy v:d) {
			Dummy dummy=new Dummy();
			dummy.setId(v.getId());
			dummy.setName(v.getName());
			dummy.setEmail(v.getEmail());
			list.add(dummy);
			
		}
		
		dummyRepositary.saveAll(list);
		
	}

}
