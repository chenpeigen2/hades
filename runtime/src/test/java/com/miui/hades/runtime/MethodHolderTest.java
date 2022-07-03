package com.miui.hades.runtime;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class MethodHolderTest {
    private RuntimeTestCase instance = new RuntimeTestCase();
    private ClassHolder type = new ClassHolder(RuntimeTestCase.class.getName());
    private MethodHolder success = new MethodHolder(type, "IIMethod", int.class);
    private MethodHolder failed = new MethodHolder(type, "IIMethodNotExits", int.class);

    @Test
    public void testGetPass() {
        Assertions.assertEquals(RuntimeTestCase.RESULT, success.invoke(instance, 1));
    }

    @Test
    public void testGetFailed() {
        Assertions.assertThrows(ReflectiveOperationError.class, () -> failed.invoke(instance, 1));
    }

    @Test
    public void testRepeatGetFailed() {
        try {
            failed.invoke(instance, 1);
        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals(
                    String.format(
                            "%s.%s(int)",
                            RuntimeTestCase.class.getName(), failed.getName()),
                    e.getCause().getMessage());
        }

        try {
            failed.invoke(instance, 1);
        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals(
                    String.format(
                            "%s(int) is not found in %s",
                            failed.getName(), RuntimeTestCase.class.getName()
                    ),
                    e.getCause().getMessage()
            );
        }
    }
}