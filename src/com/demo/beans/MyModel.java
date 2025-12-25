package com.demo.beans;

import java.util.Random;

public class MyModel {
	
	private int id;
	private static Random gen;
	static {
		gen=new Random();
		
	}
	
	public MyModel() {
		System.out.println("default cons mymodel");
		id=gen.nextInt();
	}
	
	public MyModel(int id) {
		System.out.println("parameterized cons mymodel");
		this.id=id;
	}
	
	public int getId() {
		return id;
	}

}
