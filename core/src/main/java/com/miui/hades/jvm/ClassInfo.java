package com.miui.hades.jvm;

import java.util.List;
import java.util.Objects;

public class ClassInfo {
    private String internalName;
    private int access;
    private List<AnnotationInfo> annotations;
    private boolean enclosed;
    private List<MethodInfo> methods;
    private String signature;

    ClassInfo(String internalName, int access, List<AnnotationInfo> annotations, boolean enclosed, String signature, List<MethodInfo> methods) {
        this.internalName = internalName;
        this.access = access;
        this.annotations = annotations;
        this.enclosed = enclosed;
        this.methods = methods;
        this.signature = signature;
    }

    public String getInternalName() {
        return internalName;
    }

    public String getSimpleName() {
        return internalName.substring(internalName.lastIndexOf('/') + 1);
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
        return internalName.substring(0, internalName.lastIndexOf('/'));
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

    @Override
    public String toString() {
        return "ClassInfo{" +
                "internalName='" + internalName + '\'' +
                ", access=" + access +
                ", annotations=" + annotations +
                ", enclosed=" + enclosed +
                ", methods=" + methods +
                ", signature='" + signature + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ClassInfo classInfo = (ClassInfo) o;
        return access == classInfo.access && enclosed == classInfo.enclosed && internalName.equals(classInfo.internalName) && annotations.equals(classInfo.annotations) && methods.equals(classInfo.methods) && Objects.equals(signature, classInfo.signature);
    }

    @Override
    public int hashCode() {
        return Objects.hash(internalName);
    }
}
