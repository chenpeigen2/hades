package com.miui.hades.runtime;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MethodHolder {
    private ClassHolder type;
    private String name;
    private Class<?>[] parameterTypes;
    private volatile boolean initialized;
    private volatile Method method;

    public MethodHolder(ClassHolder type, String name, Class<?>... parameterTypes) {
        this.type = type;
        this.name = name;
        this.parameterTypes = parameterTypes;
    }

    public String getName() {
        return name;
    }

    public Object invoke(Object receiver, Object... args) {
        if (!initialized) {
            initialized = true;

            try {
                method = type.get().getDeclaredMethod(name, parameterTypes);
            } catch (NoSuchMethodException e) {
                throw new ReflectiveOperationError(e);
            }

            method.setAccessible(true);
        } else if (method == null) {
            throw new ReflectiveOperationError(
                    new NoSuchMethodException(
                            buildExceptionMessage()));
        }

        try {
            return method.invoke(receiver, args);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new ReflectiveOperationError(e);
        }
    }

    private String buildExceptionMessage() {
        StringBuilder builder = new StringBuilder();
        builder.append(name);
        builder.append("(");
        if (parameterTypes != null && parameterTypes.length > 0) {
            builder.append(parameterTypes[0].getName());
            for (int i = 1; i < parameterTypes.length; i++) {
                builder.append(", ");
                builder.append(parameterTypes[i].getName());
            }
        }
        builder.append(")");
        builder.append(" is not found in ");
        builder.append(type.getName());
        return builder.toString();
    }
}
