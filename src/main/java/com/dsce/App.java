package com.dsce;

public class App {
	public static String display(int m) 
	{ 
	if(m<0 || m>100) 
	return "invalid"; 
	else if(m<40)
	 return "fail"; 
	else 
	return "pass"; 
	} 
	public static void main(String[] args)
	 { // TODO Auto-generated method stub System.out.println(display(55));
	 } 

}
