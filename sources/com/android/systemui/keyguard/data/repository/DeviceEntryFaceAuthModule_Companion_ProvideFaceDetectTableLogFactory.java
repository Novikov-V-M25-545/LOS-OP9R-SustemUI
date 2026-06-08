package com.android.systemui.keyguard.data.repository;

import com.android.systemui.log.table.TableLogBufferImpl;
import com.android.systemui.log.table.impl.TableLogBufferFactoryImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceEntryFaceAuthModule_Companion_ProvideFaceDetectTableLogFactory implements Provider {
    public static TableLogBufferImpl provideFaceDetectTableLog(TableLogBufferFactoryImpl tableLogBufferFactoryImpl) {
        return tableLogBufferFactoryImpl.create(400, "FaceDetectTableLog");
    }
}
