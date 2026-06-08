package com.android.systemui.biometrics.ui.viewmodel;

import com.android.keyguard.logging.DeviceEntryIconLogger;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.keyguard.ui.viewmodel.DeviceEntryIconViewModel;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.statusbar.phone.SystemUIDialogManager;
import com.android.systemui.statusbar.phone.SystemUIDialogManagerExtKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryUdfpsTouchOverlayViewModel implements UdfpsTouchOverlayViewModel {
    public final Flow shouldHandleTouches;

    public DeviceEntryUdfpsTouchOverlayViewModel(DeviceEntryIconViewModel deviceEntryIconViewModel, AlternateBouncerInteractor alternateBouncerInteractor, Lazy lazy, SystemUIDialogManager systemUIDialogManager, DeviceEntryIconLogger deviceEntryIconLogger) {
        ReadonlyStateFlow readonlyStateFlow = deviceEntryIconViewModel.deviceEntryViewAlpha;
        DeviceEntryUdfpsTouchOverlayViewModel$special$$inlined$map$1 deviceEntryUdfpsTouchOverlayViewModel$special$$inlined$map$1 = new DeviceEntryUdfpsTouchOverlayViewModel$special$$inlined$map$1();
        deviceEntryUdfpsTouchOverlayViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.shouldHandleTouches = FlowKt.distinctUntilChanged(FlowKt.combine(FlowKt.distinctUntilChanged(deviceEntryUdfpsTouchOverlayViewModel$special$$inlined$map$1), alternateBouncerInteractor.isVisible, SystemUIDialogManagerExtKt.getHideAffordancesRequest(systemUIDialogManager), deviceEntryIconViewModel.transitioningToDozing, ((SecureLockDeviceInteractor) lazy.get()).shouldListenForBiometricAuth, new DeviceEntryUdfpsTouchOverlayViewModel$shouldHandleTouches$1(deviceEntryIconLogger, null)));
    }

    @Override // com.android.systemui.biometrics.ui.viewmodel.UdfpsTouchOverlayViewModel
    public final Flow getShouldHandleTouches() {
        return this.shouldHandleTouches;
    }
}
