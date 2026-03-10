package com.example;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.Test;
;

public class AmazonTest {
    Amazon a = new Amazon();

    @Test
    public void testValidateMessageLength(){
        String expected = "Invalid email address";
        String actual = a.validateMessageLength("amritraj");
        assertEquals(expected, actual);

    }
}
