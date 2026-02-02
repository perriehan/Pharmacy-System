package com.mycompany.mavenproject3;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

public class PharmacyManagerTest {
    
    public PharmacyManagerTest() {
    }

    @Test
    public void testMainOutput() {
        // Capture output
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
        // Run main
        PharmacyManager.main(new String[]{});
        // Restore original System.out
        System.setOut(originalOut);
        String output = outputStream.toString();
        // Check expected values in output
        assertTrue(output.contains("Medicine Information"));
        assertTrue(output.contains("Paracetamol"));
        assertTrue(output.contains("Supplement Information"));
        assertTrue(output.contains("Multivitamins"));
        assertTrue(output.contains("Medical Device Information"));
        assertTrue(output.contains("Blood Pressure Monitor"));
        assertTrue(output.contains("Personal Care Item Information"));
        assertTrue(output.contains("Facial Cleanser"));
    }
}
