import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AddressTest {
    private static Class<?> addressClass;

    @BeforeAll
    static void findAddressClass() {
        try {
            addressClass = Class.forName("Address");
        } catch (ClassNotFoundException exception) {
            fail("Create Address.java in Assignment_06 before running these tests.",
                    exception);
        }
    }

    @Test
    @DisplayName("Address has five private String fields")
    void hasRequiredFields() throws Exception {
        assertField("street");
        assertField("houseNumber");
        assertField("postalCode");
        assertField("city");
        assertField("country");
        assertEquals(5, addressClass.getDeclaredFields().length,
                "Address should contain exactly five fields.");
    }

    @Test
    @DisplayName("the constructor sets all values")
    void constructorSetsValues() throws Exception {
        Object address = addressClass.getConstructor(
                String.class, String.class, String.class, String.class, String.class)
                .newInstance("Main Street", "42", "12345", "Berlin", "Germany");

        assertEquals("Main Street", invoke(address, "getStreet"));
        assertEquals("42", invoke(address, "getHouseNumber"));
        assertEquals("12345", invoke(address, "getPostalCode"));
        assertEquals("Berlin", invoke(address, "getCity"));
        assertEquals("Germany", invoke(address, "getCountry"));
    }

    @Test
    @DisplayName("toString returns the required address format")
    void toStringReturnsRequiredFormat() throws Exception {
        Object address = addressClass.getConstructor(
                String.class, String.class, String.class, String.class, String.class)
                .newInstance("Main Street", "42", "12345", "Berlin", "Germany");

        assertEquals(
                "Address:\nMain Street 42\n12345 Berlin\nGermany",
                invoke(address, "toString"));
    }

    private static void assertField(String name) throws Exception {
        Field field = addressClass.getDeclaredField(name);
        assertEquals(String.class, field.getType(), name + " has the wrong type.");
        assertTrue(Modifier.isPrivate(field.getModifiers()), name + " must be private.");
    }

    private static Object invoke(Object target, String methodName) throws Exception {
        return addressClass.getMethod(methodName).invoke(target);
    }
}
