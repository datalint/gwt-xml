package gwt.xml;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.function.Supplier;
import org.w3c.dom.Node;

public interface IDomTest {
    default void assertTrueIsEqualNode(Node expected, Node actual) {
        assertTrue(expected.isEqualNode(actual), messageSupplier(expected, actual));
    }

    default void assertFalseIsEqualNode(Node expected, Node actual) {
        assertFalse(expected.isEqualNode(actual), messageSupplier(expected, actual));
    }

    default Supplier<String> messageSupplier(Node expected, Node actual) {
        return () -> "\nexpected " + expected + "\nbut was " + actual;
    }
}
