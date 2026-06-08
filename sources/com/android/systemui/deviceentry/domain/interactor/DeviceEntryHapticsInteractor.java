package com.android.systemui.deviceentry.domain.interactor;

import com.android.keyguard.logging.BiometricUnlockLogger;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyevent.domain.interactor.KeyEventInteractor;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryHapticsInteractor extends FlowDumperImpl {
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 lastPowerButtonWakeup;
    public final BiometricUnlockLogger logger;
    public final SafeFlow playErrorHaptic;
    public final SafeFlow playErrorHapticForBiometricFailure;
    public final SafeFlow playSuccessHapticOnDeviceEntry;
    public final DeviceEntryHapticsInteractor$special$$inlined$map$2 playSuccessHapticOnDeviceEntryFromBiometricSource;
    public final DeviceEntryHapticsInteractor$special$$inlined$map$2 playSuccessHapticOnDeviceEntryFromDeviceEntryIcon;
    public final long recentPowerButtonPressThresholdMs;
    public final SystemClock systemClock;

    public DeviceEntryHapticsInteractor(BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, DeviceEntryBiometricAuthInteractor deviceEntryBiometricAuthInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, DeviceEntrySourceInteractor deviceEntrySourceInteractor, FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, KeyEventInteractor keyEventInteractor, BiometricUnlockLogger biometricUnlockLogger, PowerInteractor powerInteractor, KeyguardInteractor keyguardInteractor, SystemClock systemClock, DumpManager dumpManager) {
        super(dumpManager);
        this.logger = biometricUnlockLogger;
        this.systemClock = systemClock;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combineTransform(fingerprintPropertyRepositoryImpl.sensorType, biometricSettingsRepositoryImpl.isFingerprintEnrolledAndEnabled, new DeviceEntryHapticsInteractor$powerButtonSideFpsEnrolled$1(4, null)));
        Flow flow = keyEventInteractor.isPowerButtonDown;
        StateFlow stateFlow = powerInteractor.detailedWakefulness;
        int i = 1;
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$2 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(i);
        deviceEntryHapticsInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        int i2 = 0;
        DeviceEntryHapticsInteractor$special$$inlined$map$1 deviceEntryHapticsInteractor$special$$inlined$map$1 = new DeviceEntryHapticsInteractor$special$$inlined$map$1(i2);
        deviceEntryHapticsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = deviceEntryHapticsInteractor$special$$inlined$map$2;
        deviceEntryHapticsInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(deviceEntryHapticsInteractor$special$$inlined$map$1, new DeviceEntryHapticsInteractor$lastPowerButtonWakeup$3(this, null));
        this.lastPowerButtonWakeup = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        SafeFlow safeFlowSample = com.android.systemui.util.kotlin.FlowKt.sample(deviceEntrySourceInteractor.deviceEntryFromBiometricSource, FlowKt.combine(flowDistinctUntilChanged, flow, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, DeviceEntryHapticsInteractor$playSuccessHapticOnDeviceEntryFromBiometricSource$3.INSTANCE));
        DeviceEntryHapticsInteractor$special$$inlined$filter$2 deviceEntryHapticsInteractor$special$$inlined$filter$2 = new DeviceEntryHapticsInteractor$special$$inlined$filter$2(i2);
        deviceEntryHapticsInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = safeFlowSample;
        deviceEntryHapticsInteractor$special$$inlined$filter$2.this$0 = this;
        VarHandle.storeStoreFence();
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$22 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(i2);
        deviceEntryHapticsInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = deviceEntryHapticsInteractor$special$$inlined$filter$2;
        VarHandle.storeStoreFence();
        this.playSuccessHapticOnDeviceEntryFromBiometricSource = deviceEntryHapticsInteractor$special$$inlined$map$22;
        SharedFlowImpl sharedFlowImpl = deviceEntrySourceInteractor.attemptEnterDeviceFromDeviceEntryIcon;
        DeviceEntryHapticsInteractor$special$$inlined$map$1 deviceEntryHapticsInteractor$special$$inlined$map$12 = new DeviceEntryHapticsInteractor$special$$inlined$map$1(i);
        deviceEntryHapticsInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = sharedFlowImpl;
        deviceEntryHapticsInteractor$special$$inlined$map$12.this$0 = keyguardInteractor;
        VarHandle.storeStoreFence();
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$23 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(2);
        deviceEntryHapticsInteractor$special$$inlined$map$23.$this_unsafeTransform$inlined = deviceEntryHapticsInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$24 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(3);
        deviceEntryHapticsInteractor$special$$inlined$map$24.$this_unsafeTransform$inlined = deviceEntryHapticsInteractor$special$$inlined$map$23;
        VarHandle.storeStoreFence();
        this.playSuccessHapticOnDeviceEntryFromDeviceEntryIcon = deviceEntryHapticsInteractor$special$$inlined$map$24;
        this.playSuccessHapticOnDeviceEntry = (SafeFlow) dumpWhileCollecting(FlowKt.merge(deviceEntryHapticsInteractor$special$$inlined$map$22, deviceEntryHapticsInteractor$special$$inlined$map$24), "playSuccessHaptic");
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(deviceEntryFingerprintAuthInteractor.fingerprintFailure, deviceEntryBiometricAuthInteractor.faceOnlyFaceFailure);
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$25 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(4);
        deviceEntryHapticsInteractor$special$$inlined$map$25.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        VarHandle.storeStoreFence();
        Flow flowDumpWhileCollecting = dumpWhileCollecting(deviceEntryHapticsInteractor$special$$inlined$map$25, "playErrorHapticForBiometricFailure");
        this.playErrorHapticForBiometricFailure = (SafeFlow) flowDumpWhileCollecting;
        SafeFlow safeFlowSample2 = com.android.systemui.util.kotlin.FlowKt.sample(flowDumpWhileCollecting, FlowKt.flowCombine(flowDistinctUntilChanged, flow, DeviceEntryHapticsInteractor$playErrorHaptic$3.INSTANCE));
        DeviceEntryHapticsInteractor$special$$inlined$filter$2 deviceEntryHapticsInteractor$special$$inlined$filter$22 = new DeviceEntryHapticsInteractor$special$$inlined$filter$2(i);
        deviceEntryHapticsInteractor$special$$inlined$filter$22.$this_unsafeTransform$inlined = safeFlowSample2;
        deviceEntryHapticsInteractor$special$$inlined$filter$22.this$0 = this;
        VarHandle.storeStoreFence();
        DeviceEntryHapticsInteractor$special$$inlined$map$2 deviceEntryHapticsInteractor$special$$inlined$map$26 = new DeviceEntryHapticsInteractor$special$$inlined$map$2(5);
        deviceEntryHapticsInteractor$special$$inlined$map$26.$this_unsafeTransform$inlined = deviceEntryHapticsInteractor$special$$inlined$filter$22;
        VarHandle.storeStoreFence();
        this.playErrorHaptic = (SafeFlow) dumpWhileCollecting(deviceEntryHapticsInteractor$special$$inlined$map$26, "playErrorHaptic");
        this.recentPowerButtonPressThresholdMs = 400L;
    }
}
