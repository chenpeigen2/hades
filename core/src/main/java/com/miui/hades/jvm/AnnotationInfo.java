package com.miui.hades.jvm;

import java.util.Map;
import java.util.Objects;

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

    @Override
    public String toString() {
        return "AnnotationInfo{" +
                "descriptor='" + descriptor + '\'' +
                ", values=" + values +
                ", runtimeVisible=" + runtimeVisible +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AnnotationInfo that = (AnnotationInfo) o;
        return runtimeVisible == that.runtimeVisible && descriptor.equals(that.descriptor) && values.equals(that.values);
    }

    @Override
    public int hashCode() {
        return Objects.hash(descriptor, values);
    }
}