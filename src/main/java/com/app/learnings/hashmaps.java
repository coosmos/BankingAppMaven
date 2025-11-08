package com.app.learnings;

import java.util.HashMap;
import java.util.HashSet;

class dataClass{
	public String name;
	public int id;
	dataClass(String name,int id){
		this.name=name;
		this.id=id;
		
	}
	
}
public class hashmaps {

	public static void main(String[] args) {
	dataClass acc1 =new dataClass("ashutosh",12);
	dataClass acc2 =new dataClass("ashutosh",12);	
	HashSet<dataClass>set1= new HashSet<>();
	set1.add(acc1);
	set1.add(acc2);
	System.out.println(set1.size());
	
	}
	
}
