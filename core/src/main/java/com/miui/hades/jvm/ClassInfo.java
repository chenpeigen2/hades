package com.miui.hades.jvm;

import java.util.List;

public class ClassInfo {
    private String name;
    private int access;
    private List<AnnotationInfo> annotations;
    private boolean enclosed;
    private List<MethodInfo> methods;
    private String signature;

    ClassInfo(String name, int access, List<AnnotationInfo> annotations, boolean enclosed, String signature, List<MethodInfo> methods) {
        this.name = name;
        this.access = access;
        this.annotations = annotations;
        this.enclosed = enclosed;
        this.methods = methods;
        this.signature = signature;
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
        return new ClassInfo(newName, access, annotations, enclosed, signature, methods);
    }

    public boolean isEnclosed() {
        return enclosed;
    }

    public String getPackageName() {
        return name.substring(0, name.lastIndexOf('/'));
    }

    public List<MethodInfo> getMethods() {
        return methods;
    }

    public int getAccess() {
        return access;
    }

    public String getSignature() {
        return signature;
    }
}
