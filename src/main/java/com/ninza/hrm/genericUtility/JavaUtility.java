package com.ninza.hrm.genericUtility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;


public class JavaUtility {
	
	public int getRandomNum() {
		return new Random().nextInt(5655);
	}
	
	public String getSystemDateYYYYDDMM() {  // HH - 24 hrs, hh:- 12 hrs // MM- months, mm-mins, 
		String date= LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy_HH:mm:ss"));
		return date;
	}
	
	public String getRequiredDate( int days) {
		LocalDateTime futureDate = LocalDateTime.now().plusDays(days);
		String requiredDate = futureDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy_HH:mm:ss"));
		return requiredDate;
	}
	
	
}

