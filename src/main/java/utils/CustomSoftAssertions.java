package utils;

import org.testng.asserts.SoftAssert;

public class CustomSoftAssertions extends SoftAssert {

    public static CustomSoftAssertions customSoftAssertions = new CustomSoftAssertions();

    public static void customAssertAll() {
        try {
            customSoftAssertions.assertAll();
        } catch (AssertionError e) {
            throw e;
        }
    }
}
