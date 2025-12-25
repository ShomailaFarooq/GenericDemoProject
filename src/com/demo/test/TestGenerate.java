package com.demo.test;

import java.util.Random;
import java.util.stream.Stream;

public class TestGenerate {

	public static void main(String[] args) {
		//executes function infinite amount of time
		//limit is to bound it
		//generates random numbers
		Stream.generate(new Random()::nextInt)
		.limit(5).forEach(System.out::println);

	}

}
