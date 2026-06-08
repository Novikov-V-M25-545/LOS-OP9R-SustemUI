package com.android.systemui.statusbar.pipeline.dagger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarPipelineModule_Companion_ProvideMobileViewLogBufferFactory implements Provider {
    public static LogBuffer provideMobileViewLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "MobileViewLog", 100, false, null, 28);
    }
}
