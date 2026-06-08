package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import android.util.Log;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor$special$$inlined$map$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TransitionInteractor {
    public final KeyguardState fromState;
    public final KeyguardInteractor keyguardInteractor;
    public final KeyguardOcclusionInteractor keyguardOcclusionInteractor;
    public final String name;
    public final PowerInteractor powerInteractor;
    public final KeyguardTransitionInteractor transitionInteractor;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForSleepTransition$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements FlowCollector {
        public /* synthetic */ Function1 $modeOnCanceledFromStartedStep;
        public /* synthetic */ TransitionInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ((Boolean) obj).getClass();
            Function1 function1 = this.$modeOnCanceledFromStartedStep;
            TransitionInteractor transitionInteractor = this.this$0;
            Object objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(transitionInteractor, (KeyguardState) transitionInteractor.keyguardInteractor.asleepKeyguardState.$$delegate_0.getValue(), null, (TransitionModeOnCanceled) function1.invoke(transitionInteractor.transitionInteractor.startedKeyguardTransitionStep.getValue()), "Sleep transition triggered", continuation, 2);
            return objStartTransitionTo$default == CoroutineSingletons.COROUTINE_SUSPENDED ? objStartTransitionTo$default : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ KeyguardInteractor $keyguardInteractor;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01521 implements FlowCollector {
            public /* synthetic */ TransitionInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit$1(continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit$1(kotlin.coroutines.Continuation r11) {
                /*
                    r10 = this;
                    com.android.systemui.keyguard.domain.interactor.TransitionInteractor r0 = r10.this$0
                    boolean r1 = r11 instanceof com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1$emit$1
                    if (r1 == 0) goto L16
                    r1 = r11
                    com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1$emit$1 r1 = (com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L16
                    int r2 = r2 - r3
                    r1.label = r2
                L14:
                    r7 = r1
                    goto L1c
                L16:
                    com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1$emit$1 r1 = new com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1$emit$1
                    r1.<init>(r10, r11)
                    goto L14
                L1c:
                    java.lang.Object r11 = r7.result
                    kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r7.label
                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                    r3 = 2
                    r4 = 1
                    r5 = 0
                    if (r2 == 0) goto L4d
                    if (r2 == r4) goto L45
                    if (r2 != r3) goto L3d
                    java.lang.Object r10 = r7.L$2
                    com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r10 = (com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled) r10
                    java.lang.Object r10 = r7.L$1
                    com.android.systemui.keyguard.shared.model.TransitionStep r10 = (com.android.systemui.keyguard.shared.model.TransitionStep) r10
                    java.lang.Object r10 = r7.L$0
                    com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel r10 = (com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel) r10
                    kotlin.ResultKt.throwOnFailure(r11)
                    return r9
                L3d:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L45:
                    java.lang.Object r2 = r7.L$0
                    com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel r2 = (com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel) r2
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L5b
                L4d:
                    kotlin.ResultKt.throwOnFailure(r11)
                    r7.L$0 = r5
                    r7.label = r4
                    java.lang.Object r11 = r0.maybeHandleInsecurePowerGesture(r7)
                    if (r11 != r1) goto L5b
                    goto L90
                L5b:
                    java.lang.Boolean r11 = (java.lang.Boolean) r11
                    boolean r11 = r11.booleanValue()
                    if (r11 != 0) goto L91
                    com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor r11 = r0.transitionInteractor
                    kotlinx.coroutines.flow.StateFlow r11 = r11.transitionState
                    java.lang.Object r11 = r11.getValue()
                    com.android.systemui.keyguard.shared.model.TransitionStep r11 = (com.android.systemui.keyguard.shared.model.TransitionStep) r11
                    com.android.systemui.keyguard.shared.model.KeyguardState r11 = r11.to
                    com.android.systemui.keyguard.shared.model.KeyguardState r0 = com.android.systemui.keyguard.shared.model.KeyguardState.AOD
                    if (r11 != r0) goto L76
                    com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r11 = com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled.REVERSE
                    goto L78
                L76:
                    com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r11 = com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled.RESET
                L78:
                    com.android.systemui.keyguard.domain.interactor.TransitionInteractor r2 = r10.this$0
                    r10 = r3
                    com.android.systemui.keyguard.shared.model.KeyguardState r3 = com.android.systemui.keyguard.shared.model.KeyguardState.OCCLUDED
                    r7.L$0 = r5
                    r7.L$1 = r5
                    r7.L$2 = r5
                    r7.label = r10
                    r4 = 0
                    java.lang.String r6 = "keyguardInteractor.onCameraLaunchDetected"
                    r8 = 2
                    r5 = r11
                    java.lang.Object r10 = com.android.systemui.keyguard.domain.interactor.TransitionInteractor.startTransitionTo$default(r2, r3, r4, r5, r6, r7, r8)
                    if (r10 != r1) goto L91
                L90:
                    return r1
                L91:
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.TransitionInteractor.AnonymousClass1.C01521.emit$1(kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardInteractor keyguardInteractor, Continuation continuation) {
            super(2, continuation);
            this.$keyguardInteractor = keyguardInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TransitionInteractor.this.new AnonymousClass1(this.$keyguardInteractor, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TransitionInteractor$filterRelevantKeyguardState$$inlined$filter$1 transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1FilterRelevantKeyguardState = TransitionInteractor.this.filterRelevantKeyguardState(this.$keyguardInteractor.onCameraLaunchDetected);
                TransitionInteractor transitionInteractor = TransitionInteractor.this;
                C01521 c01521 = new C01521();
                c01521.this$0 = transitionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1FilterRelevantKeyguardState.collect(c01521, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeHandleInsecurePowerGesture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06971 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C06971(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return TransitionInteractor.this.maybeHandleInsecurePowerGesture(this);
        }
    }

    public TransitionInteractor(KeyguardState keyguardState, KeyguardTransitionInteractor keyguardTransitionInteractor, PowerInteractor powerInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, KeyguardInteractor keyguardInteractor) {
        this.fromState = keyguardState;
        this.transitionInteractor = keyguardTransitionInteractor;
        this.powerInteractor = powerInteractor;
        this.keyguardOcclusionInteractor = keyguardOcclusionInteractor;
        this.keyguardInteractor = keyguardInteractor;
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        this.name = simpleName == null ? "UnknownTransitionInteractor" : simpleName;
    }

    public static Object startTransitionTo$default(TransitionInteractor transitionInteractor, KeyguardState keyguardState, ValueAnimator valueAnimator, TransitionModeOnCanceled transitionModeOnCanceled, String str, Continuation continuation, int i) {
        if ((i & 2) != 0) {
            valueAnimator = transitionInteractor.getDefaultAnimatorForTransitionsToState(keyguardState);
        }
        ValueAnimator valueAnimator2 = valueAnimator;
        if ((i & 4) != 0) {
            transitionModeOnCanceled = TransitionModeOnCanceled.LAST_VALUE;
        }
        TransitionModeOnCanceled transitionModeOnCanceled2 = transitionModeOnCanceled;
        if ((i & 8) != 0) {
            str = "";
        }
        String str2 = transitionInteractor.name;
        KeyguardState keyguardState2 = transitionInteractor.fromState;
        keyguardState.checkValidState();
        if (keyguardState2 == transitionInteractor.getInternalTransitionInteractor().currentTransitionInfoInternal$frameworks__base__packages__SystemUI__android_common__SystemUI_core().to) {
            return transitionInteractor.getTransitionRepository().startTransition(new TransitionInfo(TextUndoManager$$ExternalSyntheticOutline0.m(str2, StringsKt.isBlank(str) ? "" : ContentInViewNode$Request$$ExternalSyntheticOutline0.m("(", str, ")")), keyguardState2, keyguardState, valueAnimator2, transitionModeOnCanceled2), continuation);
        }
        Log.e(str2, "Ignoring startTransition: This interactor asked to transition from " + keyguardState2 + " -> " + keyguardState + ", but we last transitioned to " + transitionInteractor.getInternalTransitionInteractor().currentTransitionInfoInternal$frameworks__base__packages__SystemUI__android_common__SystemUI_core().to + ", not " + keyguardState2 + ". This should never happen - check currentTransitionInfoInternal or use filterRelevantKeyguardState before starting transitions.");
        return null;
    }

    public final TransitionInteractor$filterRelevantKeyguardState$$inlined$filter$1 filterRelevantKeyguardState(Flow flow) {
        TransitionInteractor$filterRelevantKeyguardState$$inlined$filter$1 transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1 = new TransitionInteractor$filterRelevantKeyguardState$$inlined$filter$1();
        transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1.$this_unsafeTransform$inlined = flow;
        transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        return transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1;
    }

    public final TransitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1 filterRelevantKeyguardStateAnd(Flow flow, Function1 function1) {
        TransitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1 transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1 = new TransitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1();
        transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1.$this_unsafeTransform$inlined = flow;
        transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1.this$0 = this;
        transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1.$predicate$inlined$1 = function1;
        VarHandle.storeStoreFence();
        return transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1;
    }

    public abstract ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState);

    public abstract InternalKeyguardTransitionInteractor getInternalTransitionInteractor();

    public abstract KeyguardTransitionRepositoryImpl getTransitionRepository();

    public final Object listenForSleepTransition(Function1 function1, SuspendLambda suspendLambda) {
        PowerInteractor$special$$inlined$map$1 powerInteractor$special$$inlined$map$1 = this.powerInteractor.isAsleep;
        TransitionInteractor$listenForSleepTransition$$inlined$filter$1 transitionInteractor$listenForSleepTransition$$inlined$filter$1 = new TransitionInteractor$listenForSleepTransition$$inlined$filter$1();
        transitionInteractor$listenForSleepTransition$$inlined$filter$1.$this_unsafeTransform$inlined = powerInteractor$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        TransitionInteractor$filterRelevantKeyguardState$$inlined$filter$1 transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1FilterRelevantKeyguardState = filterRelevantKeyguardState(transitionInteractor$listenForSleepTransition$$inlined$filter$1);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.$modeOnCanceledFromStartedStep = function1;
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1FilterRelevantKeyguardState.collect(anonymousClass4, suspendLambda);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }

    public final void listenForTransitionToCamera(CoroutineScope coroutineScope, KeyguardInteractor keyguardInteractor) {
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(keyguardInteractor, null), 7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        if (startTransitionTo$default(r8, r2, null, null, "Power button gesture while keyguard is dismissible", r6, 6) == r0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (startTransitionTo$default(r8, r2, null, null, "Power button gesture on dismissable keyguard", r6, 6) == r0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object maybeHandleInsecurePowerGesture(kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.keyguard.domain.interactor.TransitionInteractor.C06971
            if (r0 == 0) goto L14
            r0 = r9
            com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeHandleInsecurePowerGesture$1 r0 = (com.android.systemui.keyguard.domain.interactor.TransitionInteractor.C06971) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeHandleInsecurePowerGesture$1 r0 = new com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeHandleInsecurePowerGesture$1
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r6.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L39
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2d
            kotlin.ResultKt.throwOnFailure(r9)
            goto Laa
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L85
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor r9 = r8.keyguardOcclusionInteractor
            com.android.systemui.power.domain.interactor.PowerInteractor r1 = r9.powerInteractor
            kotlinx.coroutines.flow.StateFlow r1 = r1.detailedWakefulness
            java.lang.Object r1 = r1.getValue()
            com.android.systemui.power.shared.model.WakefulnessModel r1 = (com.android.systemui.power.shared.model.WakefulnessModel) r1
            boolean r1 = r1.powerButtonLaunchGestureTriggered
            if (r1 == 0) goto L61
            com.android.systemui.keyguard.shared.model.KeyguardState$Companion r1 = com.android.systemui.keyguard.shared.model.KeyguardState.Companion
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r4 = r9.internalTransitionInteractor
            com.android.systemui.keyguard.shared.model.TransitionInfo r4 = r4.currentTransitionInfoInternal$frameworks__base__packages__SystemUI__android_common__SystemUI_core()
            com.android.systemui.keyguard.shared.model.KeyguardState r4 = r4.to
            r1.getClass()
            boolean r1 = com.android.systemui.keyguard.shared.model.KeyguardState.Companion.deviceIsAsleepInState(r4)
            if (r1 == 0) goto L61
            r1 = 1
            goto L62
        L61:
            r1 = 0
        L62:
            if (r1 == 0) goto Lad
            com.android.systemui.keyguard.domain.interactor.KeyguardInteractor r1 = r8.keyguardInteractor
            kotlinx.coroutines.flow.StateFlowImpl r1 = r1.isKeyguardDismissible
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L88
            com.android.systemui.keyguard.shared.model.KeyguardState r2 = com.android.systemui.keyguard.shared.model.KeyguardState.GONE
            r6.label = r3
            r3 = 0
            r4 = 0
            java.lang.String r5 = "Power button gesture while keyguard is dismissible"
            r7 = 6
            r1 = r8
            java.lang.Object r8 = startTransitionTo$default(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r0) goto L85
            goto La9
        L85:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        L88:
            r1 = r8
            kotlinx.coroutines.flow.ReadonlyStateFlow r8 = r9.occludingActivityWillDismissKeyguard
            kotlinx.coroutines.flow.StateFlow r8 = r8.$$delegate_0
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Lad
            r8 = r2
            com.android.systemui.keyguard.shared.model.KeyguardState r2 = com.android.systemui.keyguard.shared.model.KeyguardState.GONE
            r6.label = r8
            r3 = 0
            r4 = 0
            java.lang.String r5 = "Power button gesture on dismissable keyguard"
            r7 = 6
            java.lang.Object r8 = startTransitionTo$default(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r0) goto Laa
        La9:
            return r0
        Laa:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        Lad:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.TransitionInteractor.maybeHandleInsecurePowerGesture(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public abstract void start();
}
