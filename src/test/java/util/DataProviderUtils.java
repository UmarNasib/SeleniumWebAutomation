package util;

import org.testng.annotations.DataProvider;
import java.lang.reflect.Method;

/**
 * @author Abdullah Umar Nasib
 * @since 12/02/2026
 */
public final class DataProviderUtils {
    private DataProviderUtils() {}

    @DataProvider(name = "getData")
    public static Object[][] getData(Method method) {
        // This is a placeholder logic for a generic data provider
        // In a real scenario, you'd map the method name to a CSV file
        return new Object[][]{};
    }
}