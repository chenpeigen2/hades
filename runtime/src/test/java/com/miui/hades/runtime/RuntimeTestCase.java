package com.miui.hades.runtime;

import java.util.Objects;

public class RuntimeTestCase {
    public static final int RESULT = 10;
    private int value;

    public RuntimeTestCase() {
    }

    public RuntimeTestCase(int arg) {
        value = arg;
    }

    private int IIMethod(int arg) {
        return RESULT;
    }

    public int getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RuntimeTestCase that = (RuntimeTestCase) o;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
