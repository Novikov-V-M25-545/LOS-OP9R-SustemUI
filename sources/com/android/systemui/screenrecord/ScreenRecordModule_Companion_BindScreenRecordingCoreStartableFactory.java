package com.android.systemui.screenrecord;

import com.android.systemui.CoreStartable;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ScreenRecordModule_Companion_BindScreenRecordingCoreStartableFactory implements Provider {
    public static CoreStartable bindScreenRecordingCoreStartable(Lazy lazy) {
        CoreStartable coreStartable = (CoreStartable) lazy.get();
        coreStartable.getClass();
        return coreStartable;
    }
}
