package com.android.systemui.keyguard.domain.interactor;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Lazy $sceneInteractor;
    final /* synthetic */ KeyguardWakeDirectlyToGoneInteractor $wakeToGoneInteractor;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ WindowManagerLockscreenVisibilityInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ WindowManagerLockscreenVisibilityInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor, Continuation continuation) {
            super(2, continuation);
            this.this$0 = windowManagerLockscreenVisibilityInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ObservableTransitionState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ObservableTransitionState observableTransitionState = (ObservableTransitionState) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (observableTransitionState instanceof ObservableTransitionState.Idle) {
                Set set = WindowManagerLockscreenVisibilityInteractor.keyguardScenes;
                ObservableTransitionState.Idle idle = (ObservableTransitionState.Idle) observableTransitionState;
                SceneKey sceneKey = idle.currentScene;
                if (set.contains(sceneKey)) {
                    return FlowKt.flowOf(new Pair(Boolean.TRUE, "Idle on keyguard scene"));
                }
                if (idle.currentOverlays.contains(Overlays.Bouncer)) {
                    return FlowKt.flowOf(new Pair(Boolean.TRUE, "Idle w/ bouncer showing"));
                }
                if (!WindowManagerLockscreenVisibilityInteractor.shadeScenes.contains(sceneKey)) {
                    return FlowKt.flowOf(new Pair(Boolean.FALSE, "Idle on non-keyguard scene"));
                }
                Flow flow = (Flow) this.this$0.isDeviceNotEnteredDirectly$delegate.getValue();
                WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$1 windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$1 = new WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$1(0);
                windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flow;
                VarHandle.storeStoreFence();
                return windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$1;
            }
            if (observableTransitionState instanceof ObservableTransitionState.Transition.ChangeScene) {
                Set set2 = WindowManagerLockscreenVisibilityInteractor.keyguardScenes;
                ObservableTransitionState.Transition.ChangeScene changeScene = (ObservableTransitionState.Transition.ChangeScene) observableTransitionState;
                SceneKey sceneKey2 = changeScene.fromScene;
                if (set2.contains(sceneKey2)) {
                    return FlowKt.flowOf(new Pair(Boolean.TRUE, "ChangeScene *from* keyguard scene"));
                }
                if (changeScene.currentOverlays.contains(Overlays.Bouncer)) {
                    return FlowKt.flowOf(new Pair(Boolean.TRUE, "ChangeScene while bouncer showing"));
                }
                if (Intrinsics.areEqual(sceneKey2, Scenes.Gone) && Intrinsics.areEqual(changeScene.toScene, Scenes.Lockscreen)) {
                    return this.this$0.goneToLockscreenLsVisibility;
                }
                Flow flow2 = (Flow) this.this$0.isDeviceNotEnteredDirectly$delegate.getValue();
                WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$1 windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$12 = new WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$1(1);
                windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$12.$this_unsafeTransform$inlined = flow2;
                VarHandle.storeStoreFence();
                return windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$1$invokeSuspend$$inlined$map$12;
            }
            if (!(observableTransitionState instanceof ObservableTransitionState.Transition.OverlayTransition)) {
                throw new NoWhenBranchMatchedException();
            }
            ObservableTransitionState.Transition.OverlayTransition overlayTransition = (ObservableTransitionState.Transition.OverlayTransition) observableTransitionState;
            if (WindowManagerLockscreenVisibilityInteractor.keyguardScenes.contains(overlayTransition.currentScene)) {
                return FlowKt.flowOf(new Pair(Boolean.TRUE, "keyguard underneath overlays"));
            }
            ContentKey contentKey = overlayTransition.fromContent;
            OverlayKey overlayKey = Overlays.Bouncer;
            if (Intrinsics.areEqual(contentKey, overlayKey)) {
                return FlowKt.flowOf(new Pair(Boolean.TRUE, "animating away bouncer"));
            }
            if (Intrinsics.areEqual(overlayTransition.toContent, overlayKey)) {
                return FlowKt.flowOf(new Pair(Boolean.TRUE, "animating in bouncer"));
            }
            SafeFlow safeFlow = overlayTransition.currentOverlays;
            WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1(2);
            windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = safeFlow;
            VarHandle.storeStoreFence();
            return windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass4 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        public AnonymousClass4() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Boolean bool = (Boolean) obj2;
            bool.booleanValue();
            return new Pair((Pair) obj, bool);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1(Lazy lazy, KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, WindowManagerLockscreenVisibilityInteractor windowManagerLockscreenVisibilityInteractor, Continuation continuation) {
        super(2, continuation);
        this.$sceneInteractor = lazy;
        this.$wakeToGoneInteractor = keyguardWakeDirectlyToGoneInteractor;
        this.this$0 = windowManagerLockscreenVisibilityInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1 windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1 = new WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1(this.$sceneInteractor, this.$wakeToGoneInteractor, this.this$0, continuation);
        windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1.Z$0 = ((Boolean) obj).booleanValue();
        return windowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((WindowManagerLockscreenVisibilityInteractor$lockscreenVisibilityWithScenes$1) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!z) {
            return FlowKt.flowOf(new Pair(Boolean.FALSE, "device is not provisioned"));
        }
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(LatestConflatedKt.flatMapLatestConflated(((SceneInteractor) this.$sceneInteractor.get()).transitionState, new AnonymousClass1(this.this$0, null)), this.$wakeToGoneInteractor.canWakeDirectlyToGone, AnonymousClass4.INSTANCE);
        WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1 = new WindowManagerLockscreenVisibilityInteractor$special$$inlined$map$1(3);
        windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        VarHandle.storeStoreFence();
        return windowManagerLockscreenVisibilityInteractor$special$$inlined$map$1;
    }
}
