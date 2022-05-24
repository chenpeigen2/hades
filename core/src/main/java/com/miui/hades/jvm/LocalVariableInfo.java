package com.miui.hades.jvm;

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
}
