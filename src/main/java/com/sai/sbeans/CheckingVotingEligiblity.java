package com.sai.sbeans;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("vote")
@PropertySource("com/sai/commons/info.properties") // mapping with properties file
public class CheckingVotingEligiblity
{
	@Value("${voter.id}") // place holder
	private Integer voterId;
	@Value("${voter.name}")
	private String voterName;
	@Value("${voter.age}")
	private Integer voterAge;
	
	private Date verifiedOn;
	
	public CheckingVotingEligiblity()
	{
		System.out.println("CheckingVotingEligiblity :: 0 - param constructor");
	}
	
	@PostConstruct // init life cycle method
	public void MyInIt()
	{
		System.out.println("CheckingVotingEligiblity.MyInIt()");
		verifiedOn = new Date();
		if(voterName == null || voterAge<=0)
			throw new IllegalArgumentException("Invalid name and age enter correct details");
			
	}
	public String checkEligibility()
	{
		if(voterAge>=18)
			return voterName+" you're age is :" +voterAge+" so, you are eligible to vote";
		else
			return voterName+" your age is :"+voterAge+" so, you are not eligible to vote";
	}
	
	@PreDestroy
	public void myDestory()
	{
		System.out.println("CheckingVotingEligiblity.myDestory()");
		voterId = null;
		voterName = null;
		voterAge = null;
		verifiedOn = null;
		
	}
}
