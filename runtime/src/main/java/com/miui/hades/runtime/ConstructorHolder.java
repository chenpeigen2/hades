package com.miui.hades.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ConstructorHolder {
    private ClassHolder type;
    private Class<?>[] parameterTypes;
    private volatile boolean initialized;
    private volatile Constructor<?> constructor;

    public ConstructorHolder(ClassHolder type, Class<?>... parameterTypes) {
        this.type = type;
        this.parameterTypes = parameterTypes;
    }

    public Object newInstance(Object... args) {
        if (!initialized) {
            initialized = true;

            try {
                constructor = type.get().getConstructor(parameterTypes);
            } catch (NoSuchMethodException e) {
                throw new ReflectiveOperationError(e);
            }
            constructor.setAccessible(true);
        } else if (constructor == null) {
            throw new ReflectiveOperationError(
                    new NoSuchMethodException(
                            buildExceptionMessage()));
        }

        try {
            return constructor.newInstance(args);
        } catch (InvocationTargetException | InstantiationException | IllegalAccessException e) {
            throw new ReflectiveOperationError(e);
        }
    }

    private String buildExceptionMessage() {
        StringBuilder builder = new StringBuilder();
        builder.append("constructor(");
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
