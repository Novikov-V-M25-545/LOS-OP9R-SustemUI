package com.android.systemui.biometrics.domain.interactor;

import android.content.Context;
import android.view.WindowManager;
import com.android.systemui.biometrics.data.repository.FingerprintPropertyRepositoryImpl;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.log.SideFpsLogger;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SideFpsSensorInteractor {
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 authenticationDuration;
    public final Context context;
    public final SideFpsSensorInteractor$special$$inlined$map$2 isAvailable;
    public final Flow isProlongedTouchRequiredForAuthentication;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 isSettingEnabled;
    public final SideFpsLogger logger;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 sensorLocation;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 sensorLocationForCurrentDisplay;

    public SideFpsSensorInteractor(Context context, FingerprintPropertyRepositoryImpl fingerprintPropertyRepositoryImpl, WindowManager windowManager, DisplayStateInteractor displayStateInteractor, Optional optional, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, KeyguardTransitionInteractor keyguardTransitionInteractor, SideFpsLogger sideFpsLogger) {
        this.context = context;
        this.logger = sideFpsLogger;
        boolean z = context.getResources().getBoolean(R.bool.config_restToUnlockSupported);
        DisplayStateInteractorImpl displayStateInteractorImpl = (DisplayStateInteractorImpl) displayStateInteractor;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(displayStateInteractorImpl.displayChanges, fingerprintPropertyRepositoryImpl.sensorLocations, SideFpsSensorInteractor$sensorLocationForCurrentDisplay$3.INSTANCE);
        int i = 0;
        SideFpsSensorInteractor$special$$inlined$map$1 sideFpsSensorInteractor$special$$inlined$map$1 = new SideFpsSensorInteractor$special$$inlined$map$1(i);
        sideFpsSensorInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        sideFpsSensorInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(sideFpsSensorInteractor$special$$inlined$map$1);
        this.sensorLocationForCurrentDisplay = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        ReadonlyStateFlow readonlyStateFlow = fingerprintPropertyRepositoryImpl.sensorType;
        SideFpsSensorInteractor$special$$inlined$map$2 sideFpsSensorInteractor$special$$inlined$map$2 = new SideFpsSensorInteractor$special$$inlined$map$2(i);
        sideFpsSensorInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isAvailable = sideFpsSensorInteractor$special$$inlined$map$2;
        Flow flowIsFinishedInStateWhere = keyguardTransitionInteractor.isFinishedInStateWhere(new SideFpsSensorInteractor$$ExternalSyntheticLambda0());
        int i2 = 1;
        SideFpsSensorInteractor$special$$inlined$map$1 sideFpsSensorInteractor$special$$inlined$map$12 = new SideFpsSensorInteractor$special$$inlined$map$1(i2);
        sideFpsSensorInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowIsFinishedInStateWhere;
        sideFpsSensorInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        SideFpsSensorInteractor$special$$inlined$map$2 sideFpsSensorInteractor$special$$inlined$map$22 = new SideFpsSensorInteractor$special$$inlined$map$2(i2);
        sideFpsSensorInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = sideFpsSensorInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.authenticationDuration = FlowKt.onEach(sideFpsSensorInteractor$special$$inlined$map$22, new SideFpsSensorInteractor$authenticationDuration$4(this, null));
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowKt.transformLatest(biometricSettingsRepositoryImpl.isFingerprintEnrolledAndEnabled, new SideFpsSensorInteractor$special$$inlined$flatMapLatest$1(null, optional)), new SideFpsSensorInteractor$isSettingEnabled$2(this, null));
        this.isSettingEnabled = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        this.isProlongedTouchRequiredForAuthentication = !z ? FlowKt.flowOf(Boolean.FALSE) : FlowKt.flowCombine(sideFpsSensorInteractor$special$$inlined$map$2, flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, new SideFpsSensorInteractor$isProlongedTouchRequiredForAuthentication$1(3, null));
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2 = FlowKt.flowCombine(displayStateInteractorImpl.currentRotation, flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull, SideFpsSensorInteractor$sensorLocation$3.INSTANCE);
        SideFpsSensorInteractor$special$$inlined$map$1 sideFpsSensorInteractor$special$$inlined$map$13 = new SideFpsSensorInteractor$special$$inlined$map$1(2);
        sideFpsSensorInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        sideFpsSensorInteractor$special$$inlined$map$13.this$0 = windowManager;
        VarHandle.storeStoreFence();
        this.sensorLocation = FlowKt.onEach(FlowKt.distinctUntilChanged(sideFpsSensorInteractor$special$$inlined$map$13, new SideFpsSensorInteractor$$ExternalSyntheticLambda1()), new SideFpsSensorInteractor$sensorLocation$6(this, null));
    }
}
