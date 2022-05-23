package com.miui.hades.jvm;

import java.io.File;
import java.util.List;

public class ArchiveInfo {
    private File file;
    private List<ClassInfo> classes;

    public ArchiveInfo(File file, List<ClassInfo> classes) {
        this.file = file;
        this.classes = classes;
    }

    public ArchiveInfo(List<ClassInfo> classes) {
        this.classes = classes;
    }

    public List<ClassInfo> getClasses() {
        return classes;
    }
}
