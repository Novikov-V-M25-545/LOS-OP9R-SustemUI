package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.inputdevice.data.repository.PointerDeviceRepositoryImpl;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.shade.PulsingGestureListener;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.android.systemui.util.settings.repository.UserAwareSecureSettingsRepository;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.R;
import dagger.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTouchHandlingInteractor {
    public final ReadonlyStateFlow _isAnyPointerDeviceConnected;
    public final StateFlowImpl _isMenuVisible;
    public final StateFlowImpl _shouldOpenSettings;
    public final StateFlowImpl _udfpsAccessibilityOverlayBounds;
    public final AccessibilityManagerWrapper accessibilityManager;
    public final Context context;
    public Job delayedHideMenuJob;
    public final DeviceEntryFaceAuthInteractor faceAuthInteractor;
    public final ReadonlyStateFlow isDoubleTapHandlingEnabled;
    public final ReadonlyStateFlow isLongPressHandlingEnabled;
    public final ReadonlyStateFlow isMenuVisible;
    public final UiEventLogger logger;
    public final PowerInteractor powerInteractor;
    public final PowerManager powerManager;
    public final PulsingGestureListener pulsingGestureListener;
    public final CoroutineScope scope;
    public final ReadonlyStateFlow shouldOpenSettings;
    public final StatusBarKeyguardViewManager statusBarKeyguardViewManager;
    public final SystemClock systemClock;
    public final ReadonlyStateFlow udfpsAccessibilityOverlayBounds;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTouchHandlingInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((Unit) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            KeyguardTouchHandlingInteractor.this.hideMenu();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LogEvents implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ LogEvents[] $VALUES;
        public static final LogEvents LOCK_SCREEN_LONG_PRESS_POPUP_CLICKED;
        public static final LogEvents LOCK_SCREEN_LONG_PRESS_POPUP_SHOWN;
        private final int _id;

        static {
            LogEvents logEvents = new LogEvents("LOCK_SCREEN_LONG_PRESS_POPUP_SHOWN", 0, 1292);
            LOCK_SCREEN_LONG_PRESS_POPUP_SHOWN = logEvents;
            LogEvents logEvents2 = new LogEvents("LOCK_SCREEN_LONG_PRESS_POPUP_CLICKED", 1, 1293);
            LOCK_SCREEN_LONG_PRESS_POPUP_CLICKED = logEvents2;
            LogEvents[] logEventsArr = {logEvents, logEvents2};
            $VALUES = logEventsArr;
            EnumEntriesKt.enumEntries(logEventsArr);
        }

        public LogEvents(String str, int i, int i2) {
            this._id = i2;
        }

        public static LogEvents valueOf(String str) {
            return (LogEvents) Enum.valueOf(LogEvents.class, str);
        }

        public static LogEvents[] values() {
            return (LogEvents[]) $VALUES.clone();
        }

        public final int getId() {
            return this._id;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor$scheduleAutomaticMenuHiding$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06961 extends SuspendLambda implements Function2 {
        int label;

        public C06961(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTouchHandlingInteractor.this.new C06961(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06961) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long recommendedTimeoutMillis = KeyguardTouchHandlingInteractor.this.accessibilityManager.mAccessibilityManager.getRecommendedTimeoutMillis(5000, 7);
                this.label = 1;
                if (DelayKt.delay(recommendedTimeoutMillis, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            KeyguardTouchHandlingInteractor.this.hideMenu();
            return Unit.INSTANCE;
        }
    }

    public KeyguardTouchHandlingInteractor(Context context, CoroutineScope coroutineScope, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardRepositoryImpl keyguardRepositoryImpl, UiEventLogger uiEventLogger, BroadcastDispatcher broadcastDispatcher, AccessibilityManagerWrapper accessibilityManagerWrapper, StatusBarKeyguardViewManager statusBarKeyguardViewManager, PulsingGestureListener pulsingGestureListener, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryInteractor deviceEntryInteractor, PowerInteractor powerInteractor, UserAwareSecureSettingsRepository userAwareSecureSettingsRepository, PowerManager powerManager, SystemClock systemClock, PointerDeviceRepositoryImpl pointerDeviceRepositoryImpl, Lazy lazy) {
        this.context = context;
        this.scope = coroutineScope;
        this.logger = uiEventLogger;
        this.accessibilityManager = accessibilityManagerWrapper;
        this.statusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.pulsingGestureListener = pulsingGestureListener;
        this.faceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.powerInteractor = powerInteractor;
        this.powerManager = powerManager;
        this.systemClock = systemClock;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._udfpsAccessibilityOverlayBounds = stateFlowImplMutableStateFlow;
        this.udfpsAccessibilityOverlayBounds = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        Flow flowCombine = context.getResources().getBoolean(R.bool.long_press_keyguard_customize_lockscreen_enabled) ? FlowKt.combine(keyguardTransitionInteractor.isFinishedIn(KeyguardState.LOCKSCREEN), keyguardRepositoryImpl.isQuickSettingsVisible, ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled, new KeyguardTouchHandlingInteractor$isLongPressHandlingEnabled$1(4, null)) : FlowKt.flowOf(Boolean.FALSE);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowCombine, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        this.isLongPressHandlingEnabled = readonlyStateFlowStateIn;
        this.isDoubleTapHandlingEnabled = FlowKt.stateIn(FlowKt.flowOf(bool), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this._isAnyPointerDeviceConnected = FlowKt.stateIn(pointerDeviceRepositoryImpl.isAnyPointerDeviceConnected, coroutineScope, SharingStarted.Companion.Eagerly, bool);
        this._isMenuVisible = StateFlowKt.MutableStateFlow(bool);
        this.isMenuVisible = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn, new KeyguardTouchHandlingInteractor$special$$inlined$flatMapLatest$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._shouldOpenSettings = stateFlowImplMutableStateFlow2;
        this.shouldOpenSettings = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        if (context.getResources().getBoolean(R.bool.long_press_keyguard_customize_lockscreen_enabled)) {
            FlowKt.launchIn(FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), null, 14), new AnonymousClass1(null)), coroutineScope);
        }
    }

    public final void hideMenu() {
        Job job = this.delayedHideMenuJob;
        if (job != null) {
            job.cancel(null);
        }
        this.delayedHideMenuJob = null;
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImpl = this._isMenuVisible;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }

    public final void scheduleAutomaticMenuHiding() {
        Job job = this.delayedHideMenuJob;
        if (job != null) {
            job.cancel(null);
        }
        this.delayedHideMenuJob = null;
        this.delayedHideMenuJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C06961(null), 7);
    }
}
