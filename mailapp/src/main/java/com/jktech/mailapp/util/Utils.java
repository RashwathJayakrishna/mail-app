package com.jktech.mailapp.util;

import org.springframework.stereotype.Component;

@Component
public class Utils {

	public String maskPassword(String password) {
	    if (password == null || password.length() <= 10) {
	        return "********";
	    }
	    return "************" + password.substring(8);
	}
}
