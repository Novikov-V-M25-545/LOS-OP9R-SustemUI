package com.android.systemui.unfold.domain.interactor;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState;
import com.android.systemui.display.data.repository.DeviceStateRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.power.shared.model.WakefulnessState;
import com.android.systemui.unfold.domain.interactor.DisplaySwitchState;
import com.android.systemui.util.animation.data.repository.AnimationStatusRepositoryImpl;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldableDisplaySwitchTrackingInteractor implements CoreStartable {
    public static final long COOL_DOWN_DURATION;
    public static final boolean DEBUG = Build.IS_DEBUGGABLE;
    public static final long SCREEN_EVENT_TIMEOUT;
    public final StateFlowImpl _displaySwitchState;
    public final AnimationStatusRepositoryImpl animationStatusRepository;
    public final DeviceStateRepositoryImpl deviceStateRepository;
    public final FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 displaySwitchStarted;
    public final StateFlowImpl displaySwitchState;
    public boolean isCoolingDown;
    public final KeyguardInteractor keyguardInteractor;
    public final PowerInteractor powerInteractor;
    public final CoroutineScope scope;
    public final ChannelLimitedFlowMerge startOrEndEvent;
    public final SystemClock systemClock;
    public final UnfoldTransitionInteractor unfoldTransitionInteractor;

    /* JADX INFO: renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04651 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04651(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, Continuation continuation) {
                super(2, continuation);
                this.this$0 = foldableDisplaySwitchTrackingInteractor;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04651 c04651 = new C04651(this.this$0, continuation);
                c04651.L$0 = obj;
                return c04651;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04651) create((DeviceStateRepository$DeviceState) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                /*
                    r2 = this;
                    java.lang.Object r0 = r2.L$0
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r0 = (com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState) r0
                    kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r2.label
                    if (r1 != 0) goto L29
                    kotlin.ResultKt.throwOnFailure(r3)
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r3 = com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState.FOLDED
                    if (r0 == r3) goto L23
                    com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r2 = r2.this$0
                    boolean r3 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.DEBUG
                    r2.getClass()
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r2 = com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState.HALF_FOLDED
                    if (r0 == r2) goto L23
                    com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r2 = com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState.UNFOLDED
                    if (r0 != r2) goto L21
                    goto L23
                L21:
                    r2 = 0
                    goto L24
                L23:
                    r2 = 1
                L24:
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                    return r2
                L29:
                    java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                    java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
                    r2.<init>(r3)
                    throw r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.AnonymousClass1.C04651.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ CoroutineScope $$this$launch;
            /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

            /* JADX INFO: renamed from: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$2$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C04662 extends SuspendLambda implements Function2 {
                final /* synthetic */ DeviceStateRepository$DeviceState $newState;
                int I$0;
                int I$1;
                int I$2;
                int I$3;
                long J$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04662(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, DeviceStateRepository$DeviceState deviceStateRepository$DeviceState, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = foldableDisplaySwitchTrackingInteractor;
                    this.$newState = deviceStateRepository$DeviceState;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04662(this.this$0, this.$newState, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C04662) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    int i;
                    long j;
                    String str;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i2 = this.label;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i = this.I$2;
                        j = this.J$0;
                        str = (String) this.L$2;
                        try {
                            ResultKt.throwOnFailure(obj);
                            Trace.asyncTraceForTrackEnd(j, str, i);
                            FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor = this.this$0;
                            StateFlowImpl stateFlowImpl = foldableDisplaySwitchTrackingInteractor._displaySwitchState;
                            DisplaySwitchState.Idle idle = new DisplaySwitchState.Idle((DeviceStateRepository$DeviceState) foldableDisplaySwitchTrackingInteractor.deviceStateRepository.state.$$delegate_0.getValue(), false);
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, idle);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            Trace.asyncTraceForTrackEnd(j, str, i);
                            throw th;
                        }
                    }
                    ResultKt.throwOnFailure(obj);
                    FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor2 = this.this$0;
                    DeviceStateRepository$DeviceState deviceStateRepository$DeviceState = this.$newState;
                    int iNextInt = ThreadLocalRandom.current().nextInt();
                    Trace.asyncTraceForTrackBegin(4096L, "FoldableDisplaySwitch", "displaySwitch", iNextInt);
                    try {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = "FoldableDisplaySwitch";
                        this.L$3 = null;
                        this.I$0 = 0;
                        this.J$0 = 4096L;
                        this.I$1 = 0;
                        this.I$2 = iNextInt;
                        this.I$3 = 0;
                        this.label = 1;
                        if (FoldableDisplaySwitchTrackingInteractor.access$waitForDisplaySwitch(foldableDisplaySwitchTrackingInteractor2, deviceStateRepository$DeviceState, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        i = iNextInt;
                        j = 4096;
                        str = "FoldableDisplaySwitch";
                        Trace.asyncTraceForTrackEnd(j, str, i);
                        FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor3 = this.this$0;
                        StateFlowImpl stateFlowImpl2 = foldableDisplaySwitchTrackingInteractor3._displaySwitchState;
                        DisplaySwitchState.Idle idle2 = new DisplaySwitchState.Idle((DeviceStateRepository$DeviceState) foldableDisplaySwitchTrackingInteractor3.deviceStateRepository.state.$$delegate_0.getValue(), false);
                        stateFlowImpl2.getClass();
                        stateFlowImpl2.updateState(null, idle2);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        i = iNextInt;
                        j = 4096;
                        str = "FoldableDisplaySwitch";
                        Trace.asyncTraceForTrackEnd(j, str, i);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, CoroutineScope coroutineScope, Continuation continuation) {
                super(2, continuation);
                this.this$0 = foldableDisplaySwitchTrackingInteractor;
                this.$$this$launch = coroutineScope;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$$this$launch, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((WithPrev) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState, com.android.systemui.util.kotlin.WithPrev] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ?? r0 = (WithPrev) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                Unit unit = Unit.INSTANCE;
                try {
                } catch (TimeoutCancellationException unused) {
                    if (FoldableDisplaySwitchTrackingInteractor.DEBUG) {
                        Log.d("FoldableDisplaySwitch", "tracking timed out");
                    }
                    StateFlowImpl stateFlowImpl = this.this$0._displaySwitchState;
                    DisplaySwitchState.Idle idle = new DisplaySwitchState.Idle(r0, true);
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, idle);
                } catch (CancellationException unused2) {
                    if (FoldableDisplaySwitchTrackingInteractor.DEBUG) {
                        Log.d("FoldableDisplaySwitch", "new state interrupted, entering cool down");
                    }
                    StateFlowImpl stateFlowImpl2 = this.this$0._displaySwitchState;
                    DisplaySwitchState.Corrupted corrupted = new DisplaySwitchState.Corrupted();
                    corrupted.newDeviceState = r0;
                    VarHandle.storeStoreFence();
                    stateFlowImpl2.getClass();
                    stateFlowImpl2.updateState(null, corrupted);
                    FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor = this.this$0;
                    CoroutineScope coroutineScope = this.$$this$launch;
                    if (!foldableDisplaySwitchTrackingInteractor.isCoolingDown) {
                        foldableDisplaySwitchTrackingInteractor.isCoolingDown = true;
                        BuildersKt.launch$default(coroutineScope, null, null, new FoldableDisplaySwitchTrackingInteractor$startCoolDown$1(foldableDisplaySwitchTrackingInteractor, null), 3);
                    }
                }
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return unit;
                }
                ResultKt.throwOnFailure(obj);
                DeviceStateRepository$DeviceState deviceStateRepository$DeviceState = (DeviceStateRepository$DeviceState) r0.previousValue;
                DeviceStateRepository$DeviceState deviceStateRepository$DeviceState2 = (DeviceStateRepository$DeviceState) r0.newValue;
                if (!this.this$0.isCoolingDown) {
                    if (FoldableDisplaySwitchTrackingInteractor.DEBUG) {
                        Log.d("FoldableDisplaySwitch", "received previousState=" + deviceStateRepository$DeviceState + ", newState=" + deviceStateRepository$DeviceState2);
                    }
                    StateFlowImpl stateFlowImpl3 = this.this$0._displaySwitchState;
                    DisplaySwitchState.Switching switching = new DisplaySwitchState.Switching();
                    switching.newDeviceState = deviceStateRepository$DeviceState2;
                    VarHandle.storeStoreFence();
                    stateFlowImpl3.getClass();
                    stateFlowImpl3.updateState(null, switching);
                    long j = FoldableDisplaySwitchTrackingInteractor.SCREEN_EVENT_TIMEOUT;
                    C04662 c04662 = new C04662(this.this$0, deviceStateRepository$DeviceState2, null);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = deviceStateRepository$DeviceState2;
                    this.label = 1;
                    if (TimeoutKt.m2670withTimeoutKLykuaI(j, c04662, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return unit;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = FoldableDisplaySwitchTrackingInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.collectLatest(r2, r3, r8) == r1) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r8.label
                r3 = 1
                r4 = 2
                r5 = 0
                if (r2 == 0) goto L25
                if (r2 == r3) goto L1d
                if (r2 != r4) goto L15
                kotlin.ResultKt.throwOnFailure(r9)
                goto L63
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1d:
                java.lang.Object r2 = r8.L$1
                kotlinx.coroutines.flow.MutableStateFlow r2 = (kotlinx.coroutines.flow.MutableStateFlow) r2
                kotlin.ResultKt.throwOnFailure(r9)
                goto L42
            L25:
                kotlin.ResultKt.throwOnFailure(r9)
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r9 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.this
                kotlinx.coroutines.flow.StateFlowImpl r2 = r9._displaySwitchState
                com.android.systemui.display.data.repository.DeviceStateRepositoryImpl r6 = r9.deviceStateRepository
                kotlinx.coroutines.flow.ReadonlyStateFlow r6 = r6.state
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$1 r7 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$1
                r7.<init>(r9, r5)
                r8.L$0 = r0
                r8.L$1 = r2
                r8.label = r3
                java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.first(r6, r7, r8)
                if (r9 != r1) goto L42
                goto L62
            L42:
                com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r9 = (com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState) r9
                com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle r3 = new com.android.systemui.unfold.domain.interactor.DisplaySwitchState$Idle
                r6 = 0
                r3.<init>(r9, r6)
                r2.setValue(r3)
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r9 = com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.this
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 r2 = r9.displaySwitchStarted
                com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$2 r3 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$start$1$2
                r3.<init>(r9, r0, r5)
                r8.L$0 = r5
                r8.L$1 = r5
                r8.label = r4
                java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.collectLatest(r2, r3, r8)
                if (r8 != r1) goto L63
            L62:
                return r1
            L63:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        COOL_DOWN_DURATION = DurationKt.toDuration(2, durationUnit);
        SCREEN_EVENT_TIMEOUT = DurationKt.toDuration(15, durationUnit);
    }

    public FoldableDisplaySwitchTrackingInteractor(DeviceStateRepositoryImpl deviceStateRepositoryImpl, PowerInteractor powerInteractor, UnfoldTransitionInteractor unfoldTransitionInteractor, AnimationStatusRepositoryImpl animationStatusRepositoryImpl, KeyguardInteractor keyguardInteractor, SystemClock systemClock, CoroutineScope coroutineScope) {
        this.deviceStateRepository = deviceStateRepositoryImpl;
        this.powerInteractor = powerInteractor;
        this.unfoldTransitionInteractor = unfoldTransitionInteractor;
        this.animationStatusRepository = animationStatusRepositoryImpl;
        this.keyguardInteractor = keyguardInteractor;
        this.systemClock = systemClock;
        this.scope = coroutineScope;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(DisplaySwitchState.Unknown.INSTANCE);
        this._displaySwitchState = stateFlowImplMutableStateFlow;
        this.displaySwitchState = stateFlowImplMutableStateFlow;
        SafeFlow safeFlowPairwise = FlowKt.pairwise(deviceStateRepositoryImpl.state);
        int i = 0;
        FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 = new FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1(i);
        foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = safeFlowPairwise;
        foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.displaySwitchStarted = foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1;
        Flow flow = unfoldTransitionInteractor.unfoldTransitionStatus;
        FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$2 foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$2 = new FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$2(2);
        foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$2.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 flowKt__LimitKt$drop$$inlined$unsafeFlow$1Drop = kotlinx.coroutines.flow.FlowKt.drop(powerInteractor.screenPowerState);
        FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$2 foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$22 = new FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$2(i);
        foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$22.$this_unsafeTransform$inlined = flowKt__LimitKt$drop$$inlined$unsafeFlow$1Drop;
        VarHandle.storeStoreFence();
        FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 flowKt__LimitKt$drop$$inlined$unsafeFlow$1Drop2 = kotlinx.coroutines.flow.FlowKt.drop(powerInteractor.detailedWakefulness);
        FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$12 = new FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1(1);
        foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = flowKt__LimitKt$drop$$inlined$unsafeFlow$1Drop2;
        foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.startOrEndEvent = kotlinx.coroutines.flow.FlowKt.merge(foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1, kotlinx.coroutines.flow.FlowKt.merge(foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$22, foldableDisplaySwitchTrackingInteractor$special$$inlined$filter$12, foldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$2));
    }

    public static final boolean access$sleepWithScreenOff(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, WakefulnessModel wakefulnessModel) {
        foldableDisplaySwitchTrackingInteractor.getClass();
        return wakefulnessModel.internalWakefulnessState == WakefulnessState.ASLEEP && !((Boolean) foldableDisplaySwitchTrackingInteractor.keyguardInteractor.isAodAvailable.$$delegate_0.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        if (r12 == r2) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0106 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$waitForDisplaySwitch(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r10, com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$waitForDisplaySwitch(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor, com.android.systemui.display.data.repository.DeviceStateRepository$DeviceState, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$waitForGoToSleepWithScreenOff(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws java.lang.Throwable {
        /*
            r9.getClass()
            boolean r0 = r10 instanceof com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$1
            if (r0 == 0) goto L16
            r0 = r10
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$1 r0 = (com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$1 r0 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$waitForGoToSleepWithScreenOff$1
            r0.<init>(r9, r10)
        L1b:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            int r9 = r0.I$2
            long r1 = r0.J$0
            java.lang.Object r3 = r0.L$3
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r3 = r0.L$2
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r0.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r0 = r0.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L3e
            goto L90
        L3e:
            r10 = move-exception
            goto L9e
        L40:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L48:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.concurrent.ThreadLocalRandom r10 = java.util.concurrent.ThreadLocalRandom.current()
            int r10 = r10.nextInt()
            r4 = 4096(0x1000, double:2.0237E-320)
            java.lang.String r2 = "FoldableDisplaySwitch"
            java.lang.String r6 = "waitForGoToSleepWithScreenOff()"
            android.os.Trace.asyncTraceForTrackBegin(r4, r2, r6, r10)
            com.android.systemui.power.domain.interactor.PowerInteractor r6 = r9.powerInteractor     // Catch: java.lang.Throwable -> L98
            kotlinx.coroutines.flow.StateFlow r6 = r6.detailedWakefulness     // Catch: java.lang.Throwable -> L98
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1 r7 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$special$$inlined$filter$1     // Catch: java.lang.Throwable -> L98
            r8 = 2
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L98
            r7.$this_unsafeTransform$inlined = r6     // Catch: java.lang.Throwable -> L98
            r7.this$0 = r9     // Catch: java.lang.Throwable -> L98
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L98
            r9 = 0
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L98
            r0.L$1 = r9     // Catch: java.lang.Throwable -> L98
            r0.L$2 = r2     // Catch: java.lang.Throwable -> L98
            r0.L$3 = r9     // Catch: java.lang.Throwable -> L98
            r9 = 0
            r0.I$0 = r9     // Catch: java.lang.Throwable -> L98
            r0.J$0 = r4     // Catch: java.lang.Throwable -> L98
            r0.I$1 = r9     // Catch: java.lang.Throwable -> L98
            r0.I$2 = r10     // Catch: java.lang.Throwable -> L98
            r0.I$3 = r9     // Catch: java.lang.Throwable -> L98
            r0.label = r3     // Catch: java.lang.Throwable -> L98
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.first(r0, r7)     // Catch: java.lang.Throwable -> L98
            if (r9 != r1) goto L8b
            return r1
        L8b:
            r1 = r10
            r10 = r9
            r9 = r1
            r3 = r2
            r1 = r4
        L90:
            com.android.systemui.power.shared.model.WakefulnessModel r10 = (com.android.systemui.power.shared.model.WakefulnessModel) r10     // Catch: java.lang.Throwable -> L3e
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r9)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L98:
            r9 = move-exception
            r1 = r10
            r10 = r9
            r9 = r1
            r3 = r2
            r1 = r4
        L9e:
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$waitForGoToSleepWithScreenOff(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$waitForScreenTurnedOn(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$waitForScreenTurnedOn$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$waitForScreenTurnedOn$1 r0 = (com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$waitForScreenTurnedOn$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$waitForScreenTurnedOn$1 r0 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$waitForScreenTurnedOn$1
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
            goto L91
        L3e:
            r8 = move-exception
            goto L9f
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
            java.lang.String r2 = "FoldableDisplaySwitch"
            java.lang.String r6 = "waitForScreenTurnedOn()"
            android.os.Trace.asyncTraceForTrackBegin(r4, r2, r6, r8)
            com.android.systemui.power.domain.interactor.PowerInteractor r7 = r7.powerInteractor     // Catch: java.lang.Throwable -> L99
            kotlinx.coroutines.flow.StateFlow r7 = r7.screenPowerState     // Catch: java.lang.Throwable -> L99
            kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1 r7 = kotlinx.coroutines.flow.FlowKt.drop(r7)     // Catch: java.lang.Throwable -> L99
            com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$2 r6 = new com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor$anyEndEventFlow$$inlined$filter$2     // Catch: java.lang.Throwable -> L99
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L99
            r6.$this_unsafeTransform$inlined = r7     // Catch: java.lang.Throwable -> L99
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L99
            r7 = 0
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L99
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L99
            r0.L$2 = r2     // Catch: java.lang.Throwable -> L99
            r0.L$3 = r7     // Catch: java.lang.Throwable -> L99
            r7 = 0
            r0.I$0 = r7     // Catch: java.lang.Throwable -> L99
            r0.J$0 = r4     // Catch: java.lang.Throwable -> L99
            r0.I$1 = r7     // Catch: java.lang.Throwable -> L99
            r0.I$2 = r8     // Catch: java.lang.Throwable -> L99
            r0.I$3 = r7     // Catch: java.lang.Throwable -> L99
            r0.label = r3     // Catch: java.lang.Throwable -> L99
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r0, r6)     // Catch: java.lang.Throwable -> L99
            if (r7 != r1) goto L8c
            return r1
        L8c:
            r1 = r8
            r8 = r7
            r7 = r1
            r3 = r2
            r1 = r4
        L91:
            com.android.systemui.power.shared.model.ScreenPowerState r8 = (com.android.systemui.power.shared.model.ScreenPowerState) r8     // Catch: java.lang.Throwable -> L3e
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L99:
            r7 = move-exception
            r1 = r8
            r8 = r7
            r7 = r1
            r3 = r2
            r1 = r4
        L9f:
            android.os.Trace.asyncTraceForTrackEnd(r1, r3, r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor.access$waitForScreenTurnedOn(com.android.systemui.unfold.domain.interactor.FoldableDisplaySwitchTrackingInteractor, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
    }
}
