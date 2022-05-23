package com.miui.hades.jvm;

import java.util.List;

public class ClassInfo {
    private String name;
    private List<AnnotationInfo> annotations;
    private boolean enclosed;

    ClassInfo(String name, List<AnnotationInfo> annotations, boolean enclosed) {
        this.name = name;
        this.annotations = annotations;
        this.enclosed = enclosed;
    }

    public String getName() {
        return name;
    }

    public String getSimpleName() {
        return name.substring(name.lastIndexOf('/') + 1);
    }

    public List<AnnotationInfo> getAnnotations() {
        return annotations;
    }

    public ClassInfo rename(String newName) {
        return new ClassInfo(newName, annotations, enclosed);
    }

    public boolean isEnclosed() {
        return enclosed;
    }

    public String getPackageName() {
        return name.substring(0, name.lastIndexOf('/'));
    }
}
