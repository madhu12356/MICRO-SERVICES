package com.ourfoods;

import org.springframework.stereotype.Component;

@Component
public class Calculator {
	
	public int add(int a,int b) {
		int res = a+b;
		return res;
	}
	public int sub(int a,int b) {
		int res = a-b;
		return res;
	}
	public int mul(int a,int b) {
		int res = a*b;
		return res;
	}
	public int div(int a,int b) {
		int res = a/b;
		return res;
	}

}
