package com.miui.hades.jvm;

import java.util.Objects;

public class LocalVariableInfo {
    private int index;
    private String name;
    private String desc;

    LocalVariableInfo(int index, String name, String desc) {
        this.index = index;
        this.name = name;
        this.desc = desc;
    }

    public int getIndex() {
        return index;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    @Override
    public String toString() {
        return "LocalVariableInfo{" +
                "index=" + index +
                ", name='" + name + '\'' +
                ", desc='" + desc + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LocalVariableInfo that = (LocalVariableInfo) o;
        return index == that.index && name.equals(that.name) && desc.equals(that.desc);
    }

    @Override
    public int hashCode() {
        return Objects.hash(index, name, desc);
    }
}
