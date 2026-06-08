package com.android.systemui.screenrecord;

import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingStartStopInteractor;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ScreenRecordModule_Companion_ProvideScreenRecordingStartStopInteractorFactory implements Provider {
    public static ScreenRecordingStartStopInteractor provideScreenRecordingStartStopInteractor(Lazy lazy) {
        ScreenRecordingStartStopInteractor screenRecordingStartStopInteractor = (ScreenRecordingStartStopInteractor) lazy.get();
        screenRecordingStartStopInteractor.getClass();
        return screenRecordingStartStopInteractor;
    }
}
