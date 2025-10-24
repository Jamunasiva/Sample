package com.omrbranch;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;

public class Day7_parameter {

	public void m1(int a) {

	}
	public void m2(int a, int b) {
		
	}
	
	public void m3(ArrayList<String>emp) {
	
	}
	
	public void m4(Map<String,String>map){
		
}

	public static void main(String[] args) {
		Day7_parameter a=new Day7_parameter();
		a.m1(10);
				
		a.m2(10, 20);
		System.out.println("Done..........");
		
		
	//	System.out.println(m2);
		
		ArrayList<String> emp=new ArrayList<String>();
		emp.add("Jamuna");
		emp.add("jamuna@gmail.com");
		emp.add("Java");
		a.m3(emp);
		System.out.println(emp);
		
		
		
		Map<String, String> e= new LinkedHashMap<String, String>();
		e.put("Name", "Jamuna");
		e.put("emial", "Jamuna@gmail.com");
		e.put("Course", "Java Parameter");
		System.out.println(e);
		
		
	}
	}

