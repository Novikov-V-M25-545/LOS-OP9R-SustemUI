package com.android.wm.shell.dagger;

import android.os.SystemProperties;
import dagger.internal.Provider;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvidesOneHandedControllerFactory implements Provider {
    public static Optional providesOneHandedController(Optional optional) {
        if (!SystemProperties.getBoolean("ro.support_one_handed_mode", false)) {
            optional = Optional.empty();
        }
        optional.getClass();
        return optional;
    }
}
