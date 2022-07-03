package com.miui.hades.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public class FieldHolder {
    private ClassHolder type;
    private String name;
    private Class<?> fieldType;
    private volatile boolean initialized;
    private volatile Field field;

    public FieldHolder(ClassHolder type, String name, Class<?> fieldType) {
        this.type = type;
        this.name = name;
        this.fieldType = fieldType;
    }

    public String getName() {
        return name;
    }

    public void set(Object receiver, Object value) {
        ensureInitialized();

        try {
            field.set(receiver, value);
        } catch (IllegalAccessException e) {
            throw new ReflectiveOperationError(e);
        }
    }

    public Object get(Object receiver) {
        ensureInitialized();

        try {
            return field.get(receiver);
        } catch (IllegalAccessException e) {
            throw new ReflectiveOperationError(e);
        }
    }

    private void ensureInitialized() {
        if (!initialized) {
            initialized = true;

            Field found;
            try {
                found = type.get().getDeclaredField(name);
            } catch (NoSuchFieldException e) {
                throw new ReflectiveOperationError(e);
            }

            if (found.getType().isAssignableFrom(fieldType)) {
                field = found;
            } else {
                throw new ReflectiveOperationError(
                        new NoSuchFieldException(
                                buildExceptionMessage(found.getType())));
            }

            field.setAccessible(true);
        } else if (field == null) {
            throw new ReflectiveOperationError(
                    new NoSuchFieldException(
                            buildExceptionMessage(null)));
        }
    }

    private String buildExceptionMessage(Class<?> exists) {
        StringBuilder builder = new StringBuilder();
        builder.append(name);
        builder.append("(");
        builder.append(fieldType.getName());
        builder.append(") ");
        builder.append("is not found in ");
        builder.append(type.getName());
        if (exists != null) {
            builder.append("; ");
            builder.append("do you mean ");
            builder.append(name);
            builder.append("(");
            builder.append(exists.getName());
            builder.append(")");
            builder.append("?");
        }
        return builder.toString();
    }
}
