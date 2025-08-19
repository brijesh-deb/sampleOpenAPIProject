package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.service.patientService;

@Controller
@RequestMapping("/patient")
public class patientController
{	
    private patientService myPatient = new patientService();
    
    @RequestMapping(path = "/add", method = RequestMethod.POST)
	@ResponseBody
	public String addPatient(String name, String address)
	{
		System.out.println("Inside patientController.addPatient");
		myPatient.addPatient(name, address);
		return "patient added";
	}
	
    @RequestMapping(path = "/delete", method = RequestMethod.DELETE)
	@ResponseBody
	public String deletePatient(String name)
	{
		System.out.println("Inside patientController.deletePatient");
		myPatient.deletePatient(name);
		return "patient deleted";
	}

    @RequestMapping(path = "/get", method = RequestMethod.GET)
	@ResponseBody
	public String getPatient(String name)
	{
		System.out.println("Inside patientController.getPatient");
		myPatient.getPatient(name);
		return "return patient";
	}
}