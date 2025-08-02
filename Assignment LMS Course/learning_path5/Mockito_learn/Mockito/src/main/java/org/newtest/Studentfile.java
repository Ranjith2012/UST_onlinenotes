package org.newtest;

public class Studentfile {
	
	private studentInterface service;
	
	Studentfile(studentInterface service){
		this.service =service;
	}
	
	public String name_ret(String name) {
		return service.name_interface(name);
	}
}
