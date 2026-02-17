package com.Classmethods;

public class Communication {

	public static void main(String[] args) {
		Communication.call("ganavi", "kohli");
		Communication.call("madhu", "paandu");

	}

	private static void call(String heroine, String hero) {
		System.out.println("heroine " + heroine + " is continously talking on mobile with" + hero);

	}

}
