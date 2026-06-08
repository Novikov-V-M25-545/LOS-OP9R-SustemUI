package com.android.systemui.keyguard.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.DeviceProvisioningInteractor;
import com.android.systemui.util.kotlin.Utils;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.DistinctFlowImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__DistinctKt;
import kotlinx.coroutines.flow.FlowKt__DistinctKt$$ExternalSyntheticLambda1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerLockscreenVisibilityInteractor {
    public static final Set keyguardScenes = ArraysKt.toSet(new SceneKey[]{Scenes.Lockscreen, Scenes.Communal, Scenes.Dream, Scenes.Occluded});
    public static final Set shadeScenes = ArraysKt.toSet(new SceneKey[]{Scenes.Shade, Scenes.QuickSettings});
    public final Flow aodVisibility;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 defaultSurfaceBehindVisibility;
    public final WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 goneToLockscreenLsVisibility;
    public final Lazy isDeviceEnteredDirectly$delegate;
    public final Lazy isDeviceNotEnteredDirectly$delegate;
    public final DistinctFlowImpl lockscreenVisibility;
    public final WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$2 lockscreenVisibilityLegacy;
    public final Flow lockscreenVisibilityWithScenes;
    public final Flow surfaceBehindVisibility;
    public final Flow transitionSpecificSurfaceBehindVisibility;
    public final Flow usingKeyguardGoingAwayAnimation;

    public WindowManagerLockscreenVisibilityInteractor(KeyguardInteractor keyguardInteractor, KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardSurfaceBehindInteractor keyguardSurfaceBehindInteractor, FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor, FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor, FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor, NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor, dagger.Lazy lazy, dagger.Lazy lazy2, KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, dagger.Lazy lazy3, PowerInteractor powerInteractor) {
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.GONE;
        this.defaultSurfaceBehindVisibility = FlowKt.flowCombine(FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(keyguardState)), keyguardWakeDirectlyToGoneInteractor.canWakeDirectlyToGone, new WindowManagerLockscreenVisibilityInteractor$defaultSurfaceBehindVisibility$1(3, null));
        this.transitionSpecificSurfaceBehindVisibility = FlowKt.distinctUntilChanged(FlowKt.transformLatest(keyguardTransitionInteractor.startedKeyguardTransitionStep, new WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$1(null, fromLockscreenTransitionInteractor, fromPrimaryBouncerTransitionInteractor, fromAlternateBouncerTransitionInteractor)));
        final int i = 0;
        WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0 windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0 = new WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0(i);
        windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0.f$0 = lazy2;
        VarHandle.storeStoreFence();
        this.isDeviceEnteredDirectly$delegate = LazyKt__LazyJVMKt.lazy(windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0);
        final int i2 = 1;
        WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0 windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda02 = new WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda0(i2);
        windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.isDeviceNotEnteredDirectly$delegate = LazyKt__LazyJVMKt.lazy(windowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda02);
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.transformLatest(keyguardTransitionInteractor.isInTransition, new WindowManagerLockscreenVisibilityInteractor$special$$inlined$flatMapLatest$2(this, null)));
        this.surfaceBehindVisibility = flowDistinctUntilChanged;
        Edge.Companion companion = Edge.Companion;
        this.usingKeyguardGoingAwayAnimation = FlowKt.distinctUntilChanged(FlowKt.combine(keyguardTransitionInteractor.isInTransition(Edge.Companion.m2319create((ContentKey) sceneKey, (KeyguardState) null), Edge.Companion.create$default(null, keyguardState, 1)), FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(keyguardState)), keyguardSurfaceBehindInteractor.isAnimatingSurface, notificationLaunchAnimationInteractor.repository.isLaunchAnimationRunning, new WindowManagerLockscreenVisibilityInteractor$usingKeyguardGoingAwayAnimation$2(5, null)));
        StateFlow stateFlow = powerInteractor.detailedWakefulness;
        Function1 function1 = new Function1() { // from class: com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(((WakefulnessModel) obj).isAwake());
                    default:
                        Boolean bool = (Boolean) ((Pair) obj).getFirst();
                        bool.booleanValue();
                        return bool;
                }
            }
        };
        FlowKt__DistinctKt$$ExternalSyntheticLambda1 flowKt__DistinctKt$$ExternalSyntheticLambda1 = FlowKt__DistinctKt.defaultAreEquivalent;
        DistinctFlowImpl distinctFlowImplDistinctUntilChangedBy$FlowKt__DistinctKt = FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(stateFlow, function1, flowKt__DistinctKt$$ExternalSyntheticLambda1);
        WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1(i);
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = distinctFlowImplDistinctUntilChangedBy$FlowKt__DistinctKt;
        VarHandle.storeStoreFence();
        this.goneToLockscreenLsVisibility = windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1;
        this.lockscreenVisibilityWithScenes = LatestConflatedKt.flatMapLatestConflated(((DeviceProvisioningInteractor) lazy3.get()).isDeviceProvisioned, new WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1(lazy, keyguardWakeDirectlyToGoneInteractor, this, null));
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(keyguardTransitionInteractor.currentKeyguardState, keyguardTransitionInteractor.startedStepWithPrecedingStep, keyguardWakeDirectlyToGoneInteractor.canWakeDirectlyToGone, flowDistinctUntilChanged, new WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityLegacy$1(5, Utils.Companion, Utils.Companion.class, "toQuad", "toQuad(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/android/systemui/util/kotlin/Quad;", 4));
        WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$2 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$2();
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2.$transitionRepository$inlined = keyguardTransitionRepositoryImpl;
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2.$deviceEntryInteractor$inlined = lazy2;
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2.$keyguardInteractor$inlined = keyguardInteractor;
        VarHandle.storeStoreFence();
        this.lockscreenVisibilityLegacy = windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2;
        this.lockscreenVisibility = FlowKt__DistinctKt.distinctUntilChangedBy$FlowKt__DistinctKt(windowManagerLockscreenVisibilityInteractor$special$$inlined$map$2, new Function1() { // from class: com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(((WakefulnessModel) obj).isAwake());
                    default:
                        Boolean bool = (Boolean) ((Pair) obj).getFirst();
                        bool.booleanValue();
                        return bool;
                }
            }
        }, flowKt__DistinctKt$$ExternalSyntheticLambda1);
        MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(KeyguardState.AOD);
        WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$12 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1(4);
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = transitionValueFlow;
        VarHandle.storeStoreFence();
        this.aodVisibility = FlowKt.distinctUntilChanged(windowManagerLockscreenVisibilityInteractor$special$$inlined$map$12);
    }
}
