package com.android.systemui.biometrics.data.repository;

import android.database.ContentObserver;
import android.os.Handler;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.util.function.Function;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceSettingsRepositoryImpl$forUser$1 implements Function {
    public /* synthetic */ Integer $id;
    public /* synthetic */ FaceSettingsRepositoryImpl this$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        final int iIntValue = this.$id.intValue();
        FaceSettingsRepositoryImpl faceSettingsRepositoryImpl = this.this$0;
        final Handler handler = faceSettingsRepositoryImpl.mainHandler;
        final SecureSettings secureSettings = faceSettingsRepositoryImpl.secureSettings;
        FaceUserSettingsRepositoryImpl faceUserSettingsRepositoryImpl = new FaceUserSettingsRepositoryImpl();
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        faceUserSettingsRepositoryImpl._alwaysRequireConfirmationInApps = stateFlowImplMutableStateFlow;
        faceUserSettingsRepositoryImpl.alwaysRequireConfirmationInApps = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        VarHandle.storeStoreFence();
        final FaceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0 faceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0 = new FaceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0();
        faceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0.f$0 = stateFlowImplMutableStateFlow;
        VarHandle.storeStoreFence();
        secureSettings.registerContentObserverForUserSync("face_unlock_always_require_confirmation", false, new ContentObserver(handler) { // from class: com.android.systemui.biometrics.data.repository.FaceUserSettingsRepositoryKt$watch$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                faceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0.invoke(Boolean.valueOf(secureSettings.getIntForUser(0, "face_unlock_always_require_confirmation", iIntValue) > 0));
            }
        }, iIntValue);
        faceUserSettingsRepositoryImpl$$ExternalSyntheticLambda0.invoke(Boolean.valueOf(secureSettings.getIntForUser(0, "face_unlock_always_require_confirmation", iIntValue) > 0));
        return faceUserSettingsRepositoryImpl;
    }
}
