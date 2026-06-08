package com.android.systemui.statusbar.domain.interactor;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardSurfaceBehindInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarKeyguardViewManagerInteractor {
    public final DistinctFlowImpl keyguardViewOcclusionState;
    public final StatusBarKeyguardViewManagerInteractor$special$$inlined$map$2 notifyKeyguardStateControllerKeyguardWillBeShowing;
    public final StatusBarKeyguardViewManagerInteractor$special$$inlined$map$2 occlusionStateFromFinishedStep;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 occlusionStateFromStartedStep;

    public StatusBarKeyguardViewManagerInteractor(KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, PowerInteractor powerInteractor, WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor, KeyguardSurfaceBehindInteractor keyguardSurfaceBehindInteractor, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor) {
        StateFlow stateFlow = keyguardTransitionInteractor.startedKeyguardTransitionStep;
        StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1 statusBarKeyguardViewManagerInteractor$special$$inlined$map$1 = new StatusBarKeyguardViewManagerInteractor$special$$inlined$map$1();
        statusBarKeyguardViewManagerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        statusBarKeyguardViewManagerInteractor$special$$inlined$map$1.$powerInteractor$inlined = powerInteractor;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(statusBarKeyguardViewManagerInteractor$special$$inlined$map$1);
        this.occlusionStateFromStartedStep = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        SceneKey sceneKey = Scenes.Communal;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(KeyguardState.GONE)), keyguardTransitionInteractor.isFinishedIn(KeyguardState.OCCLUDED), keyguardOcclusionInteractor.isShowWhenLockedActivityOnTop, StatusBarKeyguardViewManagerInteractor$occlusionStateFromFinishedStep$3.INSTANCE);
        StatusBarKeyguardViewManagerInteractor$special$$inlined$map$2 statusBarKeyguardViewManagerInteractor$special$$inlined$map$2 = new StatusBarKeyguardViewManagerInteractor$special$$inlined$map$2(0);
        statusBarKeyguardViewManagerInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        VarHandle.storeStoreFence();
        this.occlusionStateFromFinishedStep = statusBarKeyguardViewManagerInteractor$special$$inlined$map$2;
        this.keyguardViewOcclusionState = FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(FlowKt.merge(flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull, statusBarKeyguardViewManagerInteractor$special$$inlined$map$2), new StatusBarKeyguardViewManagerInteractor$$ExternalSyntheticLambda0(), FlowKt__DistinctKt.defaultAreEquivalent);
        FlowKt.distinctUntilChanged(FlowKt.flowCombine(windowManagerLockscreenVisibilityInteractor.lockscreenVisibility, keyguardSurfaceBehindInteractor.isAnimatingSurface, new StatusBarKeyguardViewManagerInteractor$keyguardViewVisibility$1(3, null)));
        SharedFlowImpl sharedFlowImpl = keyguardServiceShowLockscreenInteractor.showNowEvents;
        StatusBarKeyguardViewManagerInteractor$special$$inlined$map$2 statusBarKeyguardViewManagerInteractor$special$$inlined$map$22 = new StatusBarKeyguardViewManagerInteractor$special$$inlined$map$2(1);
        statusBarKeyguardViewManagerInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = sharedFlowImpl;
        VarHandle.storeStoreFence();
        this.notifyKeyguardStateControllerKeyguardWillBeShowing = statusBarKeyguardViewManagerInteractor$special$$inlined$map$22;
    }
}
