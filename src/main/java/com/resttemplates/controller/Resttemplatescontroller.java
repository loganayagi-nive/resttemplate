package com.resttemplates.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class Resttemplatescontroller {
	@Autowired
	RestTemplate rt;
	/*@GetMapping(value="get4/{a}/{b}")
	public  String get4(@PathVariable int a,@PathVariable int b)
	{
		String url="http://localhost:8080/get4/"+a+"/"+b;
		ResponseEntity<String>x=rt.exchange(url, HttpMethod.GET,null,String.class);
		String c=x.getBody();
		return c;
	}*/
	@GetMapping(value="get4/{a}/{b}")
	public  List<Integer> get4(@PathVariable int a,@PathVariable int b)
	{
		String url="http://localhost:8080/get4/"+a+"/"+b;
		ResponseEntity<List<Integer>>x=rt.exchange(url, HttpMethod.GET,null,new ParameterizedTypeReference <List<Integer>>() {});
		List<Integer> c=x.getBody();
		return c;
	}

	
	@GetMapping(value="getData1")
	public List<PojoEmployee> getData1()
	{
		String url= "http://localhost:8080/getData1";
		ResponseEntity<List<PojoEmployee>>x=rt.exchange(url, HttpMethod.GET,null,new ParameterizedTypeReference <List<PojoEmployee>>() {});
		List<PojoEmployee> a=x.getBody();
		return a;
	}
}
