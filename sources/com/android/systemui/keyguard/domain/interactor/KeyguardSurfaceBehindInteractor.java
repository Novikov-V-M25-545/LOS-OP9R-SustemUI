package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.keyguard.data.repository.KeyguardSurfaceBehindRepositoryImpl;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSurfaceBehindInteractor {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isAnimatingSurface;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 isNotificationLaunchAnimationRunningOnKeyguard;
    public final KeyguardSurfaceBehindRepositoryImpl repository;
    public final Flow viewParams;

    public KeyguardSurfaceBehindInteractor(KeyguardSurfaceBehindRepositoryImpl keyguardSurfaceBehindRepositoryImpl, Context context, KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy, SwipeToDismissInteractor swipeToDismissInteractor, NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor) {
        this.repository = keyguardSurfaceBehindRepositoryImpl;
        Edge.Companion companion = Edge.Companion;
        Edge.StateToContent stateToContentM2319create = Edge.Companion.m2319create((ContentKey) Scenes.Gone, (KeyguardState) null);
        KeyguardState keyguardState = KeyguardState.GONE;
        this.viewParams = FlowKt.distinctUntilChanged(FlowKt.combine(keyguardTransitionInteractor.isInTransition(stateToContentM2319create, Edge.Companion.create$default(null, keyguardState, 1)), FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(keyguardState)), notificationLaunchAnimationInteractor.repository.isLaunchAnimationRunning, new KeyguardSurfaceBehindInteractor$viewParams$1(lazy, context, swipeToDismissInteractor, null)));
        SafeFlow safeFlowSample = com.android.systemui.util.kotlin.FlowKt.sample(notificationLaunchAnimationInteractor.repository.isLaunchAnimationRunning, FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(keyguardState)), KeyguardSurfaceBehindInteractor$isNotificationLaunchAnimationRunningOnKeyguard$3.INSTANCE);
        KeyguardSurfaceBehindInteractor$special$$inlined$map$1 keyguardSurfaceBehindInteractor$special$$inlined$map$1 = new KeyguardSurfaceBehindInteractor$special$$inlined$map$1();
        keyguardSurfaceBehindInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = safeFlowSample;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(keyguardSurfaceBehindInteractor$special$$inlined$map$1, new KeyguardSurfaceBehindInteractor$isNotificationLaunchAnimationRunningOnKeyguard$5(2, null));
        this.isNotificationLaunchAnimationRunningOnKeyguard = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        this.isAnimatingSurface = FlowKt.flowCombine(keyguardSurfaceBehindRepositoryImpl.isAnimatingSurface, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, new KeyguardSurfaceBehindInteractor$isAnimatingSurface$1(3, null));
    }
}
