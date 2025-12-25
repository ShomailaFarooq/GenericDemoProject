package com.demo.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

import com.demo.interfaces.CompareData;
import com.demo.interfaces.ProductStreamClass;


public class TestInterface{
	
	/*
	 * public static void m2(Float f, Float y) {
	 * 
	 * }
	 */
/*	public static void m2(Integer f, Integer y) {
		System.out.println("in m2");
		
	}*/
	
	public static void main(String[] args) {
		CompareData<Integer> c=(a,b) -> {return (a>b? a:b);};
		System.out.println("Maximum number: "+c.findMax(45,30));
		CompareData<String> s=(a,b) -> {return (a.length()>b.length()? a:b);};
		System.out.println("Maximum number: "+s.findMax("Hello","welcome"));		
		
	    
	   // Product<String,String> ob=new Product<>(); bounded error
	      ProductStreamClass<Integer,String> ob=new ProductStreamClass<>();
	      //Customer<Integer,String,SalariedEmp> c1=new Customer<>();
	      Integer ob1=20;
	      Integer ob2=30;
	    //  m2(ob1,ob2); //error
	      //  m2(ob1,ob2);
	      
	    //  Map map=new HashMap<String,Integer>(); //correct
	     // Map<> map=new HashMap<String,Integer>(); //incorrect syntax
	    //  Map<String,Number> map=new HashMap<String,Integer>(); //incorrect number n integer
	    //  Map<Object,Object> map=new HashMap<String,Integer>();//incorrect
	     // List<Integer> list1=Arrays.asList(10,12,13,14,10,5);
	      List<Integer> list1=new ArrayList<>(); //empty
	      Optional<Integer> op1= list1.stream().min(Integer::compare);
			/*
			 * if(op1.isPresent()) System.out.println(op1.get()); else
			 * System.out.println(1);
			 */
	     System.out.println(op1.orElse(1));
	     
	    System.out.println( Stream.of("a","b","c").min(String::compareTo)); //print optional a
	     Consumer<Integer> c11=(x)->{x=x*12;System.out.println(x);};
	     list1.stream().forEach(c11);
	     c11.accept(ob2);
	     
} 
	
}

	