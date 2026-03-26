package test;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import src.Validate;

import java.io.*;
import java.nio.file.*;
import java.util.List;

public class ValidateTest {

    private static List<String> blnsLines;

    @BeforeAll
    public static void setup() throws IOException {
        // Read all lines from blns.txt into memory for abuse tests
        blnsLines = Files.readAllLines(Paths.get("blns.txt"));
    }

    @Test
    public void testZipHappy() {
        assertTrue(Validate.zip("17701"));
    }

    @Test
    public void testZipBad() {
        for (String line : blnsLines) {
            assertFalse(Validate.zip(line));
        }
    }

    @Test
    public void testMinorHappy() {
        int[] goodVals = {1, 2, 10, 11, 12};
        for (int val : goodVals) {
            assertTrue(Validate.minor(val));
        }
    }

    @Test
    public void testMinorBad() {
        for (String line : blnsLines) {
            assertFalse(Validate.minor(line));
        }
    }

    @Test
    public void testEmailHappy() {
        assertTrue(Validate.email("email@example.com"));
    }

    @Test
    public void testEmailBad() {
        for (String line : blnsLines) {
            assertFalse(Validate.email(line));
        }
    }

    @Test
    public void testLatHappy() {
        assertTrue(Validate.isLat("45.0"));
    }

    @Test
    public void testLatBad() {
        for (String line : blnsLines) {
            assertFalse(Validate.isLat(line));
        }
    }

    @Test
    public void testLngHappy() {
        assertTrue(Validate.isLng("100.0"));
    }

    @Test
    public void testLngBad() {
        for (String line : blnsLines) {
            assertFalse(Validate.isLng(line));
        }
    }

    @Test
    public void testDomainHappy() {
        assertTrue(Validate.isDomain("example.com"));
    }

    @Test
    public void testDomainBad() {
        for (String line : blnsLines) {
            assertFalse(Validate.isDomain(line));
        }
    }

    @Test
    public void testUrlHappy() {
        assertTrue(Validate.isUrl("http://example.com"));
    }

    @Test
    public void testUrlBad() {
        for (String line : blnsLines) {
            assertFalse(Validate.isUrl(line));
        }
    }

    @Test
    public void testGradeHappy() {
        assertEquals('B', Validate.grade(85));
    }

    @Test
    public void testGradeBad() {
        for (String line : blnsLines) {
            assertNull(Validate.grade(line));
        }
    }

    @Test
    public void testGoodSql() {
        assertTrue(Validate.sanitize("SELECT * FROM users"));
    }

    @Test
    public void testBadSql() {
        for (String line : blnsLines) {
            assertFalse(Validate.sanitize(line));
        }
    }

    @Test
    public void testNoSqlInjectionHappy() {
        assertTrue(Validate.noSqlInjection("hello world"));
    }

    @Test
    public void testNoSqlInjectionBad() {
        for (String line : blnsLines) {
            assertFalse(Validate.noSqlInjection(line));
        }
    }

    @Test
    public void testStripNull() {
        String[] test = {"hello\u0000world", null, "hello\u0000None\u0000world"};
        String[] expected = {"helloworld", "", "helloworld"};
        for (int i = 0; i < test.length; i++) {
            assertEquals(expected[i], Validate.stripNull(test[i]));
        }
    }

    @Test
    public void testIpHappy() {
        assertTrue(Validate.ip("168.192.1.3"));
    }

    @Test
    public void testIpBad() {
        for (String line : blnsLines) {
            assertFalse(Validate.ip(line));
        }
    }

    @Test
    public void testMacHappy() {
        assertTrue(Validate.mac("AA:BB:CC:DD:EE:FF"));
    }

    @Test
    public void testMacBad() {
        for (String line : blnsLines) {
            assertFalse(Validate.mac(line));
        }
    }

    @Test
    public void testMd5Happy() {
        assertTrue(Validate.md5("d41d8cd98f00b204e9800998ecf8427e"));
    }

    @Test
    public void testMd5Bad() {
        for (String line : blnsLines) {
            assertFalse(Validate.md5(line));
        }
    }
}