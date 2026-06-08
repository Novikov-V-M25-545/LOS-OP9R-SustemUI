package com.android.systemui.statusbar.phone.ongoingcall.domain.interactor;

import com.android.systemui.CoreStartable;
import com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.android.systemui.statusbar.data.repository.StatusBarModeRepositoryStore;
import com.android.systemui.statusbar.gesture.SwipeStatusBarAwayGestureHandler;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OngoingCallInteractor implements CoreStartable {
    public final StateFlowImpl _isChipSwipedAway;
    public final ActivityManagerRepositoryImpl activityManagerRepository;
    public final ReadonlyStateFlow isChipSwipedAway;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isGestureListeningEnabled;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isStatusBarRequiredForOngoingCall;
    public final Logger logger;
    public final ReadonlyStateFlow ongoingCallState;
    public final CoroutineScope scope;
    public final StatusBarModeRepositoryStore statusBarModeRepositoryStore;
    public final StatusBarWindowControllerStore statusBarWindowControllerStore;
    public final SwipeStatusBarAwayGestureHandler swipeStatusBarAwayGestureHandler;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OngoingCallInteractor.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((OngoingCallModel.NoCall) obj, (Continuation) obj2);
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
            StateFlowImpl stateFlowImpl = OngoingCallInteractor.this._isChipSwipedAway;
            Boolean bool = Boolean.FALSE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallInteractor$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = OngoingCallInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OngoingCallInteractor ongoingCallInteractor = OngoingCallInteractor.this;
            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, ((StatusBarModePerDisplayRepositoryImpl) ((StatusBarModePerDisplayRepository) ongoingCallInteractor.statusBarModeRepositoryStore.getDefaultDisplay()))._ongoingProcessRequiresStatusBarVisible, null);
            StatusBarWindowControllerImpl statusBarWindowControllerImpl = (StatusBarWindowControllerImpl) ((StatusBarWindowController) ongoingCallInteractor.statusBarWindowControllerStore.getDefaultDisplay());
            LogBuffer logBuffer = statusBarWindowControllerImpl.mLogBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("OngoingCallInteractor", LogLevel.DEBUG, new StatusBarWindowControllerImpl$$ExternalSyntheticLambda0(2), null);
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
            StatusBarWindowControllerImpl.State state = statusBarWindowControllerImpl.mCurrentState;
            state.mOngoingProcessRequiresStatusBarVisible = z;
            statusBarWindowControllerImpl.apply(state);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ongoingcall.domain.interactor.OngoingCallInteractor$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = OngoingCallInteractor.this.new AnonymousClass3(continuation);
            anonymousClass3.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass3 anonymousClass3 = (AnonymousClass3) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass3.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OngoingCallInteractor ongoingCallInteractor = OngoingCallInteractor.this;
            SwipeStatusBarAwayGestureHandler swipeStatusBarAwayGestureHandler = ongoingCallInteractor.swipeStatusBarAwayGestureHandler;
            if (z) {
                OngoingCallInteractor$$ExternalSyntheticLambda1 ongoingCallInteractor$$ExternalSyntheticLambda1 = new OngoingCallInteractor$$ExternalSyntheticLambda1();
                ongoingCallInteractor$$ExternalSyntheticLambda1.f$0 = ongoingCallInteractor;
                VarHandle.storeStoreFence();
                swipeStatusBarAwayGestureHandler.addOnGestureDetectedCallback("OngoingCall", ongoingCallInteractor$$ExternalSyntheticLambda1);
            } else {
                swipeStatusBarAwayGestureHandler.removeOnGestureDetectedCallback("OngoingCall");
            }
            return Unit.INSTANCE;
        }
    }

    public OngoingCallInteractor(CoroutineScope coroutineScope, ActivityManagerRepositoryImpl activityManagerRepositoryImpl, StatusBarModeRepositoryStore statusBarModeRepositoryStore, StatusBarWindowControllerStore statusBarWindowControllerStore, SwipeStatusBarAwayGestureHandler swipeStatusBarAwayGestureHandler, ActiveNotificationsInteractor activeNotificationsInteractor, KeyguardInteractor keyguardInteractor, LogBuffer logBuffer) {
        this.scope = coroutineScope;
        this.activityManagerRepository = activityManagerRepositoryImpl;
        this.statusBarModeRepositoryStore = statusBarModeRepositoryStore;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.swipeStatusBarAwayGestureHandler = swipeStatusBarAwayGestureHandler;
        this.logger = new Logger(logBuffer, "OngoingCall");
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isChipSwipedAway = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.isChipSwipedAway = readonlyStateFlow;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.transformLatest(activeNotificationsInteractor.ongoingCallNotification, new OngoingCallInteractor$special$$inlined$flatMapLatest$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), OngoingCallModel.NoCall.INSTANCE);
        this.ongoingCallState = readonlyStateFlowStateIn;
        this.isStatusBarRequiredForOngoingCall = FlowKt.combine(readonlyStateFlowStateIn, readonlyStateFlow, keyguardInteractor.isDreamingWithOverlay, new OngoingCallInteractor$isStatusBarRequiredForOngoingCall$1(this, null));
        this.isGestureListeningEnabled = FlowKt.combine(readonlyStateFlowStateIn, ((StatusBarModePerDisplayRepositoryImpl) ((StatusBarModePerDisplayRepository) statusBarModeRepositoryStore.getDefaultDisplay())).isInFullscreenMode, readonlyStateFlow, new OngoingCallInteractor$isGestureListeningEnabled$1(this, null));
    }

    public final void onStatusBarSwiped() {
        Logger.d$default(this.logger, "Status bar chip swiped away", null, 2, null);
        Boolean bool = Boolean.TRUE;
        StateFlowImpl stateFlowImpl = this._isChipSwipedAway;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        OngoingCallInteractor$start$$inlined$filterIsInstance$1 ongoingCallInteractor$start$$inlined$filterIsInstance$1 = new OngoingCallInteractor$start$$inlined$filterIsInstance$1();
        ongoingCallInteractor$start$$inlined$filterIsInstance$1.$this_unsafeTransform$inlined = this.ongoingCallState;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(ongoingCallInteractor$start$$inlined$filterIsInstance$1, new AnonymousClass1(null));
        CoroutineScope coroutineScope = this.scope;
        FlowKt.launchIn(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(this.isStatusBarRequiredForOngoingCall, new AnonymousClass2(null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(this.isGestureListeningEnabled, new AnonymousClass3(null)), coroutineScope);
    }

    public static /* synthetic */ void isGestureListeningEnabled$annotations() {
    }

    public static /* synthetic */ void isStatusBarRequiredForOngoingCall$annotations() {
    }
}
