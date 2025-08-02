package org.example;


import static org.hamcrest.Matchers.hasItems;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

class HamcrestTest {

	@Test
	public void hamestertest() {
		List<Integer> l= Arrays.asList(90,80,10,40);
		assertThat(l,hasSize(4));
		assertThat(l,hasItems(80,10));
		//number is grater
		assertThat(l,everyItem(greaterThan(5)));
   }
	
	@Test
	public void hamestertest1() {
		//String 
		assertThat("",isEmptyString());
		assertThat(null,isEmptyOrNullString());
   }
	
}
