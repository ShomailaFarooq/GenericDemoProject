package com.demo.test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TestDateData {

	public static void main(String[] args) {
        //Date d=new Date(); 
		/*
		 * LocalDate ldt=LocalDate.now(); //for factory pattern todays date LocalDate
		 * ldt1=LocalDate.of(2012,11,22); //generate custom date LocalDate
		 * ldt2=LocalDate.parse("2013-11-22"); LocalDate
		 * ldt3=LocalDate.parse("2013-11-22",DateTimeFormatter.ISO_DATE); //std format
		 * LocalDate
		 * ldt4=LocalDate.parse("2013-11-22",DateTimeFormatter.ISO_LOCAL_DATE_TIME);
		 */
		DateTimeFormatter df1=DateTimeFormatter.ofPattern("dd MM y");
		DateTimeFormatter df=DateTimeFormatter.ofPattern("'on' dd MM y");
		LocalDate ld=LocalDate.parse("on 09 05 2021",df);
		System.out.println("localdate "+ld);
	//	DateTimeFormatter dfh=DateTimeFormatter.ofPattern("'H' h dd MM y");

	}

}
