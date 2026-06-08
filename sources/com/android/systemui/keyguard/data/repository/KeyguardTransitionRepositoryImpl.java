package com.android.systemui.keyguard.data.repository;

import android.animation.ValueAnimator;
import android.os.Trace;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTransitionRepositoryImpl {
    public final MutableSharedFlow _transitions;
    public KeyguardTransitionRepositoryImpl$startTransition$2$2$1 animatorListener;
    public volatile TransitionInfo currentTransitionInfo;
    public ValueAnimator lastAnimator;
    public TransitionStep lastStep;
    public final CoroutineDispatcher mainDispatcher;
    public final KeyguardTransitionAnimationCallback transitionCallback;
    public final Flow transitions;
    public UUID updateTransitionId;
    public final MutexImpl withContextMutex;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KeyguardTransitionRepositoryImpl.this.startTransition(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ TransitionInfo $info;
        float F$0;
        int I$0;
        int I$1;
        int I$2;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TransitionInfo transitionInfo, Continuation continuation) {
            super(2, continuation);
            this.$info = transitionInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = KeyguardTransitionRepositoryImpl.this.new AnonymousClass2(this.$info, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00ee  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0126  */
        /* JADX WARN: Type inference failed for: r12v2, types: [android.animation.ValueAnimator] */
        /* JADX WARN: Type inference failed for: r15v12 */
        /* JADX WARN: Type inference failed for: r15v3 */
        /* JADX WARN: Type inference failed for: r15v4, types: [int] */
        /* JADX WARN: Type inference failed for: r8v8, types: [android.animation.Animator$AnimatorListener, com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$2$2$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 320
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$updateTransition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06821 extends ContinuationImpl {
        float F$0;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C06821(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return KeyguardTransitionRepositoryImpl.this.updateTransition(null, 0.0f, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$updateTransition$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06832 extends SuspendLambda implements Function2 {
        final /* synthetic */ TransitionState $state;
        final /* synthetic */ UUID $transitionId;
        final /* synthetic */ float $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06832(UUID uuid, float f, TransitionState transitionState, Continuation continuation) {
            super(2, continuation);
            this.$transitionId = uuid;
            this.$value = f;
            this.$state = transitionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionRepositoryImpl.this.new C06832(this.$transitionId, this.$value, this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06832) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl = KeyguardTransitionRepositoryImpl.this;
                UUID uuid = this.$transitionId;
                float f = this.$value;
                TransitionState transitionState = this.$state;
                this.label = 1;
                KeyguardTransitionRepositoryImpl.access$updateTransitionInternal(keyguardTransitionRepositoryImpl, uuid, f, transitionState);
                if (unit == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            KeyguardTransitionRepositoryImpl.this.withContextMutex.unlock(null);
            return unit;
        }
    }

    public KeyguardTransitionRepositoryImpl(CoroutineDispatcher coroutineDispatcher, KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback) {
        this.mainDispatcher = coroutineDispatcher;
        this.transitionCallback = keyguardTransitionAnimationCallback;
        MutableSharedFlow mutableSharedFlowTraceAs = FlowExtKt.traceAs("KTR-transitions", (MutableSharedFlow) SharedFlowKt.MutableSharedFlow(2, 20, BufferOverflow.DROP_OLDEST));
        this._transitions = mutableSharedFlowTraceAs;
        this.transitions = FlowKt.distinctUntilChanged(mutableSharedFlowTraceAs);
        this.lastStep = new TransitionStep((KeyguardState) null, (KeyguardState) null, 0.0f, (TransitionState) null, 31);
        this.withContextMutex = MutexKt.Mutex(false);
        KeyguardState keyguardState = KeyguardState.OFF;
        this.currentTransitionInfo = new TransitionInfo("", keyguardState, null);
        emitTransition(new TransitionStep(keyguardState, keyguardState, 1.0f, TransitionState.FINISHED, 16), false);
    }

    public static final void access$updateTransitionInternal(KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, UUID uuid, float f, TransitionState transitionState) {
        if (!Intrinsics.areEqual(keyguardTransitionRepositoryImpl.updateTransitionId, uuid)) {
            Log.e("KeyguardTransitionRepository", "Attempting to update with old/invalid transitionId: " + uuid);
        } else {
            if (transitionState == TransitionState.FINISHED || transitionState == TransitionState.CANCELED) {
                keyguardTransitionRepositoryImpl.updateTransitionId = null;
            }
            keyguardTransitionRepositoryImpl.emitTransition(TransitionStep.copy$default(keyguardTransitionRepositoryImpl.lastStep, f, transitionState, 19), true);
        }
    }

    public final void emitTransition(TransitionStep transitionStep, boolean z) {
        TransitionState transitionState = transitionStep.transitionState;
        if (transitionState != TransitionState.RUNNING) {
            String str = z ? " (manual)" : "";
            String str2 = "Transition: " + transitionStep.from + " -> " + transitionStep.to + str;
            int iHashCode = str2.hashCode();
            int iOrdinal = transitionState.ordinal();
            if (iOrdinal == 0) {
                Trace.beginAsyncSection(str2, iHashCode);
            } else if (iOrdinal == 2 || iOrdinal == 3) {
                Trace.endAsyncSection(str2, iHashCode);
            }
            Log.i("KeyguardTransitionRepository", transitionState.name() + " transition: " + transitionStep + str);
        }
        this._transitions.tryEmit(transitionStep);
        this.lastStep = transitionStep;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        if (r8 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$1 r0 = (com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$1 r0 = new com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 1
            if (r2 == 0) goto L55
            if (r2 == r4) goto L4d
            r7 = 2
            if (r2 == r7) goto L4d
            if (r2 != r3) goto L45
            java.lang.Object r6 = r0.L$5
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$4
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r6 = r0.L$3
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$2
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            com.android.systemui.keyguard.shared.model.TransitionInfo r6 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> Lb2
            goto La0
        L45:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L4d:
            java.lang.Object r7 = r0.L$0
            com.android.systemui.keyguard.shared.model.TransitionInfo r7 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L67
        L55:
            kotlin.ResultKt.throwOnFailure(r8)
            r6.currentTransitionInfo = r7
            kotlinx.coroutines.sync.MutexImpl r8 = r6.withContextMutex
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.lock(r0)
            if (r8 != r1) goto L67
            goto L9f
        L67:
            java.lang.String r8 = "KeyguardTransitionRepository#startTransition"
            kotlinx.coroutines.CoroutineDispatcher r2 = r6.mainDispatcher
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$2 r4 = new com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$2
            r5 = 0
            r4.<init>(r7, r5)
            boolean r6 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled     // Catch: java.lang.Throwable -> Lb2
            if (r6 == 0) goto L82
            com.android.app.tracing.coroutines.TraceDataThreadLocal r6 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal     // Catch: java.lang.Throwable -> Lb2
            java.lang.Object r6 = r6.get()     // Catch: java.lang.Throwable -> Lb2
            com.android.app.tracing.coroutines.TraceStorage r6 = (com.android.app.tracing.coroutines.TraceStorage) r6     // Catch: java.lang.Throwable -> Lb2
            if (r6 == 0) goto L82
            r6.beginCoroutineTrace(r8)     // Catch: java.lang.Throwable -> Lb2
        L82:
            r0.L$0 = r5     // Catch: java.lang.Throwable -> Lb2
            r0.L$1 = r5     // Catch: java.lang.Throwable -> Lb2
            r0.L$2 = r5     // Catch: java.lang.Throwable -> Lb2
            r0.L$3 = r5     // Catch: java.lang.Throwable -> Lb2
            r0.L$4 = r5     // Catch: java.lang.Throwable -> Lb2
            r0.L$5 = r5     // Catch: java.lang.Throwable -> Lb2
            r6 = 0
            r0.I$0 = r6     // Catch: java.lang.Throwable -> Lb2
            r0.I$1 = r6     // Catch: java.lang.Throwable -> Lb2
            r0.I$2 = r6     // Catch: java.lang.Throwable -> Lb2
            r0.I$3 = r6     // Catch: java.lang.Throwable -> Lb2
            r0.label = r3     // Catch: java.lang.Throwable -> Lb2
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r2, r4, r0)     // Catch: java.lang.Throwable -> Lb2
            if (r8 != r1) goto La0
        L9f:
            return r1
        La0:
            boolean r6 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r6 == 0) goto Lb1
            com.android.app.tracing.coroutines.TraceDataThreadLocal r6 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r6 = r6.get()
            com.android.app.tracing.coroutines.TraceStorage r6 = (com.android.app.tracing.coroutines.TraceStorage) r6
            if (r6 == 0) goto Lb1
            r6.endCoroutineTrace()
        Lb1:
            return r8
        Lb2:
            r6 = move-exception
            boolean r7 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r7 == 0) goto Lc4
            com.android.app.tracing.coroutines.TraceDataThreadLocal r7 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r7 = r7.get()
            com.android.app.tracing.coroutines.TraceStorage r7 = (com.android.app.tracing.coroutines.TraceStorage) r7
            if (r7 == 0) goto Lc4
            r7.endCoroutineTrace()
        Lc4:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b1, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r12, r4, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object updateTransition(java.util.UUID r11, float r12, com.android.systemui.keyguard.shared.model.TransitionState r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.updateTransition(java.util.UUID, float, com.android.systemui.keyguard.shared.model.TransitionState, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
