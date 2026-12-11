package gwt.xml.test.client;

import static gwt.xml.client.AssertionsC.assertEquals;

import gwt.xml.shared.ICommon;

public class CommonTestC implements ICommon {
    private static final CommonTestC instance = new CommonTestC();

    private CommonTestC() {}

    public static CommonTestC getInstance() {
        return instance;
    }

    public void testAfterAndBefore() {
        String source = "com.datalint.core";

        assertEquals("datalint.core", after(source, '.'));
        assertEquals(source, after(source, ' '));

        assertEquals("core", afterLast(source, '.'));
        assertEquals(source, afterLast(source, ' '));

        assertEquals("com", before(source, '.'));
        assertEquals(source, before(source, ' '));

        assertEquals("com.datalint", beforeLast(source, '.'));
        assertEquals(source, beforeLast(source, ' '));
    }
}
