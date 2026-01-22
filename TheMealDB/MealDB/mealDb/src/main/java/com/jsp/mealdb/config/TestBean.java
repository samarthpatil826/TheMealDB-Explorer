package com.jsp.mealdb.config;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component 
public class TestBean {

	 public TestBean(RestTemplate rt) {
	        System.out.println("✅ RestTemplate bean loaded: " + rt);
	    }
}
