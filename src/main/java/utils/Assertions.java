package utils;

import org.testng.Assert;

public class Assertions {

    private Assertions() {
    }

    public static <T> void assertEquals(T actual, T expected, String errorMessage) {
        Assert.assertEquals(actual, expected, errorMessage);
    }

    public static <T> void assertEquals(T actual, T expected) {
        Assert.assertEquals(actual, expected);
    }

    public static <T> void assertNotEquals(T actual, T expected, String errorMessage) {
        Assert.assertNotEquals(actual, expected, errorMessage);
    }

    public static <T> void assertNotEquals(T actual, T expected) {
        Assert.assertNotEquals(actual, expected);
    }

    public static void assertTrue(boolean condition, String errorMessage) {
        Assert.assertTrue(condition, errorMessage);
    }

    public static void assertTrue(boolean condition) {
        Assert.assertTrue(condition);
    }

    public static void assertFalse(boolean condition, String errorMessage) {
        Assert.assertFalse(condition, errorMessage);
    }

    public static void assertFalse(boolean condition) {
        Assert.assertFalse(condition);
    }
}
