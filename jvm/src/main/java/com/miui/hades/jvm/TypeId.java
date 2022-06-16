package com.miui.hades.jvm;

import org.objectweb.asm.Type;

import static org.objectweb.asm.Type.getObjectType;
import static org.objectweb.asm.Type.getType;

public class TypeId {
    public static final TypeId VOID = new TypeId(Type.VOID_TYPE);
    public static final TypeId INT = new TypeId(Type.INT_TYPE);
    public static final TypeId DOUBLE = new TypeId(Type.DOUBLE_TYPE);

    private org.objectweb.asm.Type type;

    TypeId(org.objectweb.asm.Type type) {
        this.type = type;
    }

    public String getClassName() {
        return type.getClassName();
    }

    public String getPackageName() {
        /*
         * copied from getPackageName() from java.lang.Class of java 9
         */
        String pn;
        Type t = type.getSort() == Type.ARRAY ? type.getElementType() : type;

        if (isPrimitive(t)) {
            pn = "java.lang";
        } else {
            String cn = getClassName();
            int dot = cn.lastIndexOf('.');
            pn = (dot != -1) ? cn.substring(0, dot).intern() : "";
        }
        return pn;
    }

    public String getInternalName() {
        return type.getInternalName();
    }

    public String getDescriptor() {
        return type.getDescriptor();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TypeId typeId = (TypeId) o;
        return type.equals(typeId.type);
    }

    @Override
    public int hashCode() {
        return type.hashCode();
    }

    private static boolean isPrimitive(Type type) {
        int sort = type.getSort();
        return sort == Type.VOID ||
                sort == Type.BOOLEAN ||
                sort == Type.CHAR ||
                sort == Type.BYTE ||
                sort == Type.SHORT ||
                sort == Type.INT ||
                sort == Type.FLOAT ||
                sort == Type.LONG ||
                sort == Type.DOUBLE;
    }

    public static TypeId fromClassName(String name) {
        return new TypeId(getObjectType(name.replace('.', '/')));
    }

    public static TypeId fromClass(Class<?> _class) {
        return new TypeId(getType(_class));
    }

    public static TypeId fromInternalName(String name) {
        return new TypeId(getObjectType(name));
    }
}
