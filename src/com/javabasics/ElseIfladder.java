package com.javabasics;

public class ElseIfladder {

	public static void main(String[] args) {
		
		int age = 1;
		if(age <= 22 && age <= 32) {
			System.out.println("eligible for marriage");
		}else if(age < 22) {
			System.out.println("have some patience come when u reach 22");

		}else {
			System.out.println("you have a lot of patience");
		}
		int range = 30;
        if(range >= 22 && range <= 32) {
      	  System.out.println("in range");
        }else if(range < 22) {
      	  System.out.println("below in range");
        }else{
        	  System.out.println("not in range");
        }
        int choice=3;
        switch(choice){
        case 01:System.out.println("idli");
        break;
        case 02:System.out.println("wada");
        break;
        case 03:System.out.println("poori");
        break;
        default:System.out.println("upma");

	}

}
