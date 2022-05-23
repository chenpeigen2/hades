package com.miui.hades.jvm;

import java.util.List;

public class ClassInfo {
    private String name;
    private List<AnnotationInfo> annotations;

    ClassInfo(String name, List<AnnotationInfo> annotations) {
        this.name = name;
        this.annotations = annotations;
    }

    public String getName() {
        return name;
    }

    public List<AnnotationInfo> getAnnotations() {
        return annotations;
    }
}
