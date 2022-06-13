package com.miui.hades.jvm;

import com.miui.hades.annotation.Expose;

@Expose("android.app.ContextImpl")
public interface ContextImpl {

    String getCallingPackage();

    static ContextImpl createSystemUiContext(ContextImpl systemContext, int displayId) {
        throw new RuntimeException("stub");
    }
}
