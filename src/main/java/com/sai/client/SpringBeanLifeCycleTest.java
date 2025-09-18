package com.sai.client;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sai.config.AppConfig;
import com.sai.sbeans.CheckingVotingEligiblity;

public class SpringBeanLifeCycleTest 
{
	public static void main(String[] args) 
	{
		// creation of Ioc container
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		// get the target spring bean id to create target spring bean object reference
		CheckingVotingEligiblity eligibility=ctx.getBean("vote",CheckingVotingEligiblity.class);
		try
		{
			String result  = eligibility.checkEligibility();
			System.out.println(result);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		ctx.close();
	
	
	}

}
