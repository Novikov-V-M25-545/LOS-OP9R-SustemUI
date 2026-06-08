package com.android.systemui.biometrics.domain.interactor;

import android.app.ActivityTaskManager;
import com.android.systemui.biometrics.data.repository.BiometricStatusRepositoryImpl;
import com.android.systemui.biometrics.data.repository.BiometricStatusRepositoryImpl$special$$inlined$map$2;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricStatusInteractorImpl {
    public final ActivityTaskManager activityTaskManager;
    public final BiometricStatusRepositoryImpl$special$$inlined$map$2 fingerprintAcquiredStatus;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 sfpsAuthenticationReason;

    public BiometricStatusInteractorImpl(ActivityTaskManager activityTaskManager, BiometricStatusRepositoryImpl biometricStatusRepositoryImpl, FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl) {
        this.activityTaskManager = activityTaskManager;
        this.sfpsAuthenticationReason = FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.flowCombine(biometricStatusRepositoryImpl.fingerprintAuthenticationReason, fingerprintPropertyRepositoryImpl.sensorType, new BiometricStatusInteractorImpl$sfpsAuthenticationReason$1(this, null))), new BiometricStatusInteractorImpl$sfpsAuthenticationReason$2(2, null));
        this.fingerprintAcquiredStatus = biometricStatusRepositoryImpl.fingerprintAcquiredStatus;
    }
}
