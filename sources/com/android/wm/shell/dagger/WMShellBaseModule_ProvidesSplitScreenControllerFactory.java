package com.android.wm.shell.dagger;

import android.app.ActivityTaskManager;
import android.content.Context;
import dagger.internal.Provider;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvidesSplitScreenControllerFactory implements Provider {
    public static Optional providesSplitScreenController(Optional optional, Context context) {
        if (!ActivityTaskManager.supportsSplitScreenMultiWindow(context)) {
            optional = Optional.empty();
        }
        optional.getClass();
        return optional;
    }
}
