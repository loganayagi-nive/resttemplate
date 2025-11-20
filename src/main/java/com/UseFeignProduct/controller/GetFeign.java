package com.UseFeignProduct.controller;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="gst",url="http://localhost:8086")

public interface GetFeign {
	@GetMapping (value="getTax/{a}")
	public Integer gethsncode(@PathVariable int a);

}
