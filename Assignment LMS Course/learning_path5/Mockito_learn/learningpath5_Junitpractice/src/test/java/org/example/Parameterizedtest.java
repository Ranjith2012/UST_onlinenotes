package org.example;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class Parameterizedtest {

    StringBulid  bu = new StringBulid();
    @ParameterizedTest
    @CsvSource({
            "AACD, CD",
            "ABCD, BCD",
            "ACD,CD"
    })
    public void test1(String input,String output){
        assertEquals(output,bu.build(input));
    }

}
