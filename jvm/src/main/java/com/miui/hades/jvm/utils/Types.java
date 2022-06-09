package com.miui.hades.jvm.utils;

import org.objectweb.asm.Type;

public class Types {
    public static String getDescriptor(Class<?> type) {
        return Type.getDescriptor(type);
    }
}
