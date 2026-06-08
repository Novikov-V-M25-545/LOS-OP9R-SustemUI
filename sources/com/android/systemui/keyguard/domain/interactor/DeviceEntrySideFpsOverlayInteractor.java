package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor$special$$inlined$map$1;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepositoryImpl;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntrySideFpsOverlayInteractor {
    public final Context context;
    public final ReadonlyStateFlow isBiometricAuthRequestedForSecureLockDevice;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isBouncerOverlayActive;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final PrimaryBouncerInteractor primaryBouncerInteractor;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 showIndicatorForAlternateBouncer;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 showIndicatorForDeviceEntry;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 showIndicatorForPrimaryBouncer;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 showIndicatorForSecureLockDeviceBiometricAuth;

    public DeviceEntrySideFpsOverlayInteractor(Context context, DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository, SceneInteractor sceneInteractor, PrimaryBouncerInteractor primaryBouncerInteractor, SecureLockDeviceInteractor secureLockDeviceInteractor, AlternateBouncerInteractor alternateBouncerInteractor, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        this.context = context;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf = FlowKt.flowOf(Boolean.FALSE);
        this.isBouncerOverlayActive = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf;
        ReadonlyStateFlow readonlyStateFlow = secureLockDeviceInteractor.requiresStrongBiometricAuthForSecureLockDevice;
        this.isBiometricAuthRequestedForSecureLockDevice = readonlyStateFlow;
        DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2 deviceEntrySideFpsOverlayInteractor$special$$inlined$map$2 = new DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2(0);
        deviceEntrySideFpsOverlayInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        deviceEntrySideFpsOverlayInteractor$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowKt.distinctUntilChanged(deviceEntrySideFpsOverlayInteractor$special$$inlined$map$2), new DeviceEntrySideFpsOverlayInteractor$showIndicatorForSecureLockDeviceBiometricAuth$2(2, null));
        this.showIndicatorForSecureLockDeviceBiometricAuth = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        ReadonlyStateFlow readonlyStateFlow2 = primaryBouncerInteractor.isShowing;
        PrimaryBouncerInteractor$special$$inlined$map$1 primaryBouncerInteractor$special$$inlined$map$1 = primaryBouncerInteractor.startingToHide;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(primaryBouncerInteractor.startingDisappearAnimation);
        ReadonlySharedFlow readonlySharedFlow = ((DeviceEntryFingerprintAuthRepositoryImpl) deviceEntryFingerprintAuthRepository).shouldUpdateIndicatorVisibility;
        DeviceEntrySideFpsOverlayInteractor$special$$inlined$filter$1 deviceEntrySideFpsOverlayInteractor$special$$inlined$filter$1 = new DeviceEntrySideFpsOverlayInteractor$special$$inlined$filter$1();
        deviceEntrySideFpsOverlayInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = readonlySharedFlow;
        VarHandle.storeStoreFence();
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(readonlyStateFlow2, primaryBouncerInteractor$special$$inlined$map$1, flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull, flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2FlowOf, deviceEntrySideFpsOverlayInteractor$special$$inlined$filter$1);
        DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2 deviceEntrySideFpsOverlayInteractor$special$$inlined$map$22 = new DeviceEntrySideFpsOverlayInteractor$special$$inlined$map$2(1);
        deviceEntrySideFpsOverlayInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        deviceEntrySideFpsOverlayInteractor$special$$inlined$map$22.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach2 = FlowKt.onEach(deviceEntrySideFpsOverlayInteractor$special$$inlined$map$22, new DeviceEntrySideFpsOverlayInteractor$showIndicatorForPrimaryBouncer$3(2, null));
        this.showIndicatorForPrimaryBouncer = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach2;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach3 = FlowKt.onEach(alternateBouncerInteractor.isVisible, new DeviceEntrySideFpsOverlayInteractor$showIndicatorForAlternateBouncer$1(2, null));
        this.showIndicatorForAlternateBouncer = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach3;
        this.showIndicatorForDeviceEntry = FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.combine(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach2, flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach3, flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, new DeviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$1(4, null))), new DeviceEntrySideFpsOverlayInteractor$showIndicatorForDeviceEntry$2(2, null));
    }
}
