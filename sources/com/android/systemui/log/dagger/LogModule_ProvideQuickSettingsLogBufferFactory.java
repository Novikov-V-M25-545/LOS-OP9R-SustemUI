package com.android.systemui.log.dagger;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.qs.pipeline.shared.QSPipelineFlagsRepository;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LogModule_ProvideQuickSettingsLogBufferFactory implements Provider {
    public static LogBuffer provideQuickSettingsLogBuffer(LogBufferFactory logBufferFactory, QSPipelineFlagsRepository qSPipelineFlagsRepository) {
        qSPipelineFlagsRepository.getClass();
        return logBufferFactory.create(700, "QSLog", false);
    }
}
