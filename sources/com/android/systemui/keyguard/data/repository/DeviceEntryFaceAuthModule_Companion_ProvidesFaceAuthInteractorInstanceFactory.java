package com.android.systemui.keyguard.data.repository;

import android.hardware.face.FaceManager;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DeviceEntryFaceAuthModule_Companion_ProvidesFaceAuthInteractorInstanceFactory implements Provider {
    public static DeviceEntryFaceAuthInteractor providesFaceAuthInteractorInstance(FaceManager faceManager, Lazy lazy, Lazy lazy2) {
        if (faceManager != null) {
            Object obj = lazy.get();
            obj.getClass();
            return (DeviceEntryFaceAuthInteractor) obj;
        }
        Object obj2 = lazy2.get();
        obj2.getClass();
        return (DeviceEntryFaceAuthInteractor) obj2;
    }
}
