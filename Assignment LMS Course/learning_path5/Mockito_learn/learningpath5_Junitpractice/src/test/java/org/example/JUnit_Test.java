package org.example;

import org.junit.jupiter.api.*;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
class JUnit_Test {

    //Assert Equals

    StringBulid  bu = new StringBulid();

    @Test
    public void CheckStrigBulider_valuepasses() {
        assertEquals("CD",bu.build("AACD"));
        System.out.println("Test1 Run Success");
    }

    @Test
    public void CheckStringbuiler_NullString(){
        assertEquals("",bu.build(""));
        System.out.println("Test2 Run Success");
    }

    @Test
    public void Checkstringbuild_samevalue(){
        assertEquals("CC",bu.build("CC"));
        System.out.println("Test3 Run Success");
    }

    @Test
    public void Checkstringbuild_samevalue_with_condition(){
        assertEquals("",bu.build("AA"));
        System.out.println("Test4 Run Success");
    }



    // Asset True and false



    @Test
    public void checkstring_equals(){
        assertTrue(bu.stringequals("AAA"));
        System.out.println("Test5 Run Success");
    }



    // BeforeEach and AfterEach, BeforeAll and AfterAll



//    @BeforeEach
//    public void before(){
//        System.out.println("Before Run Every Test");
//    }
//
//    @AfterEach
//    public void After(){
//        System.out.println("After Run Every Test");
//    }
//
//    @BeforeAll
//    public static void beforealltest(){
//        System.out.println("Before Run all Tests");
//    }
//
//    @AfterAll
//    public static void afteralltest(){
//        System.out.println("After Run All Tests");
//    }
//
//    @Test
//    public void test1(){
//        System.out.println("Test1 executed");
//    }
//
//    @Test
//    public void test2(){
//        System.out.println("Test2 Executed");
//    }


    // Test Exception

    @Test
    public void test11(){
        int[] arr = null;
        try{
            Arrays.sort(arr);
        } catch (NullPointerException e) {
            System.out.println(e);
        }
    }
    //Another method
    @Test
    public void test22(){
        int[] arr = null;
        assertThrows(NullPointerException.class,() -> {Arrays.sort(arr);});
    }

    // Arrays with Test, equals Sort

    @Test
    public void arraytest(){
        int[] original = {1,9,2,6,3};
        int [] excpected = {1,2,3,6,9};
        Arrays.sort(original);
        assertArrayEquals(excpected,original);
        System.out.println("Test Executed");
    }
}