package utils;

import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class Assertions extends SoftAssert {

    private Assertions() {
    }

    public static Assertions assertions = new Assertions();


    public static <T> void validateEquals(T actual, T expected, String errorMessage) {
        Assert.assertEquals(actual, expected, errorMessage);
    }

    public static <T> void validateEquals(T actual, T expected) {
        Assert.assertEquals(actual, expected);
    }

    public static <T> void validateNotEquals(T actual, T expected, String errorMessage) {
        Assert.assertNotEquals(actual, expected, errorMessage);
    }

    public static <T> void validateNotEquals(T actual, T expected) {
        Assert.assertNotEquals(actual, expected);
    }

    public static void validateTrue(boolean condition, String errorMessage) {
        Assert.assertTrue(condition, errorMessage);
    }

    public static void validateTrue(boolean condition) {
        Assert.assertTrue(condition);
    }

    public static void validateFalse(boolean condition, String errorMessage) {
        Assert.assertFalse(condition, errorMessage);
    }

    public static void validateFalse(boolean condition) {
        Assert.assertFalse(condition);
    }

    //Soft Assertions
    public static void customSoftAssertAll() {
        try {
            assertions.assertAll();
        } catch (AssertionError e) {
            throw e;
        }

    }
}
