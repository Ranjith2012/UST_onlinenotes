package org.example;


public class Todoclass {

	TodoInterface todoService;

	Todoclass(TodoInterface todoService) {
		this.todoService = todoService;
	}

	public int retrieveTodosRelatedToSpring(int a ,int b) {
//		
		return todoService.retrive(a,b);
	}
	
	
}
