package com.android.keyguard;

import android.R;
import android.app.NotificationManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Trace;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockTickRate;
import com.android.systemui.plugins.keyguard.ui.clocks.TimeFormatKind;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shared.regionsampling.RegionDarkness;
import com.android.systemui.shared.regionsampling.RegionSampler;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockEventController {
    public AlarmData alarmData;
    public ClockEventController$batteryCallback$1 batteryCallback;
    public BatteryController batteryController;
    public Executor bgExecutor;
    public BroadcastDispatcher broadcastDispatcher;
    public ClockController clock;
    public ClockEventController$clockListener$1 clockListener;
    public ClockEventController$configListener$1 configListener;
    public ConfigurationController configurationController;
    public Context context;
    public StateFlowImpl dozeAmount;
    public Lazy dozingToLockscreenViewModel;
    public boolean isCharging;
    public boolean isKeyguardVisible;
    public boolean isPreview;
    public boolean isRegistered;
    public KeyguardTransitionInteractor keyguardTransitionInteractor;
    public KeyguardUpdateMonitor keyguardUpdateMonitor;
    public ClockEventController$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    public StateFlowImpl largeClockBounds;
    public StateFlowImpl largeClockMaxSize;
    public ClockEventController$connectClock$11 largeClockOnAttachStateChangeListener;
    public boolean largeClockOnSecondaryDisplay;
    public RegionSampler largeRegionSampler;
    public TimeListener largeTimeListener;
    public ClockEventController$localeBroadcastReceiver$1 localeBroadcastReceiver;
    public Logger logger;
    public DelayableExecutor mainExecutor;
    public ClockEventController$connectClock$10$onViewAttachedToWindow$1$1 onGlobalLayoutListener;
    public boolean regionSamplingEnabled;
    public Resources resources;
    public StateFlowImpl smallClockBounds;
    public ViewGroup smallClockFrame;
    public StateFlowImpl smallClockMaxSize;
    public ClockEventController$connectClock$10 smallClockOnAttachStateChangeListener;
    public RegionSampler smallRegionSampler;
    public TimeListener smallTimeListener;
    public UserTracker userTracker;
    public WeatherData weatherData;
    public ZenData zenData;
    public ClockEventController$zenModeCallback$1 zenModeCallback;
    public ZenModeController zenModeController;
    public ZenModeInteractor zenModeInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TimeListener {
        public final ClockFaceController clockFace;
        public final DelayableExecutor executor;
        public boolean isRunning;
        public final ClockEventController$TimeListener$predrawListener$1 predrawListener;
        public final RunnableC05611 secondsRunnable;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ClockTickRate.values().length];
                try {
                    iArr[ClockTickRate.PER_MINUTE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ClockTickRate.PER_SECOND.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ClockTickRate.PER_FRAME.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public TimeListener(ClockFaceController clockFaceController, DelayableExecutor delayableExecutor) {
            this.clockFace = clockFaceController;
            this.executor = delayableExecutor;
            ClockEventController$TimeListener$predrawListener$1 clockEventController$TimeListener$predrawListener$1 = new ClockEventController$TimeListener$predrawListener$1();
            clockEventController$TimeListener$predrawListener$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.predrawListener = clockEventController$TimeListener$predrawListener$1;
            RunnableC05611 runnableC05611 = new RunnableC05611(1);
            runnableC05611.this$0 = this;
            VarHandle.storeStoreFence();
            this.secondsRunnable = runnableC05611;
        }

        public final void stop() {
            if (this.isRunning) {
                this.isRunning = false;
                this.clockFace.getView().getViewTreeObserver().removeOnPreDrawListener(this.predrawListener);
            }
        }

        public final void update(boolean z) {
            if (!z) {
                stop();
                return;
            }
            if (this.isRunning) {
                return;
            }
            this.isRunning = true;
            ClockFaceController clockFaceController = this.clockFace;
            int i = WhenMappings.$EnumSwitchMapping$0[clockFaceController.getConfig().getTickRate().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    ((ExecutorImpl) this.executor).execute(this.secondsRunnable);
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    clockFaceController.getView().getViewTreeObserver().addOnPreDrawListener(this.predrawListener);
                    clockFaceController.getView().invalidate();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.ClockEventController$bind$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.keyguard.ClockEventController$bind$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ClockEventController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ClockEventController clockEventController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = clockEventController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.listenForDnd(coroutineScope);
                this.this$0.listenForDozeAmountTransition(coroutineScope);
                this.this$0.listenForAnyStateToAodTransition(coroutineScope);
                this.this$0.listenForAnyStateToLockscreenTransition(coroutineScope);
                this.this$0.listenForAnyStateToDozingTransition(coroutineScope);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass3 anonymousClass3 = ClockEventController.this.new AnonymousClass3((Continuation) obj3);
            anonymousClass3.L$0 = (LifecycleOwner) obj;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(ClockEventController.this, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.keyguard.ClockEventController$listenForAnyStateToAodTransition$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockEventController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            int i2 = 1;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            KeyguardTransitionInteractor keyguardTransitionInteractor = ClockEventController.this.keyguardTransitionInteractor;
            Edge.Companion companion = Edge.Companion;
            Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(null, KeyguardState.AOD, 1));
            ClockEventController clockEventController = ClockEventController.this;
            C05591.C00341 c00341 = new C05591.C00341(i2);
            c00341.this$0 = clockEventController;
            VarHandle.storeStoreFence();
            this.label = 1;
            ClockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$2$2 clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$2$2 = new ClockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$2$2();
            clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$2$2.$this_unsafeFlow = c00341;
            VarHandle.storeStoreFence();
            ClockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$1$2 clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$1$2 = new ClockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$1$2();
            clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$2$2;
            VarHandle.storeStoreFence();
            Object objCollect = flowTransition.collect(clockEventController$listenForAnyStateToAodTransition$1$invokeSuspend$$inlined$filter$1$2, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.ClockEventController$listenForAnyStateToDozingTransition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05571 extends SuspendLambda implements Function2 {
        int label;

        public C05571(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockEventController.this.new C05571(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05571) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            KeyguardTransitionInteractor keyguardTransitionInteractor = ClockEventController.this.keyguardTransitionInteractor;
            Edge.Companion companion = Edge.Companion;
            Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(null, KeyguardState.DOZING, 1));
            ClockEventController clockEventController = ClockEventController.this;
            C05591.C00341 c00341 = new C05591.C00341(2);
            c00341.this$0 = clockEventController;
            VarHandle.storeStoreFence();
            this.label = 1;
            ClockEventController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2 clockEventController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2 = new ClockEventController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2();
            clockEventController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c00341;
            VarHandle.storeStoreFence();
            Object objCollect = flowTransition.collect(clockEventController$listenForAnyStateToDozingTransition$1$invokeSuspend$$inlined$filter$1$2, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.ClockEventController$listenForAnyStateToLockscreenTransition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05581 extends SuspendLambda implements Function2 {
        int label;

        public C05581(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockEventController.this.new C05581(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05581) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            KeyguardTransitionInteractor keyguardTransitionInteractor = ClockEventController.this.keyguardTransitionInteractor;
            Edge.Companion companion = Edge.Companion;
            Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(null, KeyguardState.LOCKSCREEN, 1));
            ClockEventController clockEventController = ClockEventController.this;
            C05591.C00341 c00341 = new C05591.C00341(3);
            c00341.this$0 = clockEventController;
            VarHandle.storeStoreFence();
            this.label = 1;
            ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$3$2 clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$3$2 = new ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$3$2();
            clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$3$2.$this_unsafeFlow = c00341;
            VarHandle.storeStoreFence();
            ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$2$2 clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$2$2 = new ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$2$2();
            clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$2$2.$this_unsafeFlow = clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$3$2;
            VarHandle.storeStoreFence();
            ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2 clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2 = new ClockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2();
            clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$2$2;
            VarHandle.storeStoreFence();
            Object objCollect = flowTransition.collect(clockEventController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.ClockEventController$listenForDnd$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05591 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.keyguard.ClockEventController$listenForDnd$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00341 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ ClockEventController this$0;

            public /* synthetic */ C00341(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int i = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                switch (i) {
                    case 0:
                        ZenMode zenMode = (ZenMode) obj;
                        int i2 = 0;
                        int iZenModeFromInterruptionFilter = (zenMode == null || !zenMode.isActive()) ? 0 : NotificationManager.zenModeFromInterruptionFilter(zenMode.mRule.getInterruptionFilter(), 1);
                        ClockEventController clockEventController = this.this$0;
                        clockEventController.getClass();
                        ZenData.ZenMode zenModeFromInt = ZenData.ZenMode.Companion.fromInt(iZenModeFromInterruptionFilter);
                        if (zenModeFromInt != null) {
                            ZenData zenData = new ZenData(zenModeFromInt, zenModeFromInt == ZenData.ZenMode.OFF ? "dnd_is_off" : "dnd_is_on");
                            DelayableExecutor delayableExecutor = clockEventController.mainExecutor;
                            ClockEventController$handleZenMode$3$1 clockEventController$handleZenMode$3$1 = new ClockEventController$handleZenMode$3$1(i2);
                            clockEventController$handleZenMode$3$1.this$0 = clockEventController;
                            clockEventController$handleZenMode$3$1.$data = zenData;
                            VarHandle.storeStoreFence();
                            ((ExecutorImpl) delayableExecutor).execute(clockEventController$handleZenMode$3$1);
                            clockEventController.zenData = zenData;
                        } else {
                            Logger logger = clockEventController.logger;
                            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new ClockEventController$$ExternalSyntheticLambda2(3), null);
                            logMessageObtain.setStr1(String.valueOf(zenModeFromInt));
                            logMessageObtain.setInt1(iZenModeFromInterruptionFilter);
                            logger.getBuffer().commit(logMessageObtain);
                        }
                        break;
                    case 1:
                        this.this$0.handleDoze(1.0f);
                        break;
                    case 2:
                        this.this$0.handleDoze(1.0f);
                        break;
                    case 3:
                        this.this$0.handleDoze(0.0f);
                        break;
                    default:
                        this.this$0.handleDoze(((TransitionStep) obj).value);
                        break;
                }
                return unit;
            }
        }

        public C05591(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockEventController.this.new C05591(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((C05591) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ClockEventController clockEventController = ClockEventController.this;
                ReadonlyStateFlow readonlyStateFlow = clockEventController.zenModeInteractor.dndMode;
                C00341 c00341 = new C00341(0);
                c00341.this$0 = clockEventController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(c00341, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.keyguard.ClockEventController$listenForDozeAmountTransition$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05601 extends SuspendLambda implements Function2 {
        int label;

        public C05601(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ClockEventController.this.new C05601(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C05601) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            KeyguardTransitionInteractor keyguardTransitionInteractor = ClockEventController.this.keyguardTransitionInteractor;
            Edge.Companion companion = Edge.Companion;
            KeyguardState keyguardState = KeyguardState.AOD;
            KeyguardState keyguardState2 = KeyguardState.LOCKSCREEN;
            Flow flowTransition = keyguardTransitionInteractor.transition(new Edge.StateToState(keyguardState, keyguardState2));
            ClockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$map$1 clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$map$1 = new ClockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$map$1();
            clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
            VarHandle.storeStoreFence();
            ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$map$1, ClockEventController.this.keyguardTransitionInteractor.transition(new Edge.StateToState(keyguardState2, keyguardState)));
            ClockEventController clockEventController = ClockEventController.this;
            C05591.C00341 c00341 = new C05591.C00341(4);
            c00341.this$0 = clockEventController;
            VarHandle.storeStoreFence();
            this.label = 1;
            ClockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$filter$1$2 clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$filter$1$2 = new ClockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$filter$1$2();
            clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = c00341;
            VarHandle.storeStoreFence();
            Object objCollect = channelLimitedFlowMergeMerge.collect(clockEventController$listenForDozeAmountTransition$1$invokeSuspend$$inlined$filter$1$2, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.ClockEventController$registerListeners$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC05611 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ RunnableC05611(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((ClockEventController) this.this$0).zenModeCallback.onNextAlarmChanged();
                    break;
                default:
                    TimeListener timeListener = (TimeListener) this.this$0;
                    if (timeListener.isRunning) {
                        timeListener.executor.executeDelayed(this, 990L);
                        ((TimeListener) this.this$0).clockFace.getEvents().onTimeTick();
                        break;
                    }
                    break;
            }
        }
    }

    public static TimeFormatKind getTimeFormatKind$default(ClockEventController clockEventController) {
        clockEventController.getClass();
        return TimeFormatKind.Companion.getFromContext(clockEventController.context, ((UserTrackerImpl) clockEventController.userTracker).getUserId());
    }

    public final RepeatWhenAttachedKt$repeatWhenAttached$1 bind(View view) {
        Logger logger = this.logger;
        ClockEventController$$ExternalSyntheticLambda2 clockEventController$$ExternalSyntheticLambda2 = new ClockEventController$$ExternalSyntheticLambda2(0);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, clockEventController$$ExternalSyntheticLambda2, null);
        logMessageObtain.setStr1(String.valueOf(view));
        logger.getBuffer().commit(logMessageObtain);
        return RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass3(null), 3);
    }

    public final boolean getShouldTimeListenerRun() {
        return !this.isPreview && this.isKeyguardVisible && ((Number) this.dozeAmount.getValue()).floatValue() < 0.99f;
    }

    public final void handleDoze(float f) {
        StateFlowImpl stateFlowImpl = this.dozeAmount;
        if (this.isPreview) {
            ClockEventController$$ExternalSyntheticOutline0.m(f, stateFlowImpl, (Object) null);
            return;
        }
        ClockController clockController = this.clock;
        if (clockController != null) {
            Trace.beginSection("ClockEventController#smallClock.animations.doze");
            clockController.getSmallClock().getAnimations().doze(f);
            Trace.endSection();
            Trace.beginSection("ClockEventController#largeClock.animations.doze");
            clockController.getLargeClock().getAnimations().doze(f);
            Trace.endSection();
        }
        TimeListener timeListener = this.smallTimeListener;
        if (timeListener != null) {
            timeListener.update(f < 0.99f);
        }
        TimeListener timeListener2 = this.largeTimeListener;
        if (timeListener2 != null) {
            timeListener2.update(f < 0.99f);
        }
        ClockEventController$$ExternalSyntheticOutline0.m(f, stateFlowImpl, (Object) null);
    }

    public final Job listenForAnyStateToAodTransition(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final Job listenForAnyStateToDozingTransition(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C05571(null), 7);
    }

    public final Job listenForAnyStateToLockscreenTransition(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C05581(null), 7);
    }

    public final Job listenForDnd(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C05591(null), 7);
    }

    public final Job listenForDozeAmountTransition(CoroutineScope coroutineScope) {
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C05601(null), 7);
    }

    public final void registerListeners() {
        if (this.isRegistered) {
            return;
        }
        this.isRegistered = true;
        Logger.i$default(this.logger, ClockEventController$$ExternalSyntheticOutline0.m("registerListeners(isPreview = ", ")", this.isPreview), null, 2, null);
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this.localeBroadcastReceiver, new IntentFilter("android.intent.action.LOCALE_CHANGED"), null, null, 0, 60);
        this.configurationController.addCallback(this.configListener);
        ((BatteryControllerImpl) this.batteryController).addCallback(this.batteryCallback);
        this.keyguardUpdateMonitor.registerCallback(this.keyguardUpdateMonitorCallback);
        ((ZenModeControllerImpl) this.zenModeController).addCallback(this.zenModeCallback);
        TimeListener timeListener = this.smallTimeListener;
        if (timeListener != null) {
            timeListener.update(getShouldTimeListenerRun());
        }
        TimeListener timeListener2 = this.largeTimeListener;
        if (timeListener2 != null) {
            timeListener2.update(getShouldTimeListenerRun());
        }
        Executor executor = this.bgExecutor;
        RunnableC05611 runnableC05611 = new RunnableC05611(0);
        runnableC05611.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC05611);
    }

    public final void setClock(ClockController clockController) {
        ViewTreeObserver viewTreeObserver;
        ClockEventController clockEventController = this;
        ClockController clockController2 = clockEventController.clock;
        if (clockController2 != null) {
            ClockEventController$connectClock$10 clockEventController$connectClock$10 = clockEventController.smallClockOnAttachStateChangeListener;
            if (clockEventController$connectClock$10 != null) {
                clockController2.getSmallClock().getView().removeOnAttachStateChangeListener(clockEventController$connectClock$10);
                ViewGroup viewGroup = clockEventController.smallClockFrame;
                if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(clockEventController.onGlobalLayoutListener);
                }
            }
            ClockEventController$connectClock$11 clockEventController$connectClock$11 = clockEventController.largeClockOnAttachStateChangeListener;
            if (clockEventController$connectClock$11 != null) {
                clockController2.getLargeClock().getView().removeOnAttachStateChangeListener(clockEventController$connectClock$11);
            }
        }
        clockEventController.clock = clockController;
        Logger logger = clockEventController.logger;
        if (clockController == null) {
            return;
        }
        String string = clockController.toString();
        ClockEventController$$ExternalSyntheticLambda2 clockEventController$$ExternalSyntheticLambda2 = new ClockEventController$$ExternalSyntheticLambda2(4);
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), logLevel, clockEventController$$ExternalSyntheticLambda2, null);
        logMessageObtain.setStr1(string);
        logger.getBuffer().commit(logMessageObtain);
        clockController.getEventListeners().attach(clockEventController.clockListener);
        TypedValue typedValue = new TypedValue();
        int i = 1;
        clockEventController.context.getTheme().resolveAttribute(R.attr.isLightTheme, typedValue, true);
        clockController.initialize(typedValue.data == 0, ((Number) clockEventController.dozeAmount.getValue()).floatValue(), 0.0f);
        if (clockEventController.regionSamplingEnabled) {
            View view = clockController.getSmallClock().getView();
            DelayableExecutor delayableExecutor = clockEventController.mainExecutor;
            Executor executor = clockEventController.bgExecutor;
            boolean z = clockEventController.regionSamplingEnabled;
            ClockEventController$connectClock$3 clockEventController$connectClock$3 = new ClockEventController$connectClock$3(0, clockEventController, ClockEventController.class, "updateColors", "updateColors()V", 0);
            ClockEventController$$ExternalSyntheticLambda11 clockEventController$$ExternalSyntheticLambda11 = new ClockEventController$$ExternalSyntheticLambda11();
            clockEventController$$ExternalSyntheticLambda11.f$0 = clockEventController$connectClock$3;
            VarHandle.storeStoreFence();
            RegionSampler regionSampler = new RegionSampler(view, delayableExecutor, executor, z, clockEventController$$ExternalSyntheticLambda11);
            regionSampler.startRegionSampler();
            clockEventController.smallRegionSampler = regionSampler;
            View view2 = clockController.getLargeClock().getView();
            DelayableExecutor delayableExecutor2 = clockEventController.mainExecutor;
            Executor executor2 = clockEventController.bgExecutor;
            boolean z2 = clockEventController.regionSamplingEnabled;
            clockEventController = this;
            ClockEventController$connectClock$5 clockEventController$connectClock$5 = new ClockEventController$connectClock$5(0, clockEventController, ClockEventController.class, "updateColors", "updateColors()V", 0);
            ClockEventController$$ExternalSyntheticLambda11 clockEventController$$ExternalSyntheticLambda112 = new ClockEventController$$ExternalSyntheticLambda11();
            clockEventController$$ExternalSyntheticLambda112.f$0 = clockEventController$connectClock$5;
            VarHandle.storeStoreFence();
            RegionSampler regionSampler2 = new RegionSampler(view2, delayableExecutor2, executor2, z2, clockEventController$$ExternalSyntheticLambda112);
            regionSampler2.startRegionSampler();
            clockEventController.largeRegionSampler = regionSampler2;
            clockEventController.updateColors();
        } else {
            clockEventController.updateColors();
        }
        clockEventController.updateFontSizes();
        DelayableExecutor delayableExecutor3 = clockEventController.mainExecutor;
        TimeListener timeListener = clockEventController.smallTimeListener;
        if (timeListener != null) {
            timeListener.stop();
        }
        TimeListener timeListener2 = clockEventController.largeTimeListener;
        if (timeListener2 != null) {
            timeListener2.stop();
        }
        clockEventController.smallTimeListener = null;
        clockEventController.largeTimeListener = null;
        ClockController clockController3 = clockEventController.clock;
        if (clockController3 != null) {
            TimeListener timeListener3 = new TimeListener(clockController3.getSmallClock(), delayableExecutor3);
            timeListener3.update(clockEventController.getShouldTimeListenerRun());
            clockEventController.smallTimeListener = timeListener3;
            TimeListener timeListener4 = new TimeListener(clockController3.getLargeClock(), delayableExecutor3);
            timeListener4.update(clockEventController.getShouldTimeListenerRun());
            clockEventController.largeTimeListener = timeListener4;
        }
        WeatherData weatherData = clockEventController.weatherData;
        if (weatherData != null) {
            LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), logLevel, new ClockEventController$$ExternalSyntheticLambda2(i), null);
            logMessageObtain2.setStr1(String.valueOf(weatherData));
            logger.getBuffer().commit(logMessageObtain2);
            clockController.getEvents().onWeatherDataChanged(weatherData);
        }
        ZenData zenData = clockEventController.zenData;
        if (zenData != null) {
            clockController.getEvents().onZenDataChanged(zenData);
        }
        AlarmData alarmData = clockEventController.alarmData;
        if (alarmData != null) {
            clockController.getEvents().onAlarmDataChanged(alarmData);
        }
        ClockEventController$connectClock$10 clockEventController$connectClock$102 = new ClockEventController$connectClock$10();
        clockEventController$connectClock$102.$clock = clockController;
        clockEventController$connectClock$102.this$0 = clockEventController;
        VarHandle.storeStoreFence();
        clockEventController.smallClockOnAttachStateChangeListener = clockEventController$connectClock$102;
        clockController.getSmallClock().getView().addOnAttachStateChangeListener(clockEventController.smallClockOnAttachStateChangeListener);
        ClockEventController$connectClock$11 clockEventController$connectClock$112 = new ClockEventController$connectClock$11();
        clockEventController$connectClock$112.$clock = clockController;
        clockEventController$connectClock$112.this$0 = clockEventController;
        VarHandle.storeStoreFence();
        clockEventController.largeClockOnAttachStateChangeListener = clockEventController$connectClock$112;
        clockController.getLargeClock().getView().addOnAttachStateChangeListener(clockEventController.largeClockOnAttachStateChangeListener);
    }

    public final void unregisterListeners() {
        ViewTreeObserver viewTreeObserver;
        if (this.isRegistered) {
            this.isRegistered = false;
            Logger.i$default(this.logger, ClockEventController$$ExternalSyntheticOutline0.m("unregisterListeners(isPreview = ", ")", this.isPreview), null, 2, null);
            this.broadcastDispatcher.unregisterReceiver(this.localeBroadcastReceiver);
            this.configurationController.removeCallback(this.configListener);
            ((BatteryControllerImpl) this.batteryController).removeCallback(this.batteryCallback);
            this.keyguardUpdateMonitor.removeCallback(this.keyguardUpdateMonitorCallback);
            ((ZenModeControllerImpl) this.zenModeController).removeCallback(this.zenModeCallback);
            RegionSampler regionSampler = this.smallRegionSampler;
            if (regionSampler != null) {
                regionSampler.stopRegionSampler();
            }
            RegionSampler regionSampler2 = this.largeRegionSampler;
            if (regionSampler2 != null) {
                regionSampler2.stopRegionSampler();
            }
            TimeListener timeListener = this.smallTimeListener;
            if (timeListener != null) {
                timeListener.stop();
            }
            TimeListener timeListener2 = this.largeTimeListener;
            if (timeListener2 != null) {
                timeListener2.stop();
            }
            ClockController clockController = this.clock;
            if (clockController != null) {
                clockController.getSmallClock().getView().removeOnAttachStateChangeListener(this.smallClockOnAttachStateChangeListener);
                clockController.getLargeClock().getView().removeOnAttachStateChangeListener(this.largeClockOnAttachStateChangeListener);
            }
            ViewGroup viewGroup = this.smallClockFrame;
            if (viewGroup == null || (viewTreeObserver = viewGroup.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        }
    }

    public final void updateColors() {
        ClockFaceController largeClock;
        RegionDarkness regionDarkness;
        ClockFaceController smallClock;
        RegionDarkness regionDarkness2;
        TypedValue typedValue = new TypedValue();
        int i = 1;
        this.context.getTheme().resolveAttribute(R.attr.isLightTheme, typedValue, true);
        int i2 = 0;
        boolean zIsDark = typedValue.data == 0;
        if (!this.regionSamplingEnabled) {
            ClockController clockController = this.clock;
            if (clockController != null) {
                Logger logger = this.logger;
                int i3 = 2;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new ClockEventController$$ExternalSyntheticLambda2(i3), null);
                logMessageObtain.setBool1(zIsDark);
                logger.getBuffer().commit(logMessageObtain);
                ClockFaceController.Companion companion = ClockFaceController.Companion;
                ClockFaceController smallClock2 = clockController.getSmallClock();
                ClockEventController$$ExternalSyntheticLambda3 clockEventController$$ExternalSyntheticLambda3 = new ClockEventController$$ExternalSyntheticLambda3(i3);
                clockEventController$$ExternalSyntheticLambda3.f$0 = zIsDark;
                VarHandle.storeStoreFence();
                companion.updateTheme(smallClock2, clockEventController$$ExternalSyntheticLambda3);
                ClockFaceController largeClock2 = clockController.getLargeClock();
                ClockEventController$$ExternalSyntheticLambda3 clockEventController$$ExternalSyntheticLambda32 = new ClockEventController$$ExternalSyntheticLambda3(3);
                clockEventController$$ExternalSyntheticLambda32.f$0 = zIsDark;
                VarHandle.storeStoreFence();
                companion.updateTheme(largeClock2, clockEventController$$ExternalSyntheticLambda32);
                return;
            }
            return;
        }
        ClockController clockController2 = this.clock;
        if (clockController2 != null && (smallClock = clockController2.getSmallClock()) != null) {
            RegionSampler regionSampler = this.smallRegionSampler;
            boolean zIsDark2 = (regionSampler == null || (regionDarkness2 = regionSampler.regionDarkness) == null) ? zIsDark : regionDarkness2.isDark();
            ClockFaceController.Companion companion2 = ClockFaceController.Companion;
            ClockEventController$$ExternalSyntheticLambda3 clockEventController$$ExternalSyntheticLambda33 = new ClockEventController$$ExternalSyntheticLambda3(i2);
            clockEventController$$ExternalSyntheticLambda33.f$0 = zIsDark2;
            VarHandle.storeStoreFence();
            companion2.updateTheme(smallClock, clockEventController$$ExternalSyntheticLambda33);
        }
        ClockController clockController3 = this.clock;
        if (clockController3 == null || (largeClock = clockController3.getLargeClock()) == null) {
            return;
        }
        RegionSampler regionSampler2 = this.largeRegionSampler;
        if (regionSampler2 != null && (regionDarkness = regionSampler2.regionDarkness) != null) {
            zIsDark = regionDarkness.isDark();
        }
        ClockFaceController.Companion companion3 = ClockFaceController.Companion;
        ClockEventController$$ExternalSyntheticLambda3 clockEventController$$ExternalSyntheticLambda34 = new ClockEventController$$ExternalSyntheticLambda3(i);
        clockEventController$$ExternalSyntheticLambda34.f$0 = zIsDark;
        VarHandle.storeStoreFence();
        companion3.updateTheme(largeClock, clockEventController$$ExternalSyntheticLambda34);
    }

    public final void updateFontSizes() {
        ClockController clockController = this.clock;
        if (clockController != null) {
            clockController.getSmallClock().getEvents().onFontSettingChanged(this.resources.getDimensionPixelSize(R$dimen.small_clock_text_size));
            clockController.getLargeClock().getEvents().onFontSettingChanged(this.largeClockOnSecondaryDisplay ? this.resources.getDimensionPixelSize(R$dimen.presentation_clock_text_size) : this.resources.getDimensionPixelSize(R$dimen.large_clock_text_size));
        }
    }

    public static /* synthetic */ void getLargeClockOnAttachStateChangeListener$annotations() {
    }

    public static /* synthetic */ void getSmallClockOnAttachStateChangeListener$annotations() {
    }
}
