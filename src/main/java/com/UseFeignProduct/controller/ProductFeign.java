package com.UseFeignProduct.controller;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="product",url="http://localhost:8082")
public interface ProductFeign {
	@GetMapping (value="getData")
	public List<PojoProduct> getData();

}
