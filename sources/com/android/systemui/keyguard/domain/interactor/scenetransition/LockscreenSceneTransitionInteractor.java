package com.android.systemui.keyguard.domain.interactor.scenetransition;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.data.repository.LockscreenSceneTransitionRepository;
import com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenSceneTransitionInteractor implements CoreStartable {
    public CoroutineScope applicationScope;
    public UUID currentTransitionId;
    public InternalKeyguardTransitionInteractor internalTransitionInteractor;
    public Job progressJob;
    public LockscreenSceneTransitionRepository repository;
    public SceneInteractor sceneInteractor;
    public KeyguardTransitionInteractor transitionInteractor;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishCurrentTransition$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return LockscreenSceneTransitionInteractor.this.finishCurrentTransition(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishReversedTransitionTo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06981 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C06981(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return LockscreenSceneTransitionInteractor.this.finishReversedTransitionTo(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06991 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C06991(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return LockscreenSceneTransitionInteractor.this.startTransition(null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cc, code lost:
    
        if (r2 != r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012e, code lost:
    
        if (r2 != r6) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$handleTransition(com.android.compose.animation.scene.ObservableTransitionState.Transition r21, com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.access$handleTransition(com.android.compose.animation.scene.ObservableTransitionState$Transition, com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object finishCurrentTransition(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishCurrentTransition$1 r0 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishCurrentTransition$1 r0 = new com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishCurrentTransition$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L46
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r6 = r5.internalTransitionInteractor
            java.util.UUID r2 = r5.currentTransitionId
            r2.getClass()
            com.android.systemui.keyguard.shared.model.TransitionState r4 = com.android.systemui.keyguard.shared.model.TransitionState.FINISHED
            r0.label = r3
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.Object r6 = r6.updateTransition(r2, r3, r4, r0)
            if (r6 != r1) goto L46
            return r1
        L46:
            r5.resetTransitionData$1()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.finishCurrentTransition(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x008c, code lost:
    
        if (r0.updateTransition(r14, 1.0f, r15, r1) == r2) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object finishReversedTransitionTo(com.android.systemui.keyguard.shared.model.KeyguardState r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r0 = r13.internalTransitionInteractor
            boolean r1 = r15 instanceof com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.C06981
            if (r1 == 0) goto L15
            r1 = r15
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishReversedTransitionTo$1 r1 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.C06981) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishReversedTransitionTo$1 r1 = new com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$finishReversedTransitionTo$1
            r1.<init>(r15)
        L1a:
            java.lang.Object r15 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L4d
            if (r3 == r5) goto L3d
            if (r3 != r4) goto L35
            java.lang.Object r14 = r1.L$1
            com.android.systemui.keyguard.shared.model.TransitionInfo r14 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r14
            java.lang.Object r14 = r1.L$0
            com.android.systemui.keyguard.shared.model.KeyguardState r14 = (com.android.systemui.keyguard.shared.model.KeyguardState) r14
            kotlin.ResultKt.throwOnFailure(r15)
            goto L8f
        L35:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3d:
            java.lang.Object r14 = r1.L$2
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor r14 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor) r14
            java.lang.Object r3 = r1.L$1
            com.android.systemui.keyguard.shared.model.TransitionInfo r3 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r3
            java.lang.Object r3 = r1.L$0
            com.android.systemui.keyguard.shared.model.KeyguardState r3 = (com.android.systemui.keyguard.shared.model.KeyguardState) r3
            kotlin.ResultKt.throwOnFailure(r15)
            goto L73
        L4d:
            kotlin.ResultKt.throwOnFailure(r15)
            com.android.systemui.keyguard.shared.model.TransitionInfo r7 = new com.android.systemui.keyguard.shared.model.TransitionInfo
            com.android.systemui.keyguard.shared.model.TransitionInfo r15 = r0.currentTransitionInfoInternal$frameworks__base__packages__SystemUI__android_common__SystemUI_core()
            com.android.systemui.keyguard.shared.model.KeyguardState r9 = r15.to
            r11 = 0
            com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r12 = com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled.REVERSE
            java.lang.String r8 = "LockscreenSceneTransitionInteractor"
            r10 = r14
            r7.<init>(r8, r9, r10, r11, r12)
            r1.L$0 = r6
            r1.L$1 = r6
            r1.L$2 = r13
            r1.label = r5
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl r14 = r0.repository
            java.lang.Object r15 = r14.startTransition(r7, r1)
            if (r15 != r2) goto L72
            goto L8e
        L72:
            r14 = r13
        L73:
            java.util.UUID r15 = (java.util.UUID) r15
            r14.currentTransitionId = r15
            java.util.UUID r14 = r13.currentTransitionId
            r14.getClass()
            com.android.systemui.keyguard.shared.model.TransitionState r15 = com.android.systemui.keyguard.shared.model.TransitionState.FINISHED
            r1.L$0 = r6
            r1.L$1 = r6
            r1.L$2 = r6
            r1.label = r4
            r3 = 1065353216(0x3f800000, float:1.0)
            java.lang.Object r14 = r0.updateTransition(r14, r3, r15, r1)
            if (r14 != r2) goto L8f
        L8e:
            return r2
        L8f:
            r13.resetTransitionData$1()
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.finishReversedTransitionTo(com.android.systemui.keyguard.shared.model.KeyguardState, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onSceneAboutToChange(SceneKey sceneKey, Object obj) {
        if (!Intrinsics.areEqual(sceneKey, Scenes.Lockscreen) || obj == null) {
            return;
        }
        if (!(obj instanceof KeyguardState)) {
            throw new IllegalArgumentException("Lockscreen sceneState needs to be a KeyguardState.");
        }
        this.repository.nextLockscreenTargetState.updateState(null, obj);
    }

    public final void resetTransitionData$1() {
        Job job = this.progressJob;
        if (job != null) {
            job.cancel(null);
        }
        this.progressJob = null;
        this.currentTransitionId = null;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.sceneInteractor.onSceneAboutToChangeListener.add(this);
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new LockscreenSceneTransitionInteractor$listenForSceneTransitionProgress$1(this, null), 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.C06991
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransition$1 r0 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.C06991) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransition$1 r0 = new com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor$startTransition$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$1
            com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor r4 = (com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor) r4
            java.lang.Object r5 = r0.L$0
            com.android.systemui.keyguard.shared.model.TransitionInfo r5 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L53
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.UUID r6 = r4.currentTransitionId
            if (r6 == 0) goto L41
            r4.resetTransitionData$1()
        L41:
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r6 = r4.internalTransitionInteractor
            r2 = 0
            r0.L$0 = r2
            r0.L$1 = r4
            r0.label = r3
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl r6 = r6.repository
            java.lang.Object r6 = r6.startTransition(r5, r0)
            if (r6 != r1) goto L53
            return r1
        L53:
            java.util.UUID r6 = (java.util.UUID) r6
            r4.currentTransitionId = r6
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.scenetransition.LockscreenSceneTransitionInteractor.startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object transitionKtfTo(KeyguardState keyguardState, Continuation continuation) {
        TransitionStep transitionStep = (TransitionStep) this.transitionInteractor.transitionState.getValue();
        KeyguardState keyguardState2 = transitionStep.to;
        Unit unit = Unit.INSTANCE;
        if (keyguardState2 == keyguardState && transitionStep.transitionState == TransitionState.FINISHED) {
            resetTransitionData$1();
            return unit;
        }
        if (keyguardState == null || keyguardState2 == keyguardState) {
            Object objFinishCurrentTransition = finishCurrentTransition(continuation);
            if (objFinishCurrentTransition == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objFinishCurrentTransition;
            }
        } else {
            Object objFinishReversedTransitionTo = finishReversedTransitionTo(keyguardState, continuation);
            if (objFinishReversedTransitionTo == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objFinishReversedTransitionTo;
            }
        }
        return unit;
    }
}
