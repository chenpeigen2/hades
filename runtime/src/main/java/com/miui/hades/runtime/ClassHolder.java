package com.miui.hades.runtime;

public class ClassHolder {
    private volatile Class<?> type;
    private String name;
    private volatile boolean initialized;

    public ClassHolder(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Class<?> get() {
        if (!initialized) {
            initialized = true;

            try {
                type = Class.forName(name);
            } catch (ClassNotFoundException e) {
                throw new ReflectiveOperationError(e);
            }
        } else if (type == null) {
            throw new ReflectiveOperationError(
                    new ClassNotFoundException(
                            "Class(" + name + ") not found."
                    )
            );
        }

        return type;
    }
}
