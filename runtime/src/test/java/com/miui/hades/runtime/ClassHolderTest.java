package com.miui.hades.runtime;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ClassHolderTest {
    private ClassHolder success = new ClassHolder(RuntimeTestCase.class.getName());
    private ClassHolder failed = new ClassHolder(RuntimeTestCase.class.getName() + "NotExists");

    @Test
    public void testGetPass() {
        Assertions.assertEquals(RuntimeTestCase.class, success.get());
    }

    @Test
    public void testGetFailed() {
        Assertions.assertThrows(ReflectiveOperationError.class, failed::get);
    }

    @Test
    public void testRepeatGetFailed() {
        try {
            failed.get();
        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals(failed.getName(), e.getCause().getMessage());
        }

        try {
            failed.get();
        } catch (ReflectiveOperationError e) {
            Assertions.assertEquals("Class(" + failed.getName() + ") not found.", e.getCause().getMessage());
        }
    }
}