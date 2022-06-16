package com.miui.hades.jvm;

import org.objectweb.asm.Type;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class MethodInfo {
    private String name;
    private String descriptor;
    private int access;
    private List<AnnotationInfo> annotations;
    private List<LocalVariableInfo> localVariables;
    private Type type;

    MethodInfo(String name, String descriptor, int access, List<AnnotationInfo> annotations,
               List<LocalVariableInfo> localVariables) {
        this.name = name;
        this.descriptor = descriptor;
        this.access = access;
        this.annotations = annotations;
        this.localVariables = localVariables;
        this.type = Type.getMethodType(descriptor);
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

    public TypeId getReturnType() {
        return new TypeId(type.getReturnType());
    }

    public List<TypeId> getParameterTypes() {
        return Arrays.stream(type.getArgumentTypes())
                .map(TypeId::new)
                .collect(Collectors.toList());
    }

    @Override
    public String toString() {
        return "MethodInfo{" +
                "name='" + name + '\'' +
                ", descriptor='" + descriptor + '\'' +
                ", access=" + access +
                ", annotations=" + annotations +
                ", localVariables=" + localVariables +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MethodInfo that = (MethodInfo) o;
        return access == that.access && name.equals(that.name) && descriptor.equals(that.descriptor) && annotations.equals(that.annotations) && localVariables.equals(that.localVariables);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, descriptor);
    }
}
