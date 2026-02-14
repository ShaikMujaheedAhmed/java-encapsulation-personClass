package com.codegnan.mujaheed.encapsulation.person;

public class PersonClass {
	private String name;
	private int age;
	private String eMail;
	
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public String getEMail() {
		return eMail;
	}
	
	public void setName(String name) {
		for(int i = 0; i<name.length();i++) {
			char ch =name.charAt(i);
			if(ch == -1) {
				System.out.print("The name cannot be empty");	
			}
			else {
				this.name = name;
			}
		}
		
	}
	/*boolean op = true;
	while(op=true) {
		
	}*/
	public void setAge(int age) {
		
		if(age<0 || age>120) {
			System.out.println("Enter the valid Age !!");
		}
		else {
			this.age = age;
		}
	}

	public void setEMail(String eMail) {
		   boolean found=false;
		for(int j = 0; j<eMail.length();j++) {
			char ch = eMail.charAt(j);
			if(ch == '@') {
				found=true;
				break;
			}
		}if(found) {
			this.eMail=eMail;
		}
			else {
				System.out.println("Enter valid eMail Address !! ");
			
			}
		}
	
	public void details(String name ,int age , String eMail) {
		this.name = name;
		this.age = age;
		this.eMail = eMail;
		
		System.out.println("1st person Name is "+name);
		System.out.println(name+"'s Age is "+age);
		System.out.println(name+"'s E-mail Address is "+eMail);
		
		
	}
	}
	

