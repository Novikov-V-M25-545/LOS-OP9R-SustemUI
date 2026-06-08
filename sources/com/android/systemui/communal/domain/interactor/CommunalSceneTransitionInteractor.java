package com.android.systemui.communal.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.data.repository.CommunalSceneTransitionRepository;
import com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSceneTransitionInteractor implements CoreStartable {
    public final CoroutineScope applicationScope;
    public UUID currentTransitionId;
    public final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    public final Logger logger;
    public final CoroutineDispatcher mainImmediateDispatcher;
    public final ReadonlyStateFlow nextKeyguardState;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 nextKeyguardStateInternal;
    public Job progressJob;
    public final CommunalSceneTransitionRepository repository;
    public final CommunalSceneInteractor sceneInteractor;
    public final CommunalSettingsInteractor settingsInteractor;
    public final KeyguardTransitionInteractor transitionInteractor;

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$collectProgress$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isReversed;
        final /* synthetic */ ObservableTransitionState.Transition $transition;
        int label;
        final /* synthetic */ CommunalSceneTransitionInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$collectProgress$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01031 implements FlowCollector {
            public /* synthetic */ boolean $isReversed;
            public /* synthetic */ CommunalSceneTransitionInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objUpdateTransition;
                float fFloatValue = ((Number) obj).floatValue();
                if (this.$isReversed) {
                    fFloatValue = 1.0f - fFloatValue;
                }
                CommunalSceneTransitionInteractor communalSceneTransitionInteractor = this.this$0;
                UUID uuid = communalSceneTransitionInteractor.currentTransitionId;
                Unit unit = Unit.INSTANCE;
                if (uuid == null || (objUpdateTransition = communalSceneTransitionInteractor.internalTransitionInteractor.updateTransition(uuid, RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f), TransitionState.RUNNING, continuation)) != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objUpdateTransition = unit;
                }
                return objUpdateTransition == CoroutineSingletons.COROUTINE_SUSPENDED ? objUpdateTransition : unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ObservableTransitionState.Transition transition, boolean z, CommunalSceneTransitionInteractor communalSceneTransitionInteractor, Continuation continuation) {
            super(2, continuation);
            this.$transition = transition;
            this.$isReversed = z;
            this.this$0 = communalSceneTransitionInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$transition, this.$isReversed, this.this$0, continuation);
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
                SafeFlow safeFlow = this.$transition.progress;
                boolean z = this.$isReversed;
                CommunalSceneTransitionInteractor communalSceneTransitionInteractor = this.this$0;
                C01031 c01031 = new C01031();
                c01031.$isReversed = z;
                c01031.this$0 = communalSceneTransitionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (safeFlow.collect(c01031, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishCurrentTransition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06221 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C06221(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return CommunalSceneTransitionInteractor.this.finishCurrentTransition(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishReversedTransitionTo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C06231(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return CommunalSceneTransitionInteractor.this.finishReversedTransitionTo(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$startTransition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C06241(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return CommunalSceneTransitionInteractor.this.startTransition(null, null, this);
        }
    }

    public CommunalSceneTransitionInteractor(KeyguardTransitionInteractor keyguardTransitionInteractor, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, CommunalSettingsInteractor communalSettingsInteractor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CommunalSceneInteractor communalSceneInteractor, CommunalSceneTransitionRepository communalSceneTransitionRepository, PowerInteractor powerInteractor, KeyguardInteractor keyguardInteractor, LogBuffer logBuffer) {
        this.transitionInteractor = keyguardTransitionInteractor;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.settingsInteractor = communalSettingsInteractor;
        this.applicationScope = coroutineScope;
        this.mainImmediateDispatcher = coroutineDispatcher;
        this.sceneInteractor = communalSceneInteractor;
        this.repository = communalSceneTransitionRepository;
        this.logger = new Logger(logBuffer, "CommunalSceneTransitionInteractor");
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(FlowKt.combine(powerInteractor.isAsleep, keyguardInteractor.isDreamingWithOverlay, keyguardInteractor.isKeyguardOccluded, FlowKt.onStart(keyguardInteractor.isKeyguardGoingAway, new CommunalSceneTransitionInteractor$nextKeyguardStateInternal$1(2, null)), keyguardInteractor.isKeyguardShowing, new CommunalSceneTransitionInteractor$nextKeyguardStateInternal$2(keyguardInteractor, null)));
        this.nextKeyguardStateInternal = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull;
        this.nextKeyguardState = FlowKt.stateIn(FlowKt.flowCombine(communalSceneTransitionRepository.nextLockscreenTargetState, FlowKt.onStart(flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull, new CommunalSceneTransitionInteractor$nextKeyguardState$1(2, null)), new CommunalSceneTransitionInteractor$nextKeyguardState$2(3, null)), coroutineScope, SharingStarted.Companion.Eagerly, KeyguardState.LOCKSCREEN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d3, code lost:
    
        if (r9.transitionKtfTo(r10, "snap to a new state without transition", r0) == r1) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$handleIdle(com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor r9, com.android.compose.animation.scene.ObservableTransitionState r10, com.android.compose.animation.scene.ObservableTransitionState.Idle r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.access$handleIdle(com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor, com.android.compose.animation.scene.ObservableTransitionState, com.android.compose.animation.scene.ObservableTransitionState$Idle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0175, code lost:
    
        if (r20.transitionKtfTo(r1, "make sure keyguard is ready to transition to hub", r7) == r8) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x019e, code lost:
    
        if (r2 != r8) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01ef, code lost:
    
        if (r2 != r8) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$handleTransition(com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor r20, com.android.compose.animation.scene.ObservableTransitionState r21, com.android.compose.animation.scene.ObservableTransitionState.Transition r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.access$handleTransition(com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor, com.android.compose.animation.scene.ObservableTransitionState, com.android.compose.animation.scene.ObservableTransitionState$Transition, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void collectProgress(ObservableTransitionState.Transition transition, boolean z) {
        Job job = this.progressJob;
        if (job != null) {
            job.cancel(null);
        }
        this.progressJob = CoroutineTracingKt.launchTraced$default(this.applicationScope, "CommunalSceneTransitionInteractor#collectProgress", this.mainImmediateDispatcher, null, new AnonymousClass1(transition, z, this, null), 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object finishCurrentTransition(java.lang.String r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C06221
            if (r0 == 0) goto L13
            r0 = r11
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishCurrentTransition$1 r0 = (com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C06221) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishCurrentTransition$1 r0 = new com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishCurrentTransition$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r10 = r0.L$0
            java.lang.String r10 = (java.lang.String) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6d
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.UUID r11 = r9.currentTransitionId
            if (r11 != 0) goto L3d
            return r3
        L3d:
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$$ExternalSyntheticLambda0 r11 = new com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$$ExternalSyntheticLambda0
            r2 = 1
            r11.<init>(r2)
            com.android.systemui.log.core.LogLevel r2 = com.android.systemui.log.core.LogLevel.INFO
            com.android.systemui.log.core.Logger r5 = r9.logger
            com.android.systemui.log.core.MessageBuffer r6 = r5.getBuffer()
            java.lang.String r7 = r5.getTag()
            r8 = 0
            com.android.systemui.log.core.LogMessage r11 = r6.obtain(r7, r2, r11, r8)
            com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(r11, r10, r5, r11)
            java.util.UUID r10 = r9.currentTransitionId
            r10.getClass()
            com.android.systemui.keyguard.shared.model.TransitionState r11 = com.android.systemui.keyguard.shared.model.TransitionState.FINISHED
            r0.L$0 = r8
            r0.label = r4
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r2 = r9.internalTransitionInteractor
            r4 = 1065353216(0x3f800000, float:1.0)
            java.lang.Object r10 = r2.updateTransition(r10, r4, r11, r0)
            if (r10 != r1) goto L6d
            return r1
        L6d:
            r9.resetTransitionData()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.finishCurrentTransition(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008d, code lost:
    
        if (r4.updateTransition(r0, 1.0f, r3, r1) == r2) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object finishReversedTransitionTo(com.android.systemui.keyguard.shared.model.KeyguardState r15, java.lang.String r16, kotlin.coroutines.jvm.internal.ContinuationImpl r17) {
        /*
            r14 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C06231
            if (r1 == 0) goto L15
            r1 = r0
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishReversedTransitionTo$1 r1 = (com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C06231) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishReversedTransitionTo$1 r1 = new com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishReversedTransitionTo$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r4 = r14.internalTransitionInteractor
            r5 = 2
            r6 = 1
            r7 = 0
            if (r3 == 0) goto L53
            if (r3 == r6) goto L43
            if (r3 != r5) goto L3b
            java.lang.Object r2 = r1.L$2
            com.android.systemui.keyguard.shared.model.TransitionInfo r2 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r2
            java.lang.Object r2 = r1.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.L$0
            com.android.systemui.keyguard.shared.model.KeyguardState r1 = (com.android.systemui.keyguard.shared.model.KeyguardState) r1
            kotlin.ResultKt.throwOnFailure(r0)
            goto L90
        L3b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L43:
            java.lang.Object r3 = r1.L$2
            com.android.systemui.keyguard.shared.model.TransitionInfo r3 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r3
            java.lang.Object r3 = r1.L$1
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r1.L$0
            com.android.systemui.keyguard.shared.model.KeyguardState r3 = (com.android.systemui.keyguard.shared.model.KeyguardState) r3
            kotlin.ResultKt.throwOnFailure(r0)
            goto L78
        L53:
            kotlin.ResultKt.throwOnFailure(r0)
            com.android.systemui.keyguard.shared.model.TransitionInfo r8 = new com.android.systemui.keyguard.shared.model.TransitionInfo
            com.android.systemui.keyguard.shared.model.TransitionInfo r0 = r4.currentTransitionInfoInternal$frameworks__base__packages__SystemUI__android_common__SystemUI_core()
            com.android.systemui.keyguard.shared.model.KeyguardState r10 = r0.to
            r12 = 0
            com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r13 = com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled.REVERSE
            java.lang.String r9 = "CommunalSceneTransitionInteractor"
            r11 = r15
            r8.<init>(r9, r10, r11, r12, r13)
            r1.L$0 = r7
            r1.L$1 = r7
            r1.L$2 = r7
            r1.label = r6
            r0 = r16
            java.lang.Object r0 = r14.startTransition(r8, r0, r1)
            if (r0 != r2) goto L78
            goto L8f
        L78:
            java.util.UUID r0 = r14.currentTransitionId
            r0.getClass()
            com.android.systemui.keyguard.shared.model.TransitionState r3 = com.android.systemui.keyguard.shared.model.TransitionState.FINISHED
            r1.L$0 = r7
            r1.L$1 = r7
            r1.L$2 = r7
            r1.label = r5
            r5 = 1065353216(0x3f800000, float:1.0)
            java.lang.Object r0 = r4.updateTransition(r0, r5, r3, r1)
            if (r0 != r2) goto L90
        L8f:
            return r2
        L90:
            r14.resetTransitionData()
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.finishReversedTransitionTo(com.android.systemui.keyguard.shared.model.KeyguardState, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void resetTransitionData() {
        Job job = this.progressJob;
        if (job != null) {
            job.cancel(null);
        }
        this.progressJob = null;
        this.currentTransitionId = null;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.settingsInteractor.isCommunalFlagEnabled()) {
            this.sceneInteractor.onSceneAboutToChangeListener.add(this);
            CoroutineTracingKt.launchTraced$default(this.applicationScope, "CommunalSceneTransitionInteractor#listenForSceneTransitionProgress", this.mainImmediateDispatcher, null, new CommunalSceneTransitionInteractor$listenForSceneTransitionProgress$1(this, null), 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo r9, java.lang.String r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C06241
            if (r0 == 0) goto L13
            r0 = r11
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$startTransition$1 r0 = (com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C06241) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$startTransition$1 r0 = new com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$startTransition$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.L$2
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor r8 = (com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor) r8
            java.lang.Object r9 = r0.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r9 = r0.L$0
            com.android.systemui.keyguard.shared.model.TransitionInfo r9 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto L8b
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.UUID r11 = r8.currentTransitionId
            if (r11 == 0) goto L45
            r8.resetTransitionData()
        L45:
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$$ExternalSyntheticLambda0 r11 = new com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$$ExternalSyntheticLambda0
            r2 = 0
            r11.<init>(r2)
            com.android.systemui.log.core.LogLevel r2 = com.android.systemui.log.core.LogLevel.INFO
            com.android.systemui.log.core.Logger r4 = r8.logger
            com.android.systemui.log.core.MessageBuffer r5 = r4.getBuffer()
            java.lang.String r6 = r4.getTag()
            r7 = 0
            com.android.systemui.log.core.LogMessage r11 = r5.obtain(r6, r2, r11, r7)
            com.android.systemui.keyguard.shared.model.KeyguardState r2 = r9.from
            java.lang.String r2 = r2.name()
            r11.setStr1(r2)
            com.android.systemui.keyguard.shared.model.KeyguardState r2 = r9.to
            java.lang.String r2 = r2.name()
            r11.setStr2(r2)
            r11.setStr3(r10)
            com.android.systemui.log.core.MessageBuffer r10 = r4.getBuffer()
            r10.commit(r11)
            r0.L$0 = r7
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r10 = r8.internalTransitionInteractor
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl r10 = r10.repository
            java.lang.Object r11 = r10.startTransition(r9, r0)
            if (r11 != r1) goto L8b
            return r1
        L8b:
            java.util.UUID r11 = (java.util.UUID) r11
            r8.currentTransitionId = r11
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object transitionKtfTo(KeyguardState keyguardState, String str, ContinuationImpl continuationImpl) {
        TransitionStep transitionStep = (TransitionStep) this.transitionInteractor.transitionState.getValue();
        KeyguardState keyguardState2 = transitionStep.to;
        Unit unit = Unit.INSTANCE;
        if (keyguardState2 == keyguardState && transitionStep.transitionState == TransitionState.FINISHED) {
            resetTransitionData();
            return unit;
        }
        if (keyguardState == null || keyguardState2 == keyguardState) {
            Object objFinishCurrentTransition = finishCurrentTransition(str, continuationImpl);
            if (objFinishCurrentTransition == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objFinishCurrentTransition;
            }
        } else {
            Object objFinishReversedTransitionTo = finishReversedTransitionTo(keyguardState, str, continuationImpl);
            if (objFinishReversedTransitionTo == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objFinishReversedTransitionTo;
            }
        }
        return unit;
    }
}
