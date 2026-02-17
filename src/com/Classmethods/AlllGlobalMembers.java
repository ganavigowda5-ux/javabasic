package com.Classmethods;

public final class AlllGlobalMembers {

	static int value = 3;
	int num = 45;// global variable

	void run() {
		System.out.println("non static run methods");
	}

	static void execute() {
		System.out.println("static execute method");

	}

	public static void main(String[] args) {
		int num = 3;// local variaqble
		System.out.println("local value n=" + num);
		System.out.println("=====================");
		System.out.println("global static value:value=" +AlllGlobalMembers.value);
		execute();
		System.out.println("=============================");
		// object creation
		AlllGlobalMembers object = new AlllGlobalMembers();
		object.run();
		System.out.println("non static num=" + object.num);
	}

}
