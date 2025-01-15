package com.jlox;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

@Disabled
public class LoxTest {
    private String captureOutput(Runnable runnable) throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        runnable.run();

        System.setOut(originalOut);
        return outputStream.toString();
    }

    @Test
    public void testNoArgs() throws IOException {
        String output = captureOutput(() -> {
            try {
                Lox.main(new String[] {});
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        assertTrue(output.isEmpty(), "No output expected with no arguments");
    }

    @Test
    public void testOneArg() throws IOException {
        String output = captureOutput(() -> {
            try {
                Lox.main(new String[] { "script.lox" });
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        assertTrue(output.contains("script.lox"), "Output should contain the script name.");
    }

    @Test
    public void testMoreThanOneArg() throws IOException {
        String output = captureOutput(() -> {
            try {
                Lox.main(new String[] { "script.lox", "extraArg" });
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        assertTrue(output.contains("Usage: jlox [script]"));
    }
}
