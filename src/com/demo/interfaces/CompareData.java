package com.demo.interfaces;

@FunctionalInterface
public interface CompareData<T>{
	T findMax(T x,T y);
	
	
	  default int m1() { return 20+30; }
	  
	  public static int m2(int a,int b) { return a+b; }
	   
		/* private static void m3() { } in java 11 */
	 
}
