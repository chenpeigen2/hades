package com.miui.hades.runtime;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ConstructorHolderTest {
    private ClassHolder type = new ClassHolder(RuntimeTestCase.class.getName());
    private ConstructorHolder success = new ConstructorHolder(type, int.class);
    private ConstructorHolder failed = new ConstructorHolder(type, float.class);

    @Test
    public void testGetPass() {
        Assertions.assertEquals(new RuntimeTestCase(0), success.newInstance(0));
    }

    @Test
    public void testGetFailed() {
        Assertions.assertThrows(ReflectiveOperationError.class, () -> failed.newInstance(1f));
    }

    @Test
    public void testRepeatGetFailed() {
        try {
            failed.newInstance(1f);
        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals(RuntimeTestCase.class.getName() + ".<init>(float)", e.getCause().getMessage());
        }

        try {
            failed.newInstance(1f);
        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals(
                    "constructor(float) is not found in " + RuntimeTestCase.class.getName(),
                    e.getCause().getMessage()
            );
        }
    }
}
