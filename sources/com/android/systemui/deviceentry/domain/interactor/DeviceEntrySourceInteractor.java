package com.android.systemui.deviceentry.domain.interactor;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardBypassInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.keyguard.shared.model.BiometricUnlockMode;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.statusbar.phone.DozeScrimController;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.kotlin.Utils;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntrySourceInteractor extends FlowDumperImpl {
    public final SharedFlowImpl _attemptEnterDeviceFromDeviceEntryIcon;
    public final SharedFlowImpl attemptEnterDeviceFromDeviceEntryIcon;
    public final SafeFlow biometricUnlockStateOnKeyguardDismissed;
    public final SafeFlow deviceEntryBiometricAuthSuccessEvents;
    public final SafeFlow deviceEntryFaceAuthWakeAndUnlockEvents;
    public final SafeFlow deviceEntryFingerprintAuthWakeAndUnlockEvents;
    public final SafeFlow deviceEntryFromBiometricSource;
    public final SafeFlow faceWakeAndUnlockMode;
    public final SafeFlow fingerprintWakeAndUnlockMode;
    public final SafeFlow isShowingBouncerOverlay;
    public final SafeFlow isUnlockedWithStrongFaceUnlock;
    public final SafeFlow isUnlockedWithStrongFingerprintUnlock;

    public DeviceEntrySourceInteractor(AuthenticationInteractor authenticationInteractor, AuthController authController, AlternateBouncerInteractor alternateBouncerInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, DozeScrimController dozeScrimController, KeyguardBypassInteractor keyguardBypassInteractor, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardInteractor keyguardInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, SceneInteractor sceneInteractor, DumpManager dumpManager) {
        super(dumpManager);
        StateFlow stateFlow = sceneInteractor.transitionState;
        int i = 0;
        DeviceEntrySourceInteractor$special$$inlined$map$1 deviceEntrySourceInteractor$special$$inlined$map$1 = new DeviceEntrySourceInteractor$special$$inlined$map$1(i);
        deviceEntrySourceInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        VarHandle.storeStoreFence();
        Flow flowDumpWhileCollecting = dumpWhileCollecting(FlowKt.distinctUntilChanged(deviceEntrySourceInteractor$special$$inlined$map$1), "isShowingBouncerOverlay");
        this.isShowingBouncerOverlay = (SafeFlow) flowDumpWhileCollecting;
        Flow authenticationStatus = deviceEntryFaceAuthInteractor.getAuthenticationStatus();
        int i2 = 3;
        DeviceEntrySourceInteractor$special$$inlined$map$1 deviceEntrySourceInteractor$special$$inlined$map$12 = new DeviceEntrySourceInteractor$special$$inlined$map$1(i2);
        deviceEntrySourceInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = authenticationStatus;
        VarHandle.storeStoreFence();
        Flow flowDumpWhileCollecting2 = dumpWhileCollecting(deviceEntrySourceInteractor$special$$inlined$map$12, "unlockedWithStrongFaceUnlock");
        this.isUnlockedWithStrongFaceUnlock = (SafeFlow) flowDumpWhileCollecting2;
        Flow flow = deviceEntryFingerprintAuthInteractor.authenticationStatus;
        DeviceEntrySourceInteractor$special$$inlined$map$1 deviceEntrySourceInteractor$special$$inlined$map$13 = new DeviceEntrySourceInteractor$special$$inlined$map$1(4);
        deviceEntrySourceInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        Flow flowDumpWhileCollecting3 = dumpWhileCollecting(deviceEntrySourceInteractor$special$$inlined$map$13, "unlockedWithStrongFingerprintUnlock");
        this.isUnlockedWithStrongFingerprintUnlock = (SafeFlow) flowDumpWhileCollecting3;
        Flow[] flowArr = {alternateBouncerInteractor.isVisible, keyguardBypassInteractor.isBypassAvailable, flowDumpWhileCollecting2, keyguardOcclusionInteractor.isKeyguardOccluded, sceneInteractor.currentScene, flowDumpWhileCollecting};
        DeviceEntrySourceInteractor$special$$inlined$combine$1 deviceEntrySourceInteractor$special$$inlined$combine$1 = new DeviceEntrySourceInteractor$special$$inlined$combine$1(i);
        deviceEntrySourceInteractor$special$$inlined$combine$1.$flows$inlined = flowArr;
        deviceEntrySourceInteractor$special$$inlined$combine$1.$keyguardUpdateMonitor$inlined = keyguardUpdateMonitor;
        deviceEntrySourceInteractor$special$$inlined$combine$1.$authController$inlined = authController;
        VarHandle.storeStoreFence();
        DeviceEntrySourceInteractor$special$$inlined$map$4 deviceEntrySourceInteractor$special$$inlined$map$4 = new DeviceEntrySourceInteractor$special$$inlined$map$4(i);
        deviceEntrySourceInteractor$special$$inlined$map$4.$this_unsafeTransform$inlined = deviceEntrySourceInteractor$special$$inlined$combine$1;
        deviceEntrySourceInteractor$special$$inlined$map$4.this$0 = this;
        VarHandle.storeStoreFence();
        SafeFlow safeFlow = (SafeFlow) dumpWhileCollecting(deviceEntrySourceInteractor$special$$inlined$map$4, "faceWakeAndUnlockMode");
        this.faceWakeAndUnlockMode = safeFlow;
        Flow[] flowArr2 = {alternateBouncerInteractor.isVisible, authenticationInteractor.authenticationMethod, sceneInteractor.currentScene, sceneInteractor.currentOverlays, flowDumpWhileCollecting3, flowDumpWhileCollecting};
        int i3 = 1;
        DeviceEntrySourceInteractor$special$$inlined$combine$1 deviceEntrySourceInteractor$special$$inlined$combine$12 = new DeviceEntrySourceInteractor$special$$inlined$combine$1(i3);
        deviceEntrySourceInteractor$special$$inlined$combine$12.$flows$inlined = flowArr2;
        deviceEntrySourceInteractor$special$$inlined$combine$12.$keyguardUpdateMonitor$inlined = keyguardUpdateMonitor;
        deviceEntrySourceInteractor$special$$inlined$combine$12.$authController$inlined = dozeScrimController;
        VarHandle.storeStoreFence();
        DeviceEntrySourceInteractor$special$$inlined$map$4 deviceEntrySourceInteractor$special$$inlined$map$42 = new DeviceEntrySourceInteractor$special$$inlined$map$4(i3);
        deviceEntrySourceInteractor$special$$inlined$map$42.$this_unsafeTransform$inlined = deviceEntrySourceInteractor$special$$inlined$combine$12;
        deviceEntrySourceInteractor$special$$inlined$map$42.this$0 = this;
        VarHandle.storeStoreFence();
        SafeFlow safeFlow2 = (SafeFlow) dumpWhileCollecting(deviceEntrySourceInteractor$special$$inlined$map$42, "fingerprintWakeAndUnlockMode");
        this.fingerprintWakeAndUnlockMode = safeFlow2;
        DeviceEntrySourceInteractor$special$$inlined$filter$1 deviceEntrySourceInteractor$special$$inlined$filter$1 = new DeviceEntrySourceInteractor$special$$inlined$filter$1(i);
        deviceEntrySourceInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = safeFlow2;
        VarHandle.storeStoreFence();
        DeviceEntrySourceInteractor$special$$inlined$map$6 deviceEntrySourceInteractor$special$$inlined$map$6 = new DeviceEntrySourceInteractor$special$$inlined$map$6(i);
        deviceEntrySourceInteractor$special$$inlined$map$6.$this_unsafeTransform$inlined = deviceEntrySourceInteractor$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        DeviceEntrySourceInteractor$special$$inlined$filter$1 deviceEntrySourceInteractor$special$$inlined$filter$12 = new DeviceEntrySourceInteractor$special$$inlined$filter$1(i3);
        deviceEntrySourceInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = safeFlow;
        VarHandle.storeStoreFence();
        int i4 = 2;
        DeviceEntrySourceInteractor$special$$inlined$map$6 deviceEntrySourceInteractor$special$$inlined$map$62 = new DeviceEntrySourceInteractor$special$$inlined$map$6(i4);
        deviceEntrySourceInteractor$special$$inlined$map$62.$this_unsafeTransform$inlined = deviceEntrySourceInteractor$special$$inlined$filter$12;
        VarHandle.storeStoreFence();
        this.biometricUnlockStateOnKeyguardDismissed = (SafeFlow) dumpWhileCollecting(FlowKt.merge(deviceEntrySourceInteractor$special$$inlined$map$6, deviceEntrySourceInteractor$special$$inlined$map$62), "biometricUnlockState");
        Flow flow2 = deviceEntryFingerprintAuthInteractor.authenticationStatus;
        DeviceEntrySourceInteractor$special$$inlined$map$1 deviceEntrySourceInteractor$special$$inlined$map$14 = new DeviceEntrySourceInteractor$special$$inlined$map$1(i3);
        deviceEntrySourceInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = flow2;
        VarHandle.storeStoreFence();
        Flow flowDumpWhileCollecting4 = dumpWhileCollecting(deviceEntrySourceInteractor$special$$inlined$map$14, "deviceEntryFingerprintAuthSuccessEvents");
        this.deviceEntryFingerprintAuthWakeAndUnlockEvents = (SafeFlow) flowDumpWhileCollecting4;
        Flow authenticationStatus2 = deviceEntryFaceAuthInteractor.getAuthenticationStatus();
        DeviceEntrySourceInteractor$special$$inlined$map$1 deviceEntrySourceInteractor$special$$inlined$map$15 = new DeviceEntrySourceInteractor$special$$inlined$map$1(i4);
        deviceEntrySourceInteractor$special$$inlined$map$15.$this_unsafeTransform$inlined = authenticationStatus2;
        VarHandle.storeStoreFence();
        Flow flowDumpWhileCollecting5 = dumpWhileCollecting(Utils.Companion.sampleFilter(deviceEntrySourceInteractor$special$$inlined$map$15, FlowKt.combine(keyguardOcclusionInteractor.isKeyguardOccluded, keyguardBypassInteractor.isBypassAvailable, keyguardBypassInteractor.canBypass, DeviceEntrySourceInteractor$deviceEntryFaceAuthWakeAndUnlockEvents$3.INSTANCE), new DeviceEntrySourceInteractor$$ExternalSyntheticLambda0()), "deviceEntryFaceAuthSuccessEvents");
        this.deviceEntryFaceAuthWakeAndUnlockEvents = (SafeFlow) flowDumpWhileCollecting5;
        this.deviceEntryBiometricAuthSuccessEvents = (SafeFlow) dumpWhileCollecting(FlowKt.merge(flowDumpWhileCollecting4, flowDumpWhileCollecting5), "deviceEntryBiometricAuthSuccessEvents");
        ReadonlyStateFlow readonlyStateFlow = keyguardInteractor.biometricUnlockState;
        DeviceEntrySourceInteractor$special$$inlined$map$6 deviceEntrySourceInteractor$special$$inlined$map$63 = new DeviceEntrySourceInteractor$special$$inlined$map$6(i3);
        deviceEntrySourceInteractor$special$$inlined$map$63.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        DeviceEntrySourceInteractor$special$$inlined$map$6 deviceEntrySourceInteractor$special$$inlined$map$64 = new DeviceEntrySourceInteractor$special$$inlined$map$6(i2);
        deviceEntrySourceInteractor$special$$inlined$map$64.$this_unsafeTransform$inlined = deviceEntrySourceInteractor$special$$inlined$map$63;
        VarHandle.storeStoreFence();
        this.deviceEntryFromBiometricSource = (SafeFlow) dumpWhileCollecting(FlowKt.filterNotNull(deviceEntrySourceInteractor$special$$inlined$map$64), "deviceEntryFromBiometricSource");
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._attemptEnterDeviceFromDeviceEntryIcon = sharedFlowImplMutableSharedFlow$default;
        this.attemptEnterDeviceFromDeviceEntryIcon = sharedFlowImplMutableSharedFlow$default;
    }

    public static final BiometricUnlockMode access$biometricModeIntToObject(DeviceEntrySourceInteractor deviceEntrySourceInteractor, int i) {
        switch (i) {
            case 0:
                return BiometricUnlockMode.NONE;
            case 1:
                return BiometricUnlockMode.WAKE_AND_UNLOCK;
            case 2:
                return BiometricUnlockMode.WAKE_AND_UNLOCK_PULSING;
            case 3:
                return BiometricUnlockMode.SHOW_BOUNCER;
            case 4:
                return BiometricUnlockMode.ONLY_WAKE;
            case 5:
                return BiometricUnlockMode.UNLOCK_COLLAPSING;
            case 6:
                return BiometricUnlockMode.WAKE_AND_UNLOCK_FROM_DREAM;
            case 7:
                return BiometricUnlockMode.DISMISS_BOUNCER;
            default:
                throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid BiometricUnlockModel value: "));
        }
    }

    private static /* synthetic */ void getBiometricUnlockStateOnKeyguardDismissed$annotations() {
    }
}
