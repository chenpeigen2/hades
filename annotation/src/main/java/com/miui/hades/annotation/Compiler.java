package com.miui.hades.annotation;

public class Compiler {
    public static <T> T generate() {
        throw new RuntimeException("interface project should be used as compileOnly!");
    }

    public static RuntimeException STUB = new RuntimeException("STUB");
}