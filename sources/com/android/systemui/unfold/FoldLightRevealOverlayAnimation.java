package com.android.systemui.unfold;

import android.animation.ValueAnimator;
import android.view.DisplayInfo;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.foldables.FoldLockSettingAvailabilityProvider;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.DeviceStateRepositoryImpl;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.statusbar.LinearSideLightRevealEffect;
import com.android.systemui.util.animation.data.repository.AnimationStatusRepositoryImpl;
import com.android.systemui.util.concurrency.PendingTasksContainer;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldLightRevealOverlayAnimation implements FullscreenLightRevealAnimation {
    public AnimationStatusRepositoryImpl animationStatusRepository;
    public CoroutineScope applicationScope;
    public CoroutineDispatcher bgDispatcher;
    public FullscreenLightRevealAnimationController controller;
    public DaggerReferenceGlobalRootComponent.SysUIUnfoldComponentImpl.SwitchingProvider.AnonymousClass1 controllerFactory;
    public DeviceStateRepositoryImpl deviceStateRepository;
    public FoldLockSettingAvailabilityProvider foldLockSettingAvailabilityProvider;
    public InteractionJankMonitor interactionJankMonitor;
    public PowerInteractor powerInteractor;
    public volatile CompletableDeferredImpl readyCallback;
    public ValueAnimator revealProgressValueAnimator;

    /* JADX INFO: renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ FoldLightRevealOverlayAnimation this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                if (((ScreenPowerState) obj) == ScreenPowerState.SCREEN_ON) {
                    this.this$0.readyCallback = null;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FoldLightRevealOverlayAnimation.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation = FoldLightRevealOverlayAnimation.this;
                StateFlow stateFlow = foldLightRevealOverlayAnimation.powerInteractor.screenPowerState;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = foldLightRevealOverlayAnimation;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlow.collect(anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass3 implements FlowCollector {
            public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FoldLightRevealOverlayAnimation.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReadonlyStateFlow readonlyStateFlow = FoldLightRevealOverlayAnimation.this.deviceStateRepository.state;
                FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1 foldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1 = new FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1(0);
                foldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
                VarHandle.storeStoreFence();
                ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(FlowKt.distinctUntilChanged(foldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1), new FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$flatMapLatest$1(FoldLightRevealOverlayAnimation.this, null));
                this.label = 1;
                if (channelFlowTransformLatestTransformLatest.collect(AnonymousClass3.INSTANCE, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$trackCuj$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return FoldLightRevealOverlayAnimation.this.trackCuj(0, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$waitForGoToSleep(com.android.systemui.unfold.FoldLightRevealOverlayAnimation r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForGoToSleep$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForGoToSleep$1 r0 = (com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForGoToSleep$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForGoToSleep$1 r0 = new com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForGoToSleep$1
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            int r7 = r0.I$2
            long r1 = r0.J$0
            java.lang.Object r3 = r0.L$3
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r0.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r0.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3e
            goto L8d
        L3e:
            r8 = move-exception
            goto L9c
        L40:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L48:
            kotlin.ResultKt.throwOnFailure(r8)
            java.util.concurrent.ThreadLocalRandom r8 = java.util.concurrent.ThreadLocalRandom.current()
            int r8 = r8.nextInt()
            r4 = 4096(0x1000, double:2.0237E-320)
            java.lang.String r2 = "FoldLightRevealOverlayAnimation"
            java.lang.String r6 = "waitForGoToSleep()"
            android.os.Trace.asyncTraceForTrackBegin(r4, r2, r6, r8)
            com.android.systemui.power.domain.interactor.PowerInteractor r7 = r7.powerInteractor     // Catch: java.lang.Throwable -> L96
            com.android.systemui.power.domain.interactor.PowerInteractor$special$$inlined$map$1 r7 = r7.isAsleep     // Catch: java.lang.Throwable -> L96
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1 r6 = new com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1     // Catch: java.lang.Throwable -> L96
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L96
            r6.$this_unsafeTransform$inlined = r7     // Catch: java.lang.Throwable -> L96
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L96
            r7 = 0
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L96
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L96
            r0.L$2 = r2     // Catch: java.lang.Throwable -> L96
            r0.L$3 = r7     // Catch: java.lang.Throwable -> L96
            r7 = 0
            r0.I$0 = r7     // Catch: java.lang.Throwable -> L96
            r0.J$0 = r4     // Catch: java.lang.Throwable -> L96
            r0.I$1 = r7     // Catch: java.lang.Throwable -> L96
            r0.I$2 = r8     // Catch: java.lang.Throwable -> L96
            r0.I$3 = r7     // Catch: java.lang.Throwable -> L96
            r0.label = r3     // Catch: java.lang.Throwable -> L96
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r0, r6)     // Catch: java.lang.Throwable -> L96
            if (r7 != r1) goto L88
            return r1
        L88:
            r1 = r8
            r8 = r7
            r7 = r1
            r3 = r2
            r1 = r4
        L8d:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L3e
            r8.getClass()     // Catch: java.lang.Throwable -> L3e
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r7)
            return r8
        L96:
            r7 = move-exception
            r1 = r8
            r8 = r7
            r7 = r1
            r3 = r2
            r1 = r4
        L9c:
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$waitForGoToSleep(com.android.systemui.unfold.FoldLightRevealOverlayAnimation, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$waitForScreenTurnedOn(com.android.systemui.unfold.FoldLightRevealOverlayAnimation r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForScreenTurnedOn$1
            if (r0 == 0) goto L16
            r0 = r9
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForScreenTurnedOn$1 r0 = (com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForScreenTurnedOn$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForScreenTurnedOn$1 r0 = new com.android.systemui.unfold.FoldLightRevealOverlayAnimation$waitForScreenTurnedOn$1
            r0.<init>(r8, r9)
        L1b:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            int r8 = r0.I$2
            long r1 = r0.J$0
            java.lang.Object r3 = r0.L$3
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r0.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r0.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L3e
            goto L8e
        L3e:
            r9 = move-exception
            goto L9a
        L40:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L48:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.concurrent.ThreadLocalRandom r9 = java.util.concurrent.ThreadLocalRandom.current()
            int r9 = r9.nextInt()
            r4 = 4096(0x1000, double:2.0237E-320)
            java.lang.String r2 = "FoldLightRevealOverlayAnimation"
            java.lang.String r6 = "waitForScreenTurnedOn()"
            android.os.Trace.asyncTraceForTrackBegin(r4, r2, r6, r9)
            com.android.systemui.power.domain.interactor.PowerInteractor r8 = r8.powerInteractor     // Catch: java.lang.Throwable -> L94
            kotlinx.coroutines.flow.StateFlow r8 = r8.screenPowerState     // Catch: java.lang.Throwable -> L94
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1 r6 = new com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$invokeSuspend$$inlined$map$1     // Catch: java.lang.Throwable -> L94
            r7 = 2
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L94
            r6.$this_unsafeTransform$inlined = r8     // Catch: java.lang.Throwable -> L94
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L94
            r8 = 0
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L94
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L94
            r0.L$2 = r2     // Catch: java.lang.Throwable -> L94
            r0.L$3 = r8     // Catch: java.lang.Throwable -> L94
            r8 = 0
            r0.I$0 = r8     // Catch: java.lang.Throwable -> L94
            r0.J$0 = r4     // Catch: java.lang.Throwable -> L94
            r0.I$1 = r8     // Catch: java.lang.Throwable -> L94
            r0.I$2 = r9     // Catch: java.lang.Throwable -> L94
            r0.I$3 = r8     // Catch: java.lang.Throwable -> L94
            r0.label = r3     // Catch: java.lang.Throwable -> L94
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.first(r0, r6)     // Catch: java.lang.Throwable -> L94
            if (r8 != r1) goto L89
            return r1
        L89:
            r1 = r9
            r9 = r8
            r8 = r1
            r3 = r2
            r1 = r4
        L8e:
            com.android.systemui.power.shared.model.ScreenPowerState r9 = (com.android.systemui.power.shared.model.ScreenPowerState) r9     // Catch: java.lang.Throwable -> L3e
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r8)
            return r9
        L94:
            r8 = move-exception
            r1 = r9
            r9 = r8
            r8 = r1
            r3 = r2
            r1 = r4
        L9a:
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$waitForScreenTurnedOn(com.android.systemui.unfold.FoldLightRevealOverlayAnimation, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.unfold.FullscreenLightRevealAnimation
    public final void init() {
        if (this.foldLockSettingAvailabilityProvider.isFoldLockBehaviorAvailable()) {
            final int i = 0;
            final int i2 = 1;
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationControllerCreate = this.controllerFactory.create(new Function1() { // from class: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Object obj2;
                    switch (i) {
                        case 0:
                            Iterator it = ((List) obj).iterator();
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (it.hasNext()) {
                                    int naturalWidth = ((DisplayInfo) next).getNaturalWidth();
                                    do {
                                        Object next2 = it.next();
                                        int naturalWidth2 = ((DisplayInfo) next2).getNaturalWidth();
                                        if (naturalWidth > naturalWidth2) {
                                            next = next2;
                                            naturalWidth = naturalWidth2;
                                        }
                                    } while (it.hasNext());
                                }
                                obj2 = next;
                            } else {
                                obj2 = null;
                            }
                            return (DisplayInfo) obj2;
                        default:
                            int iIntValue = ((Integer) obj).intValue();
                            boolean z = iIntValue == 0 || iIntValue == 2;
                            LinearSideLightRevealEffect linearSideLightRevealEffect = new LinearSideLightRevealEffect();
                            linearSideLightRevealEffect.isVertical = z;
                            VarHandle.storeStoreFence();
                            return linearSideLightRevealEffect;
                    }
                }
            }, new Function1() { // from class: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Object obj2;
                    switch (i2) {
                        case 0:
                            Iterator it = ((List) obj).iterator();
                            if (it.hasNext()) {
                                Object next = it.next();
                                if (it.hasNext()) {
                                    int naturalWidth = ((DisplayInfo) next).getNaturalWidth();
                                    do {
                                        Object next2 = it.next();
                                        int naturalWidth2 = ((DisplayInfo) next2).getNaturalWidth();
                                        if (naturalWidth > naturalWidth2) {
                                            next = next2;
                                            naturalWidth = naturalWidth2;
                                        }
                                    } while (it.hasNext());
                                }
                                obj2 = next;
                            } else {
                                obj2 = null;
                            }
                            return (DisplayInfo) obj2;
                        default:
                            int iIntValue = ((Integer) obj).intValue();
                            boolean z = iIntValue == 0 || iIntValue == 2;
                            LinearSideLightRevealEffect linearSideLightRevealEffect = new LinearSideLightRevealEffect();
                            linearSideLightRevealEffect.isVertical = z;
                            VarHandle.storeStoreFence();
                            return linearSideLightRevealEffect;
                    }
                }
            }, "fold-animation-overlay");
            this.controller = fullscreenLightRevealAnimationControllerCreate;
            fullscreenLightRevealAnimationControllerCreate.init();
            CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.bgDispatcher, null, new AnonymousClass3(null), 5);
            CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.bgDispatcher, null, new AnonymousClass4(null), 5);
        }
    }

    @Override // com.android.systemui.unfold.FullscreenLightRevealAnimation
    public final void onScreenTurningOn(PendingTasksContainer.AnonymousClass1 anonymousClass1) {
        CompletableDeferredImpl completableDeferredImpl = this.readyCallback;
        if (completableDeferredImpl != null) {
            completableDeferredImpl.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(anonymousClass1);
        } else {
            anonymousClass1.run();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, com.android.systemui.statusbar.LightRevealScrim, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object trackCuj(int r5, com.android.systemui.statusbar.LightRevealScrim r6, kotlin.jvm.functions.Function1 r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.android.systemui.unfold.FoldLightRevealOverlayAnimation.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$trackCuj$1 r0 = (com.android.systemui.unfold.FoldLightRevealOverlayAnimation.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$trackCuj$1 r0 = new com.android.systemui.unfold.FoldLightRevealOverlayAnimation$trackCuj$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            int r5 = r0.I$0
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Object r6 = r0.L$0
            android.view.View r6 = (android.view.View) r6
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L31
            goto L57
        L31:
            r7 = move-exception
            goto L61
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r6 == 0) goto L45
            com.android.internal.jank.InteractionJankMonitor r8 = r4.interactionJankMonitor
            r8.begin(r6, r5)
        L45:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L31
            r8 = 0
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L31
            r0.I$0 = r5     // Catch: java.lang.Throwable -> L31
            r0.label = r3     // Catch: java.lang.Throwable -> L31
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2 r7 = (com.android.systemui.unfold.FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2) r7     // Catch: java.lang.Throwable -> L31
            java.lang.Object r7 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L31
            if (r7 != r1) goto L57
            return r1
        L57:
            if (r6 == 0) goto L5e
            com.android.internal.jank.InteractionJankMonitor r4 = r4.interactionJankMonitor
            r4.end(r5)
        L5e:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L61:
            if (r6 == 0) goto L68
            com.android.internal.jank.InteractionJankMonitor r4 = r4.interactionJankMonitor
            r4.end(r5)
        L68:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation.trackCuj(int, com.android.systemui.statusbar.LightRevealScrim, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
