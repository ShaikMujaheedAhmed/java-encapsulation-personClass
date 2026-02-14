package com.codegnan.mujaheed.encapsulation.person;


import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		PersonClass person1 = new PersonClass();
		System.out.print("Enter The 1st Person Name : ");
		String name = sc.nextLine();
		
		person1.setName(name);
		System.out.print(" Enter age  : ");
		int age = sc.nextInt();
		person1.setAge(age);
		
		
		System.out.print("Enter eMail Address  : ");
		sc.nextLine();
		String eMail = sc.nextLine();
		person1.setEMail(eMail);
		
		
		person1.details(name, age, eMail);
		
		
	}

}