package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import com.android.systemui.biometrics.domain.interactor.BiometricStatusInteractorImpl;
import com.android.systemui.biometrics.domain.interactor.SideFpsSensorInteractor;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFingerprintAuthInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SideFpsProgressBarViewModel {
    public final StateFlowImpl _progress;
    public final StateFlowImpl _visible;
    public final CoroutineScope applicationScope;
    public final Context context;
    public final DozeServiceHost dozeServiceHost;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isFingerprintAuthRunning;
    public final Flow isProlongedTouchRequiredForAuthentication;
    public final ReadonlyStateFlow isVisible;
    public final KeyguardInteractor keyguardInteractor;
    public final CoroutineDispatcher mainDispatcher;
    public final SideFpsProgressBarViewModel$special$$inlined$map$1 mergedFingerprintAuthenticationStatus;
    public final PowerInteractor powerInteractor;
    public final ReadonlyStateFlow progress;
    public final Flow progressBarLength;
    public final SideFpsProgressBarViewModel$special$$inlined$map$2 progressBarLocation;
    public final int progressBarThickness;
    public final SideFpsProgressBarViewModel$special$$inlined$map$1 rotation;
    public final SideFpsSensorInteractor sfpsSensorInteractor;

    public SideFpsProgressBarViewModel(Context context, BiometricStatusInteractorImpl biometricStatusInteractorImpl, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, SideFpsSensorInteractor sideFpsSensorInteractor, DozeServiceHost dozeServiceHost, KeyguardInteractor keyguardInteractor, DisplayStateInteractor displayStateInteractor, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, PowerInteractor powerInteractor) {
        this.context = context;
        this.sfpsSensorInteractor = sideFpsSensorInteractor;
        this.dozeServiceHost = dozeServiceHost;
        this.keyguardInteractor = keyguardInteractor;
        this.mainDispatcher = coroutineDispatcher;
        this.applicationScope = coroutineScope;
        this.powerInteractor = powerInteractor;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Float.valueOf(0.0f));
        this._progress = stateFlowImplMutableStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._visible = stateFlowImplMutableStateFlow2;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.merge(biometricStatusInteractorImpl.fingerprintAcquiredStatus, deviceEntryFingerprintAuthInteractor.authenticationStatus));
        SideFpsProgressBarViewModel$special$$inlined$map$1 sideFpsProgressBarViewModel$special$$inlined$map$1 = new SideFpsProgressBarViewModel$special$$inlined$map$1(1);
        sideFpsProgressBarViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        this.mergedFingerprintAuthenticationStatus = sideFpsProgressBarViewModel$special$$inlined$map$1;
        this.isVisible = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        this.progress = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1 = sideFpsSensorInteractor.sensorLocation;
        SideFpsProgressBarViewModel$special$$inlined$map$1 sideFpsProgressBarViewModel$special$$inlined$map$12 = new SideFpsProgressBarViewModel$special$$inlined$map$1(0);
        sideFpsProgressBarViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
        VarHandle.storeStoreFence();
        this.progressBarLength = FlowKt.distinctUntilChanged(sideFpsProgressBarViewModel$special$$inlined$map$12);
        this.progressBarThickness = (int) context.getResources().getDimension(R.dimen.sfps_progress_bar_thickness);
        DisplayStateInteractorImpl displayStateInteractorImpl = (DisplayStateInteractorImpl) displayStateInteractor;
        ReadonlyStateFlow readonlyStateFlow = displayStateInteractorImpl.currentRotation;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$12 = sideFpsSensorInteractor.sensorLocation;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(readonlyStateFlow, flowKt__TransformKt$onEach$$inlined$unsafeTransform$12, SideFpsProgressBarViewModel$progressBarLocation$3.INSTANCE);
        SideFpsProgressBarViewModel$special$$inlined$map$2 sideFpsProgressBarViewModel$special$$inlined$map$2 = new SideFpsProgressBarViewModel$special$$inlined$map$2();
        sideFpsProgressBarViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        sideFpsProgressBarViewModel$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.progressBarLocation = sideFpsProgressBarViewModel$special$$inlined$map$2;
        this.isFingerprintAuthRunning = FlowKt.flowCombine(deviceEntryFingerprintAuthInteractor.isRunning, biometricStatusInteractorImpl.sfpsAuthenticationReason, new SideFpsProgressBarViewModel$isFingerprintAuthRunning$1(3, null));
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2 = FlowKt.flowCombine(displayStateInteractorImpl.currentRotation, flowKt__TransformKt$onEach$$inlined$unsafeTransform$12, SideFpsProgressBarViewModel$rotation$3.INSTANCE);
        SideFpsProgressBarViewModel$special$$inlined$map$1 sideFpsProgressBarViewModel$special$$inlined$map$13 = new SideFpsProgressBarViewModel$special$$inlined$map$1(2);
        sideFpsProgressBarViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        VarHandle.storeStoreFence();
        this.rotation = sideFpsProgressBarViewModel$special$$inlined$map$13;
        this.isProlongedTouchRequiredForAuthentication = sideFpsSensorInteractor.isProlongedTouchRequiredForAuthentication;
    }

    public final void setVisible(boolean z) {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this._visible, null);
    }
}
