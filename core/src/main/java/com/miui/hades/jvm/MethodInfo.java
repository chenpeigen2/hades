package com.miui.hades.jvm;

import java.util.List;

public class MethodInfo {
    private String name;
    private String descriptor;
    private int access;
    private List<AnnotationInfo> annotations;
    private List<LocalVariableInfo> localVariables;

    MethodInfo(String name, String descriptor, int access, List<AnnotationInfo> annotations,
               List<LocalVariableInfo> localVariables) {
        this.name = name;
        this.descriptor = descriptor;
        this.access = access;
        this.annotations = annotations;
        this.localVariables = localVariables;
    }

    public String getName() {
        return name;
    }

    public String getDescriptor() {
        return descriptor;
    }

    public int getAccess() {
        return access;
    }

    public List<AnnotationInfo> getAnnotations() {
        return annotations;
    }

    public List<LocalVariableInfo> getLocalVariables() {
        return localVariables;
    }
}
