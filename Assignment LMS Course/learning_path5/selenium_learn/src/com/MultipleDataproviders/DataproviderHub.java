package com.MultipleDataproviders;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataproviderHub {
	
	@DataProvider(name = "EnterLogin")
	public String[] data(){
		return new String[]{"User1","123"};
	}
	
	@DataProvider(name = "Add member")
	public String[] data1(){
		return new String[] {"User1"};
	}
	
	@DataProvider(name = "search member")
	public String[] data3(){
		return new String[] {"User1"};
	}
	

}
