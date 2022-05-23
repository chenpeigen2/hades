package com.miui.hades.jvm;

import java.util.Map;

public class AnnotationInfo {
    private String descriptor;
    private Map<String, ?> values;
    private boolean runtimeVisible;

    AnnotationInfo(String descriptor, Map<String, ?> values, boolean runtimeVisible) {
        this.descriptor = descriptor;
        this.values = values;
        this.runtimeVisible = runtimeVisible;
    }

    public String getDescriptor() {
        return descriptor;
    }

    public Map<String, ?> getValues() {
        return values;
    }

    public boolean isRuntimeVisible() {
        return runtimeVisible;
    }
}