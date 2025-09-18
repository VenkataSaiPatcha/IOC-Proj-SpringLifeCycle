package com.sai.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@ComponentScan(basePackages = "com.sai.sbeans")
@Configuration
public class AppConfig 
{
	public AppConfig()
	{
		System.out.println("AppConfig():: 0 - param constructor");
	}

}
