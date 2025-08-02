package Assessment;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class Testclass {
	
	@Test
	public void test1() {
		System.out.println("test1 run");
	}
	
	@Test
	public void test2() {
		String s = "Ranjith";
		assertEquals("Ranjith", s);
	}
	
	@Test
	public void test3() {
		System.out.println("test3 run");
	}

}
