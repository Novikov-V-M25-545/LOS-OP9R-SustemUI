package com.android.systemui.window.domain.interactor;

import android.content.res.Resources;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.window.data.repository.WindowRootViewBlurRepositoryImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowRootViewBlurInteractor {
    public final ReadonlyStateFlow blurRadiusRequestedByShade;
    public final ReadonlyStateFlow blurScaleRequestedByShade;
    public final CommunalInteractor communalInteractor;
    public final StateFlow isBlurCurrentlySupported;
    public final boolean isBlurredWallpaperSupported;
    public final ReadonlyStateFlow isPrimaryBouncerVisible;
    public final ReadonlyStateFlow isTrackingShadeMotion;
    public final WindowRootViewBlurRepositoryImpl repository;

    public WindowRootViewBlurInteractor(CoroutineScope coroutineScope, Resources resources, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CommunalInteractor communalInteractor, WindowRootViewBlurRepositoryImpl windowRootViewBlurRepositoryImpl) {
        this.communalInteractor = communalInteractor;
        this.repository = windowRootViewBlurRepositoryImpl;
        ReadonlyStateFlow readonlyStateFlow = keyguardInteractor.primaryBouncerShowing;
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.PRIMARY_BOUNCER);
        WindowRootViewBlurInteractor$special$$inlined$map$1 windowRootViewBlurInteractor$special$$inlined$map$1 = new WindowRootViewBlurInteractor$special$$inlined$map$1();
        windowRootViewBlurInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        this.isPrimaryBouncerVisible = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlow, FlowKt.distinctUntilChanged(windowRootViewBlurInteractor$special$$inlined$map$1), new WindowRootViewBlurInteractor$isPrimaryBouncerVisible$2(3, null)), coroutineScope, SharingStarted.Companion.Eagerly, Boolean.FALSE);
        this.isBlurCurrentlySupported = windowRootViewBlurRepositoryImpl.isBlurSupported;
        this.isBlurredWallpaperSupported = resources.getBoolean(R.bool.config_supportBlurredWallpaper);
        this.blurRadiusRequestedByShade = new ReadonlyStateFlow(windowRootViewBlurRepositoryImpl.blurRequestedByShade);
        this.blurScaleRequestedByShade = new ReadonlyStateFlow(windowRootViewBlurRepositoryImpl.scaleRequestedByShade);
        this.isTrackingShadeMotion = new ReadonlyStateFlow(windowRootViewBlurRepositoryImpl.trackingShadeMotion);
    }

    public final void setTrackingShadeMotion(boolean z) {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this.repository.trackingShadeMotion, null);
    }
}
