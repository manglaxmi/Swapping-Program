package com;

public class ReturnObject {
	
	int id;
	
	String name;
	
	long contactno;
	
	public ReturnObject Student() {
		
		ReturnObject ro=new ReturnObject();
		ro.id=1001;
		ro.name="Roshni";
		ro.contactno=965485254;
		
		return ro;
		
	}

	public static void main(String[] args) {
		
		ReturnObject ro=new ReturnObject();
		ReturnObject RT=ro.Student();
		System.out.println(RT.id+ " " + RT.name + " " + RT.contactno );
	}
}
