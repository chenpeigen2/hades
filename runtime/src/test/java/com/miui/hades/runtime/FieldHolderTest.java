package com.miui.hades.runtime;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FieldHolderTest {
    private int value = 123;
    private int value2 = 1234;
    private RuntimeTestCase instance = new RuntimeTestCase(value);
    private ClassHolder type = new ClassHolder(RuntimeTestCase.class.getName());
    private FieldHolder success = new FieldHolder(type, "value", int.class);
    private FieldHolder nameNotFound = new FieldHolder(type, "intValue", int.class);
    private FieldHolder typeMismatch = new FieldHolder(type, "value", float.class);

    @Test
    public void testGetPass() {
        Assertions.assertEquals(value, success.get(instance));
        success.set(instance, value2);
        Assertions.assertEquals(value2, instance.getValue());
    }

    @Test
    public void testNameNotFound() {
        Assertions.assertThrows(ReflectiveOperationError.class, () -> nameNotFound.get(instance));
    }

    @Test
    public void testNameNotFoundMessage() {
        try {
            nameNotFound.get(instance);
        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals("intValue", e.getCause().getMessage());
        }
    }

    @Test
    public void testRepeatNameNotFound() {
        try {
            nameNotFound.get(instance);
        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals("intValue", e.getCause().getMessage());
        }

        try {
            nameNotFound.get(instance);

        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals(
                    nameNotFound.getName() + "(int) is not found in " + RuntimeTestCase.class.getName(),
                    e.getCause().getMessage()
            );
        }
    }

    @Test
    public void testTypeMismatch() {
        Assertions.assertThrows(ReflectiveOperationError.class, () -> typeMismatch.get(instance));
    }

    @Test
    public void testTypeMismatchMessage() {
        try {
            typeMismatch.get(instance);
        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals(
                    String.format(
                            "%s(float) is not found in %s; do you mean %s(int)?",
                            typeMismatch.getName(), RuntimeTestCase.class.getName(), typeMismatch.getName()),
                    e.getCause().getMessage());
        }
    }

    @Test
    public void testRepeatTypeMismatch() {
        Assertions.assertThrows(ReflectiveOperationError.class, () -> typeMismatch.get(instance));

        try {
            typeMismatch.get(instance);
        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals(
                    String.format(
                            "%s(float) is not found in %s",
                            typeMismatch.getName(), RuntimeTestCase.class.getName()
                    ),
                    e.getCause().getMessage()
            );
        }
    }
}