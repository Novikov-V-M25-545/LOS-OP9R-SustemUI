package com.android.systemui.biometrics.data.repository;

import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceUserSettingsRepositoryImpl implements FaceUserSettingsRepository {
    public StateFlowImpl _alwaysRequireConfirmationInApps;
    public ReadonlyStateFlow alwaysRequireConfirmationInApps;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Empty implements FaceUserSettingsRepository {
        public static final Empty INSTANCE = new Empty();
        public static final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 alwaysRequireConfirmationInApps = FlowKt.flowOf(Boolean.FALSE);

        @Override // com.android.systemui.biometrics.data.repository.FaceUserSettingsRepository
        public final Flow getAlwaysRequireConfirmationInApps() {
            return alwaysRequireConfirmationInApps;
        }
    }

    @Override // com.android.systemui.biometrics.data.repository.FaceUserSettingsRepository
    public final Flow getAlwaysRequireConfirmationInApps() {
        return this.alwaysRequireConfirmationInApps;
    }
}
