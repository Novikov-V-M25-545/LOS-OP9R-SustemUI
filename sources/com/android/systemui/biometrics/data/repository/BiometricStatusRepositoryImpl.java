package com.android.systemui.biometrics.data.repository;

import android.hardware.biometrics.BiometricManager;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricStatusRepositoryImpl {
    public final ReadonlySharedFlow authenticationState;
    public final BiometricManager biometricManager;
    public final BiometricStatusRepositoryImpl$special$$inlined$map$2 fingerprintAcquiredStatus;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 fingerprintAuthenticationReason;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 fingerprintAuthenticationState;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 fingerprintRunningState;

    public BiometricStatusRepositoryImpl(CoroutineScope coroutineScope, BiometricManager biometricManager) {
        this.biometricManager = biometricManager;
        int i = 1;
        ReadonlySharedFlow readonlySharedFlowShareIn = FlowKt.shareIn(FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new BiometricStatusRepositoryImpl$authenticationState$1(this, null))), coroutineScope, SharingStarted.Companion.Eagerly, 1);
        this.authenticationState = readonlySharedFlowShareIn;
        BiometricStatusRepositoryImpl$special$$inlined$map$2 biometricStatusRepositoryImpl$special$$inlined$map$2 = new BiometricStatusRepositoryImpl$special$$inlined$map$2(i);
        biometricStatusRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlySharedFlowShareIn;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(biometricStatusRepositoryImpl$special$$inlined$map$2, new BiometricStatusRepositoryImpl$fingerprintAuthenticationState$2(2, null));
        this.fingerprintAuthenticationState = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        BiometricStatusRepositoryImpl$special$$inlined$map$1 biometricStatusRepositoryImpl$special$$inlined$map$1 = new BiometricStatusRepositoryImpl$special$$inlined$map$1(i);
        biometricStatusRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach2 = FlowKt.onEach(biometricStatusRepositoryImpl$special$$inlined$map$1, new BiometricStatusRepositoryImpl$fingerprintRunningState$2(2, null));
        this.fingerprintRunningState = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach2;
        int i2 = 0;
        BiometricStatusRepositoryImpl$special$$inlined$map$1 biometricStatusRepositoryImpl$special$$inlined$map$12 = new BiometricStatusRepositoryImpl$special$$inlined$map$1(i2);
        biometricStatusRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach2;
        VarHandle.storeStoreFence();
        this.fingerprintAuthenticationReason = FlowKt.onEach(biometricStatusRepositoryImpl$special$$inlined$map$12, new BiometricStatusRepositoryImpl$fingerprintAuthenticationReason$2(2, null));
        BiometricStatusRepositoryImpl$special$$inlined$map$1 biometricStatusRepositoryImpl$special$$inlined$map$13 = new BiometricStatusRepositoryImpl$special$$inlined$map$1(2);
        biometricStatusRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        VarHandle.storeStoreFence();
        BiometricStatusRepositoryImpl$special$$inlined$map$2 biometricStatusRepositoryImpl$special$$inlined$map$22 = new BiometricStatusRepositoryImpl$special$$inlined$map$2(i2);
        biometricStatusRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = biometricStatusRepositoryImpl$special$$inlined$map$13;
        VarHandle.storeStoreFence();
        this.fingerprintAcquiredStatus = biometricStatusRepositoryImpl$special$$inlined$map$22;
    }
}
