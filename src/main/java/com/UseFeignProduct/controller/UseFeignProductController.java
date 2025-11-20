package com.UseFeignProduct.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UseFeignProductController {
	@Autowired
	ProductFeign pf;
	@Autowired 
	GetFeign gf;
	@GetMapping (value="getAllDetails")
	public List<PojoProduct> getAllDetails()
	{
		List<PojoProduct> a=pf.getData();
		a.forEach(x->{
			int c=gf.gethsncode(x.getHsncode());
			x.setPrice(x.getPrice()+x.getPrice()*c/100);
		});
		return a;
	}

}
