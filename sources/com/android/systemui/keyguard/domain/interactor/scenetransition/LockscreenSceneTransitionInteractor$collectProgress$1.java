package com.android.systemui.keyguard.domain.interactor.scenetransition;

import com.android.compose.animation.scene.ObservableTransitionState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LockscreenSceneTransitionInteractor$collectProgress$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ObservableTransitionState.Transition $transition;
    int label;
    final /* synthetic */ LockscreenSceneTransitionInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$collectProgress$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LockscreenSceneTransitionInteractor this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0091 A[ORIG_RETURN, RETURN] */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                int r0 = r5.$r8$classId
                switch(r0) {
                    case 0: goto L98;
                    default: goto L5;
                }
            L5:
                com.android.systemui.util.kotlin.WithPrev r6 = (com.android.systemui.util.kotlin.WithPrev) r6
                com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor r5 = r5.this$0
                java.lang.Object r0 = r6.previousValue
                com.android.compose.animation.scene.ObservableTransitionState r0 = (com.android.compose.animation.scene.ObservableTransitionState) r0
                java.lang.Object r6 = r6.newValue
                com.android.compose.animation.scene.ObservableTransitionState r6 = (com.android.compose.animation.scene.ObservableTransitionState) r6
                boolean r1 = r6 instanceof com.android.compose.animation.scene.ObservableTransitionState.Idle
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                if (r1 == 0) goto L82
                com.android.compose.animation.scene.ObservableTransitionState$Idle r6 = (com.android.compose.animation.scene.ObservableTransitionState.Idle) r6
                java.util.UUID r1 = r5.currentTransitionId
                if (r1 != 0) goto L1e
                goto L7b
            L1e:
                boolean r1 = r0 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition
                if (r1 != 0) goto L23
                goto L7b
            L23:
                java.util.Set r1 = r6.currentOverlays
                com.android.compose.animation.scene.SceneKey r3 = r6.currentScene
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                com.android.compose.animation.scene.ObservableTransitionState$Transition r0 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r0
                com.android.compose.animation.scene.ContentKey r4 = r0.toContent
                com.android.compose.animation.scene.ContentKey r0 = r0.fromContent
                boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                if (r1 == 0) goto L3c
                if (r0 != 0) goto L3c
                goto L46
            L3c:
                java.util.Set r6 = r6.currentOverlays
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                boolean r6 = kotlin.collections.CollectionsKt.contains(r6, r4)
                if (r6 == 0) goto L4f
            L46:
                java.lang.Object r5 = r5.finishCurrentTransition(r7)
                kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                if (r5 != r6) goto L7b
                goto L7c
            L4f:
                com.android.compose.animation.scene.SceneKey r6 = com.android.systemui.scene.shared.model.Scenes.Lockscreen
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
                if (r6 == 0) goto L70
                com.android.systemui.keyguard.data.repository.LockscreenSceneTransitionRepository r6 = r5.repository
                kotlinx.coroutines.flow.StateFlowImpl r6 = r6.nextLockscreenTargetState
                java.lang.Object r6 = r6.getValue()
                com.android.systemui.keyguard.shared.model.KeyguardState r6 = (com.android.systemui.keyguard.shared.model.KeyguardState) r6
                if (r6 != 0) goto L72
                com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor r6 = r5.transitionInteractor
                kotlinx.coroutines.flow.StateFlow r6 = r6.startedKeyguardTransitionStep
                java.lang.Object r6 = r6.getValue()
                com.android.systemui.keyguard.shared.model.TransitionStep r6 = (com.android.systemui.keyguard.shared.model.TransitionStep) r6
                com.android.systemui.keyguard.shared.model.KeyguardState r6 = r6.from
                goto L72
            L70:
                com.android.systemui.keyguard.shared.model.KeyguardState r6 = com.android.systemui.keyguard.shared.model.KeyguardState.UNDEFINED
            L72:
                java.lang.Object r5 = r5.finishReversedTransitionTo(r6, r7)
                kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                if (r5 != r6) goto L7b
                goto L7c
            L7b:
                r5 = r2
            L7c:
                kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                if (r5 != r6) goto L91
            L80:
                r2 = r5
                goto L91
            L82:
                boolean r0 = r6 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition
                if (r0 == 0) goto L92
                com.android.compose.animation.scene.ObservableTransitionState$Transition r6 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r6
                java.lang.Object r5 = com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.access$handleTransition(r6, r5, r7)
                kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                if (r5 != r6) goto L91
                goto L80
            L91:
                return r2
            L92:
                kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                r5.<init>()
                throw r5
            L98:
                java.lang.Number r6 = (java.lang.Number) r6
                float r6 = r6.floatValue()
                com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor r5 = r5.this$0
                java.util.UUID r0 = r5.currentTransitionId
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                if (r0 != 0) goto La7
                goto Lbb
            La7:
                com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r5 = r5.internalTransitionInteractor
                r2 = 0
                r3 = 1065353216(0x3f800000, float:1.0)
                float r6 = kotlin.ranges.RangesKt.coerceIn(r6, r2, r3)
                com.android.systemui.keyguard.shared.model.TransitionState r2 = com.android.systemui.keyguard.shared.model.TransitionState.RUNNING
                java.lang.Object r5 = r5.updateTransition(r0, r6, r2, r7)
                kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                if (r5 != r6) goto Lbb
                goto Lbc
            Lbb:
                r5 = r1
            Lbc:
                kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                if (r5 != r6) goto Lc1
                r1 = r5
            Lc1:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$collectProgress$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenSceneTransitionInteractor$collectProgress$1(ObservableTransitionState.Transition transition, LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor, Continuation continuation) {
        super(2, continuation);
        this.$transition = transition;
        this.this$0 = lockscreenSceneTransitionInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LockscreenSceneTransitionInteractor$collectProgress$1(this.$transition, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LockscreenSceneTransitionInteractor$collectProgress$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SafeFlow safeFlow = this.$transition.progress;
            LockscreenSceneTransitionInteractor lockscreenSceneTransitionInteractor = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = lockscreenSceneTransitionInteractor;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (safeFlow.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
