package com.android.systemui.statusbar.events;

import android.os.Process;
import android.provider.DeviceConfig;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.util.Assert;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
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
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemStatusAnimationSchedulerImpl implements CallbackController, Dumpable {
    public final StateFlowImpl _animationState;
    public final ReadonlyStateFlow animationState;
    public final SystemEventChipAnimationController chipAnimationController;
    public final SystemEventCoordinator coordinator;
    public final CoroutineScope coroutineScope;
    public StatusEvent currentlyDisplayedEvent;
    public Job currentlyRunningAnimationJob;
    public Job eventCancellationJob;
    public boolean hasPersistentDot;
    public final Set listeners;
    public final SystemStatusAnimationSchedulerLogger logger;
    public final StateFlowImpl scheduledEvent = StateFlowKt.MutableStateFlow(null);
    public final StatusBarWindowControllerStore statusBarWindowControllerStore;
    public final SystemClock systemClock;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03521 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C03521 c03521 = new C03521(3, (Continuation) obj3);
                c03521.L$0 = (SystemEventAnimationState) obj;
                c03521.L$1 = (StatusEvent) obj2;
                return c03521.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                SystemEventAnimationState systemEventAnimationState = (SystemEventAnimationState) this.L$0;
                StatusEvent statusEvent = (StatusEvent) this.L$1;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Pair(systemEventAnimationState, statusEvent);
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass2 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ SystemStatusAnimationSchedulerImpl this$0;

            public /* synthetic */ AnonymousClass2(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        Pair pair = (Pair) obj;
                        SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = this.this$0;
                        SystemEventAnimationState systemEventAnimationState = (SystemEventAnimationState) pair.component1();
                        StatusEvent statusEvent = (StatusEvent) pair.component2();
                        if (systemEventAnimationState == SystemEventAnimationState.AnimationQueued && statusEvent != null) {
                            systemStatusAnimationSchedulerImpl.getClass();
                            Assert.isMainThread();
                            systemStatusAnimationSchedulerImpl.hasPersistentDot = statusEvent.getForceVisible();
                            if (statusEvent.getShowAnimation() || !statusEvent.getForceVisible()) {
                                systemStatusAnimationSchedulerImpl.currentlyDisplayedEvent = statusEvent;
                                systemStatusAnimationSchedulerImpl.chipAnimationController.prepareChipAnimation(statusEvent.getViewCreator());
                                systemStatusAnimationSchedulerImpl.currentlyRunningAnimationJob = CoroutineTracingKt.launchTraced$default(systemStatusAnimationSchedulerImpl.coroutineScope, null, null, null, new SystemStatusAnimationSchedulerImpl$startAnimationLifecycle$1(systemStatusAnimationSchedulerImpl, statusEvent, null), 7);
                            } else {
                                StateFlowImpl stateFlowImpl = systemStatusAnimationSchedulerImpl._animationState;
                                SystemEventAnimationState systemEventAnimationState2 = SystemEventAnimationState.ShowingPersistentDot;
                                stateFlowImpl.getClass();
                                stateFlowImpl.updateState(null, systemEventAnimationState2);
                                systemStatusAnimationSchedulerImpl.notifyTransitionToPersistentDot(statusEvent);
                            }
                            systemStatusAnimationSchedulerImpl.scheduledEvent.setValue(null);
                        }
                        break;
                    default:
                        SystemEventAnimationState systemEventAnimationState3 = (SystemEventAnimationState) obj;
                        SystemStatusAnimationSchedulerLogger systemStatusAnimationSchedulerLogger = this.this$0.logger;
                        if (systemStatusAnimationSchedulerLogger != null) {
                            LogBuffer logBuffer = systemStatusAnimationSchedulerLogger.logBuffer;
                            LogMessage logMessageObtain = logBuffer.obtain("SystemStatusAnimationSchedulerLog", LogLevel.DEBUG, new SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0(2), null);
                            ((LogMessageImpl) logMessageObtain).str1 = systemEventAnimationState3.name();
                            logBuffer.commit(logMessageObtain);
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemStatusAnimationSchedulerImpl.this.new AnonymousClass1(continuation);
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
                SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = SystemStatusAnimationSchedulerImpl.this;
                Flow flowDebounce = FlowKt.debounce(FlowKt.flowCombine(systemStatusAnimationSchedulerImpl._animationState, systemStatusAnimationSchedulerImpl.scheduledEvent, new C03521(3, null)), 100L);
                SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl2 = SystemStatusAnimationSchedulerImpl.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
                anonymousClass2.this$0 = systemStatusAnimationSchedulerImpl2;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDebounce.collect(anonymousClass2, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemStatusAnimationSchedulerImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl = SystemStatusAnimationSchedulerImpl.this;
            StateFlowImpl stateFlowImpl = systemStatusAnimationSchedulerImpl._animationState;
            AnonymousClass1.AnonymousClass2 anonymousClass2 = new AnonymousClass1.AnonymousClass2(i2);
            anonymousClass2.this$0 = systemStatusAnimationSchedulerImpl;
            VarHandle.storeStoreFence();
            this.label = 1;
            stateFlowImpl.collect(anonymousClass2, this);
            return coroutineSingletons;
        }
    }

    public SystemStatusAnimationSchedulerImpl(SystemEventCoordinator systemEventCoordinator, SystemEventChipAnimationController systemEventChipAnimationController, StatusBarWindowControllerStore statusBarWindowControllerStore, DumpManager dumpManager, SystemClock systemClock, CoroutineScope coroutineScope, SystemStatusAnimationSchedulerLogger systemStatusAnimationSchedulerLogger) {
        this.coordinator = systemEventCoordinator;
        this.chipAnimationController = systemEventChipAnimationController;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.systemClock = systemClock;
        this.coroutineScope = coroutineScope;
        this.logger = systemStatusAnimationSchedulerLogger;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(SystemEventAnimationState.Idle);
        this._animationState = stateFlowImplMutableStateFlow;
        this.animationState = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.listeners = new LinkedHashSet();
        systemEventCoordinator.scheduler = this;
        dumpManager.registerCriticalDumpable("SystemStatusAnimationSchedulerImpl", this);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(null), 7);
    }

    public static final void access$runChipDisappearAnimation(SystemStatusAnimationSchedulerImpl systemStatusAnimationSchedulerImpl) {
        AnimatorSet animatorSetNotifyTransitionToPersistentDot;
        systemStatusAnimationSchedulerImpl.getClass();
        Assert.isMainThread();
        ArrayList arrayList = new ArrayList();
        Iterator it = systemStatusAnimationSchedulerImpl.listeners.iterator();
        while (it.hasNext()) {
            Animator animatorOnSystemEventAnimationFinish = ((SystemStatusAnimationCallback) it.next()).onSystemEventAnimationFinish(systemStatusAnimationSchedulerImpl.hasPersistentDot);
            if (animatorOnSystemEventAnimationFinish != null) {
                arrayList.add(animatorOnSystemEventAnimationFinish);
            }
        }
        arrayList.add(systemStatusAnimationSchedulerImpl.chipAnimationController.onSystemEventAnimationFinish(systemStatusAnimationSchedulerImpl.hasPersistentDot));
        if (systemStatusAnimationSchedulerImpl.hasPersistentDot && (animatorSetNotifyTransitionToPersistentDot = systemStatusAnimationSchedulerImpl.notifyTransitionToPersistentDot(systemStatusAnimationSchedulerImpl.currentlyDisplayedEvent)) != null) {
            arrayList.add(animatorSetNotifyTransitionToPersistentDot);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        StateFlowImpl stateFlowImpl = systemStatusAnimationSchedulerImpl._animationState;
        SystemEventAnimationState systemEventAnimationState = SystemEventAnimationState.AnimatingOut;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, systemEventAnimationState);
        SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1 systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1 = new SystemStatusAnimationSchedulerImpl$runChipAppearAnimation$1(1);
        systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1.this$0 = systemStatusAnimationSchedulerImpl;
        VarHandle.storeStoreFence();
        animatorSet.addListener(systemStatusAnimationSchedulerImpl$runChipAppearAnimation$1);
        animatorSet.start();
        systemStatusAnimationSchedulerImpl.currentlyDisplayedEvent = null;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        SystemStatusAnimationCallback systemStatusAnimationCallback = (SystemStatusAnimationCallback) obj;
        Assert.isMainThread();
        if (this.listeners.isEmpty()) {
            SystemEventCoordinator systemEventCoordinator = this.coordinator;
            ((BatteryControllerImpl) systemEventCoordinator.batteryController).addCallback(systemEventCoordinator.batteryStateListener);
            systemEventCoordinator.privacyController.addCallback(systemEventCoordinator.privacyStateListener);
            ConnectedDisplayEvent connectedDisplayEvent = new ConnectedDisplayEvent();
            connectedDisplayEvent.contentDescription = "";
            connectedDisplayEvent.viewCreator = new ConnectedDisplayEvent$$ExternalSyntheticLambda0();
            VarHandle.storeStoreFence();
            connectedDisplayEvent.contentDescription = systemEventCoordinator.context.getString(R.string.connected_display_icon_desc);
            systemEventCoordinator.connectedDisplayCollectionJob = FlowKt.launchIn(FlowKt.onEach(systemEventCoordinator.onDisplayConnectedFlow, new SystemEventCoordinator$startConnectedDisplayCollection$1(systemEventCoordinator, connectedDisplayEvent, null)), systemEventCoordinator.appScope);
        }
        this.listeners.add(systemStatusAnimationCallback);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("Scheduled event: ", this.scheduledEvent.getValue(), printWriter);
        printWriter.println("Currently displayed event: " + this.currentlyDisplayedEvent);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "Has persistent privacy dot: ", this.hasPersistentDot);
        printWriter.println("Animation state: " + this._animationState.getValue());
        printWriter.println("Listeners:");
        if (this.listeners.isEmpty()) {
            printWriter.println("(none)");
            return;
        }
        Iterator it = this.listeners.iterator();
        while (it.hasNext()) {
            printWriter.println("  " + ((SystemStatusAnimationCallback) it.next()));
        }
    }

    public final void notifyHidePersistentDot() {
        Assert.isMainThread();
        SystemStatusAnimationSchedulerLogger systemStatusAnimationSchedulerLogger = this.logger;
        if (systemStatusAnimationSchedulerLogger != null) {
            systemStatusAnimationSchedulerLogger.logBuffer.log("SystemStatusAnimationSchedulerLog", LogLevel.DEBUG, "Hide persistent dot callback invoked", null);
        }
        Set set = this.listeners;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((SystemStatusAnimationCallback) it.next()).onHidePersistentDot();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        new AnimatorSet().playTogether(arrayList);
    }

    public final AnimatorSet notifyTransitionToPersistentDot(StatusEvent statusEvent) {
        SystemStatusAnimationSchedulerLogger systemStatusAnimationSchedulerLogger = this.logger;
        if (systemStatusAnimationSchedulerLogger != null) {
            systemStatusAnimationSchedulerLogger.logBuffer.log("SystemStatusAnimationSchedulerLog", LogLevel.DEBUG, "Transition to persistent dot callback invoked", null);
        }
        Set set = this.listeners;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((SystemStatusAnimationCallback) it.next()).onSystemStatusAnimationTransitionToPersistentDot(statusEvent != null ? statusEvent.getContentDescription() : null);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    public final void onStatusEvent(StatusEvent statusEvent) {
        Job job;
        Assert.isMainThread();
        ((SystemClockImpl) this.systemClock).getClass();
        if ((android.os.SystemClock.uptimeMillis() - Process.getStartUptimeMillis() >= 5000 || statusEvent.getForceVisible()) && DeviceConfig.getBoolean("privacy", "enable_immersive_indicator", true)) {
            int priority = statusEvent.getPriority();
            StateFlowImpl stateFlowImpl = this.scheduledEvent;
            StatusEvent statusEvent2 = (StatusEvent) stateFlowImpl.getValue();
            int priority2 = statusEvent2 != null ? statusEvent2.getPriority() : -1;
            StateFlowImpl stateFlowImpl2 = this._animationState;
            SystemStatusAnimationSchedulerLogger systemStatusAnimationSchedulerLogger = this.logger;
            if (priority > priority2) {
                int priority3 = statusEvent.getPriority();
                StatusEvent statusEvent3 = this.currentlyDisplayedEvent;
                if (priority3 > (statusEvent3 != null ? statusEvent3.getPriority() : -1) && !this.hasPersistentDot) {
                    if (systemStatusAnimationSchedulerLogger != null) {
                        LogBuffer logBuffer = systemStatusAnimationSchedulerLogger.logBuffer;
                        LogMessage logMessageObtain = logBuffer.obtain("SystemStatusAnimationSchedulerLog", LogLevel.DEBUG, new SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0(0), null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.str1 = statusEvent.getClass().getSimpleName();
                        logMessageImpl.int1 = statusEvent.getPriority();
                        logMessageImpl.bool1 = statusEvent.getForceVisible();
                        logMessageImpl.bool2 = statusEvent.getShowAnimation();
                        logBuffer.commit(logMessageObtain);
                    }
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, statusEvent);
                    if (this.currentlyDisplayedEvent != null && ((job = this.eventCancellationJob) == null || !job.isActive())) {
                        this.eventCancellationJob = CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new SystemStatusAnimationSchedulerImpl$cancelCurrentlyDisplayedEvent$1(this, null), 7);
                        return;
                    } else {
                        if (stateFlowImpl2.getValue() == SystemEventAnimationState.Idle) {
                            stateFlowImpl2.updateState(null, SystemEventAnimationState.AnimationQueued);
                            return;
                        }
                        return;
                    }
                }
            }
            StatusEvent statusEvent4 = this.currentlyDisplayedEvent;
            if (statusEvent4 != null && statusEvent4.shouldUpdateFromEvent(statusEvent)) {
                if (systemStatusAnimationSchedulerLogger != null) {
                    systemStatusAnimationSchedulerLogger.logUpdateEvent(statusEvent, (SystemEventAnimationState) stateFlowImpl2.getValue());
                }
                StatusEvent statusEvent5 = this.currentlyDisplayedEvent;
                if (statusEvent5 != null) {
                    statusEvent5.updateFromEvent(statusEvent);
                }
                if (statusEvent.getForceVisible()) {
                    this.hasPersistentDot = true;
                    return;
                }
                return;
            }
            StatusEvent statusEvent6 = (StatusEvent) stateFlowImpl.getValue();
            if (statusEvent6 != null && statusEvent6.shouldUpdateFromEvent(statusEvent)) {
                if (systemStatusAnimationSchedulerLogger != null) {
                    systemStatusAnimationSchedulerLogger.logUpdateEvent(statusEvent, (SystemEventAnimationState) stateFlowImpl2.getValue());
                }
                StatusEvent statusEvent7 = (StatusEvent) stateFlowImpl.getValue();
                if (statusEvent7 != null) {
                    statusEvent7.updateFromEvent(statusEvent);
                    return;
                }
                return;
            }
            if (systemStatusAnimationSchedulerLogger != null) {
                LogBuffer logBuffer2 = systemStatusAnimationSchedulerLogger.logBuffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("SystemStatusAnimationSchedulerLog", LogLevel.DEBUG, new SystemStatusAnimationSchedulerLogger$$ExternalSyntheticLambda0(3), null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                logMessageImpl2.str1 = statusEvent.getClass().getSimpleName();
                logMessageImpl2.int1 = statusEvent.getPriority();
                logMessageImpl2.bool1 = statusEvent.getForceVisible();
                logMessageImpl2.bool2 = statusEvent.getShowAnimation();
                logBuffer2.commit(logMessageObtain2);
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        Assert.isMainThread();
        this.listeners.remove((SystemStatusAnimationCallback) obj);
        if (this.listeners.isEmpty()) {
            SystemEventCoordinator systemEventCoordinator = this.coordinator;
            ((BatteryControllerImpl) systemEventCoordinator.batteryController).removeCallback(systemEventCoordinator.batteryStateListener);
            systemEventCoordinator.privacyController.removeCallback(systemEventCoordinator.privacyStateListener);
            Job job = systemEventCoordinator.connectedDisplayCollectionJob;
            if (job != null) {
                job.cancel(null);
            }
        }
    }
}
