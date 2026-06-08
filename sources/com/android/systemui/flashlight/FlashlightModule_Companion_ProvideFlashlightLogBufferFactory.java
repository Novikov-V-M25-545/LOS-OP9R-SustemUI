package com.android.systemui.flashlight;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FlashlightModule_Companion_ProvideFlashlightLogBufferFactory implements Provider {
    public static LogBuffer provideFlashlightLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "FlashlightLog", 100, true, null, 24);
    }
}
