package com.miui.hades;

import java.io.File;

public class HiddenApiList {
    private HiddenApiList() {
    }

    public static HiddenApiList parse(File jar) {
        System.out.println("demo: reading hidden api from " + jar);
        return new HiddenApiList();
    }
}
