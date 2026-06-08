package com.android.systemui.shade;

import com.android.app.tracing.TrackGroupUtils;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ProvideShadeDisplayLogLogBufferFactory implements Provider {
    public static LogBuffer provideShadeDisplayLogLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "ShadeDisplayLog", 400, false, TrackGroupUtils.trackGroup("shade", "ShadeDisplayLog"), 4);
    }
}
