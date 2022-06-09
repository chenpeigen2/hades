package com.miui.hades.expose;

import com.miui.hades.annotation.Compiler;
import com.miui.hades.annotation.Expose;
import com.miui.hades.annotation.Implementation;

@Expose("android.app.ContextImpl")
public interface ContextImpl {

    String getCallingPackage();

    static ContextImpl createSystemUiContext(ContextImpl systemContext, int displayId) {
        throw Compiler.STUB;
    }

    @Implementation
    ContextImpl IMPL = Compiler.generate();
}
