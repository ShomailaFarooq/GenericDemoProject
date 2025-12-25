package com.demo.test;

import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.stream.Stream;

public class TestClass {

	public static void main(String[] args) {
		
		Collection<Integer> source=Arrays.asList(3,1,2,4,5,6);
		Collection<Integer> source1=Arrays.asList(); //empty list
		Stream<Integer> s4=source.stream();
		int result1=s4.reduce(1,(a,b)->a*b);
		System.out.println("non empty list" + result1);
		/*
		 * Stream<Integer> s5=source.stream(); Optional<Integer>
		 * res=s5.reduce((a,b)->a*b); System.out.println(res.get());
		 */
		Stream<Integer> s5=source1.stream(); 
		Optional<Integer> res=s5.reduce((a,b)->a*b); 
		System.out.println("empty list" + res.orElse(100)); //in case of empty list
		
		Stream<String> ss1=Stream.of("xxx","abc");
		Optional<String> result12=ss1.reduce((a,b)->a+b); //concatenates string
		//String result12=ss1.reduce("aaa",(a,b)->a+b);
		//System.out.println(result12);
		System.out.println(result12.get()); //with optional
	}

}
