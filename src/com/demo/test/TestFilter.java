package com.demo.test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;


public class TestFilter {

	public static void main(String[] args) {
	    List<Integer> lst=new ArrayList<>();
	    for(int i=1;i<20;i++) {
	    	lst.add(i);
	    }
	    Stream<Integer> si=lst.stream();
	   // List<Integer> s2=si.map(s->s*s).collect(Collectors.toList());
	  //  si=lst.stream();
		si.filter(s->{System.out.println("in filter"); return s%2==0;}).findAny();

	}

}
