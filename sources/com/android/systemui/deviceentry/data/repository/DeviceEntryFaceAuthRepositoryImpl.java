package com.android.systemui.deviceentry.data.repository;

import android.hardware.face.FaceManager;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.os.CancellationSignal;
import android.os.SystemClock;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.deviceentry.shared.model.AcquiredFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.ErrorFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.FailedFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import com.android.systemui.deviceentry.shared.model.SuccessFaceAuthenticationStatus;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepository;
import com.android.systemui.keyguard.data.repository.DeviceEntryFingerprintAuthRepositoryImpl;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$$ExternalSyntheticLambda0;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.FaceAuthenticationLogger;
import com.android.systemui.log.FaceAuthenticationLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.domain.interactor.PowerInteractor$special$$inlined$map$1;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFaceAuthRepositoryImpl implements Dumpable {
    public final StateFlowImpl _authenticationStatus;
    public final StateFlowImpl _detectionStatus;
    public final StateFlowImpl _isAuthRunning;
    public final StateFlowImpl _isAuthenticated;
    public final StateFlowImpl _isDetectRunning;
    public final StateFlowImpl _isLockedOut;
    public final AlternateBouncerInteractor alternateBouncerInteractor;
    public final CoroutineScope applicationScope;
    public CancellationSignal authCancellationSignal;
    public final CoroutineDispatcher backgroundDispatcher;
    public final BiometricSettingsRepositoryImpl biometricSettingsRepository;
    public final ReadonlyStateFlow canRunDetection;
    public final ReadonlyStateFlow canRunFaceAuth;
    public Job cancelNotReceivedHandlerJob;
    public final StateFlowImpl cancellationInProgress;
    public CancellationSignal detectCancellationSignal;
    public final DeviceEntryFaceAuthRepositoryImpl$detectionCallback$1 detectionCallback;
    public final DisplayStateInteractor displayStateInteractor;
    public final DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1 faceAuthCallback;
    public final FaceAuthenticationLogger faceAuthLogger;
    public final DeviceEntryFaceAuthRepositoryImpl$faceLockoutResetCallback$1 faceLockoutResetCallback;
    public final FaceManager faceManager;
    public Job halErrorRetryJob;
    public final StateFlowImpl isAuthenticated;
    public final ReadonlyStateFlow isBypassEnabled;
    public final StateFlowImpl isDetectRunning;
    public final boolean isDetectionSupported;
    public final StateFlowImpl isLockedOut;
    public final KeyguardBypassController keyguardBypassController;
    public final KeyguardInteractor keyguardInteractor;
    public final KeyguardRepositoryImpl keyguardRepository;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final CoroutineDispatcher mainDispatcher;
    public final StateFlowImpl pendingAuthenticateRequest;
    public int retryCount;
    public final SessionTracker sessionTracker;
    public final UiEventLogger uiEventsLogger;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DeviceEntryFaceAuthRepositoryImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl = this.this$0;
            FaceManager faceManager = deviceEntryFaceAuthRepositoryImpl.faceManager;
            if (faceManager != null) {
                faceManager.addLockoutResetCallback(deviceEntryFaceAuthRepositoryImpl.faceLockoutResetCallback);
            }
            LogBuffer logBuffer = this.this$0.faceAuthLogger.logBuffer;
            logBuffer.commit(logBuffer.obtain("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, new FaceAuthenticationLogger$$ExternalSyntheticLambda0(17), null));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(4, (Continuation) obj4);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.Z$1 = zBooleanValue2;
            anonymousClass2.Z$2 = zBooleanValue3;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(!z || z2 || z3);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(3, (Continuation) obj3);
            anonymousClass3.Z$0 = zBooleanValue;
            anonymousClass3.Z$1 = zBooleanValue2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf((z && z2) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$cancel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06411 extends SuspendLambda implements Function2 {
        int label;

        public C06411(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DeviceEntryFaceAuthRepositoryImpl.this.new C06411(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06411) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(3000L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl = DeviceEntryFaceAuthRepositoryImpl.this;
            FaceAuthenticationLogger faceAuthenticationLogger = deviceEntryFaceAuthRepositoryImpl.faceAuthLogger;
            boolean zBooleanValue = ((Boolean) deviceEntryFaceAuthRepositoryImpl._isAuthRunning.getValue()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) DeviceEntryFaceAuthRepositoryImpl.this._isLockedOut.getValue()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) DeviceEntryFaceAuthRepositoryImpl.this.cancellationInProgress.getValue()).booleanValue();
            AuthenticationRequest authenticationRequest = (AuthenticationRequest) DeviceEntryFaceAuthRepositoryImpl.this.pendingAuthenticateRequest.getValue();
            FaceAuthUiEvent faceAuthUiEvent = authenticationRequest != null ? authenticationRequest.uiEvent : null;
            LogBuffer logBuffer = faceAuthenticationLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, new FaceAuthenticationLogger$$ExternalSyntheticLambda0(11), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.bool1 = zBooleanValue;
            logMessageImpl.bool2 = zBooleanValue2;
            logMessageImpl.bool3 = zBooleanValue3;
            logMessageImpl.str1 = String.valueOf(faceAuthUiEvent != null ? faceAuthUiEvent.getReason() : null);
            logBuffer.commit(logMessageObtain);
            StateFlowImpl stateFlowImpl = DeviceEntryFaceAuthRepositoryImpl.this._authenticationStatus;
            ErrorFaceAuthenticationStatus errorFaceAuthenticationStatus = new ErrorFaceAuthenticationStatus(-1, "");
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, errorFaceAuthenticationStatus);
            DeviceEntryFaceAuthRepositoryImpl.access$onFaceAuthRequestCompleted(DeviceEntryFaceAuthRepositoryImpl.this);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class C06421 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((KeyguardState.Companion) this.receiver).getClass();
            return Boolean.valueOf(KeyguardState.Companion.deviceIsAwakeInState((KeyguardState) obj));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06432 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C06432 c06432 = new C06432(3, (Continuation) obj3);
            c06432.Z$0 = zBooleanValue;
            c06432.Z$1 = zBooleanValue2;
            return c06432.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf((z && z2) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(3, (Continuation) obj3);
            anonymousClass4.Z$0 = zBooleanValue;
            anonymousClass4.Z$1 = zBooleanValue2;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf((z || z2) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ((KeyguardState.Companion) this.receiver).getClass();
            return Boolean.valueOf(KeyguardState.Companion.deviceIsAsleepInState((KeyguardState) obj));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass7 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(4, (Continuation) obj4);
            anonymousClass7.Z$0 = zBooleanValue;
            anonymousClass7.Z$1 = zBooleanValue2;
            anonymousClass7.Z$2 = zBooleanValue3;
            return anonymousClass7.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boolean.valueOf(!z || z2 || z3);
        }
    }

    /* JADX WARN: Type inference failed for: r1v23, types: [com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$faceLockoutResetCallback$1] */
    public DeviceEntryFaceAuthRepositoryImpl(FaceManager faceManager, UserRepositoryImpl userRepositoryImpl, KeyguardBypassController keyguardBypassController, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, Executor executor, SessionTracker sessionTracker, UiEventLogger uiEventLogger, FaceAuthenticationLogger faceAuthenticationLogger, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, DeviceEntryFingerprintAuthRepository deviceEntryFingerprintAuthRepository, KeyguardRepositoryImpl keyguardRepositoryImpl, PowerInteractor powerInteractor, KeyguardInteractor keyguardInteractor, AlternateBouncerInteractor alternateBouncerInteractor, Lazy lazy, TableLogBuffer tableLogBuffer, TableLogBuffer tableLogBuffer2, KeyguardTransitionInteractor keyguardTransitionInteractor, DisplayStateInteractor displayStateInteractor, DumpManager dumpManager) {
        Flow flowConflatedCallbackFlow;
        List sensorPropertiesInternal;
        FaceSensorPropertiesInternal faceSensorPropertiesInternal;
        this.faceManager = faceManager;
        this.userRepository = userRepositoryImpl;
        this.keyguardBypassController = keyguardBypassController;
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.sessionTracker = sessionTracker;
        this.uiEventsLogger = uiEventLogger;
        this.faceAuthLogger = faceAuthenticationLogger;
        this.biometricSettingsRepository = biometricSettingsRepositoryImpl;
        this.keyguardRepository = keyguardRepositoryImpl;
        this.keyguardInteractor = keyguardInteractor;
        this.alternateBouncerInteractor = alternateBouncerInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.displayStateInteractor = displayStateInteractor;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.pendingAuthenticateRequest = stateFlowImplMutableStateFlow;
        this._authenticationStatus = StateFlowKt.MutableStateFlow(null);
        this._detectionStatus = StateFlowKt.MutableStateFlow(null);
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._isLockedOut = stateFlowImplMutableStateFlow2;
        this.isLockedOut = stateFlowImplMutableStateFlow2;
        this.isDetectionSupported = (faceManager == null || (sensorPropertiesInternal = faceManager.getSensorPropertiesInternal()) == null || (faceSensorPropertiesInternal = (FaceSensorPropertiesInternal) CollectionsKt.firstOrNull(sensorPropertiesInternal)) == null) ? false : faceSensorPropertiesInternal.supportsFaceDetection;
        this._isAuthRunning = StateFlowKt.MutableStateFlow(bool);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isDetectRunning = stateFlowImplMutableStateFlow3;
        this.isDetectRunning = stateFlowImplMutableStateFlow3;
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._isAuthenticated = stateFlowImplMutableStateFlow4;
        this.isAuthenticated = stateFlowImplMutableStateFlow4;
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(bool);
        this.cancellationInProgress = stateFlowImplMutableStateFlow5;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn((keyguardBypassController == null || (flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new DeviceEntryFaceAuthRepositoryImpl$isBypassEnabled$1$1(keyguardBypassController, null))) == null) ? FlowKt.flowOf(bool) : flowConflatedCallbackFlow, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(keyguardBypassController != null ? keyguardBypassController.getBypassEnabled() : false));
        this.isBypassEnabled = readonlyStateFlowStateIn;
        this.faceLockoutResetCallback = new FaceManager.LockoutResetCallback() { // from class: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$faceLockoutResetCallback$1
            public final void onLockoutReset(int i) {
                StateFlowImpl stateFlowImpl = this.this$0._isLockedOut;
                Boolean bool2 = Boolean.FALSE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool2);
            }
        };
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
        dumpManager.registerCriticalDumpable("DeviceEntryFaceAuthRepositoryImpl", this);
        SpreadBuilder spreadBuilder = new SpreadBuilder(5);
        spreadBuilder.addSpread(gatingConditionsForAuthAndDetect());
        spreadBuilder.add(new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(stateFlowImplMutableStateFlow2), "isNotInLockOutState"));
        spreadBuilder.add(new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(keyguardRepositoryImpl.isKeyguardDismissible), "keyguardIsNotDismissible"));
        spreadBuilder.add(new Pair(biometricSettingsRepositoryImpl.isFaceAuthCurrentlyAllowed, "isFaceAuthCurrentlyAllowed"));
        spreadBuilder.add(new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(stateFlowImplMutableStateFlow4), "faceNotAuthenticated"));
        Object[] array = spreadBuilder.list.toArray(new Pair[spreadBuilder.list.size()]);
        Flow flowFlowOn = FlowKt.flowOn(DeviceEntryFaceAuthRepositoryKt.access$andAllFlows(array.length > 0 ? Arrays.asList(array) : EmptyList.INSTANCE, "canFaceAuthRun", tableLogBuffer2), coroutineDispatcher2);
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(flowFlowOn, coroutineScope, startedEagerly, bool);
        this.canRunFaceAuth = readonlyStateFlowStateIn2;
        SpreadBuilder spreadBuilder2 = new SpreadBuilder(4);
        spreadBuilder2.addSpread(gatingConditionsForAuthAndDetect());
        spreadBuilder2.add(new Pair(readonlyStateFlowStateIn, "isBypassEnabled"));
        spreadBuilder2.add(new Pair(FlowKt.combine(biometricSettingsRepositoryImpl.isFaceAuthCurrentlyAllowed, stateFlowImplMutableStateFlow2, keyguardRepositoryImpl.isKeyguardDismissible, new AnonymousClass2(4, null)), "faceAuthIsNotCurrentlyAllowedOrCurrentUserIsTrusted"));
        DeviceEntryFingerprintAuthRepositoryImpl deviceEntryFingerprintAuthRepositoryImpl = (DeviceEntryFingerprintAuthRepositoryImpl) deviceEntryFingerprintAuthRepository;
        Flow availableFpSensorType = deviceEntryFingerprintAuthRepositoryImpl.getAvailableFpSensorType();
        DeviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1 deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1 = new DeviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1(0);
        deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1.$this_unsafeTransform$inlined = availableFpSensorType;
        VarHandle.storeStoreFence();
        spreadBuilder2.add(new Pair(FlowKt.flowCombine(deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1, deviceEntryFingerprintAuthRepositoryImpl.isRunning(), new AnonymousClass3(3, null)), "udfpsAuthIsNotPossibleAnymore"));
        Object[] array2 = spreadBuilder2.list.toArray(new Pair[spreadBuilder2.list.size()]);
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(FlowKt.flowOn(DeviceEntryFaceAuthRepositoryKt.access$andAllFlows(array2.length > 0 ? Arrays.asList(array2) : EmptyList.INSTANCE, "canFaceDetectRun", tableLogBuffer), coroutineDispatcher2), coroutineScope, startedEagerly, bool);
        this.canRunDetection = readonlyStateFlowStateIn3;
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(readonlyStateFlowStateIn2, new DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthGatingChecks$1(this, null)), coroutineDispatcher), coroutineScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(readonlyStateFlowStateIn3, new DeviceEntryFaceAuthRepositoryImpl$observeFaceDetectGatingChecks$1(this, null)), coroutineDispatcher), coroutineScope);
        PowerInteractor$special$$inlined$map$1 powerInteractor$special$$inlined$map$1 = powerInteractor.isAsleep;
        SceneKey sceneKey = Scenes.Communal;
        KeyguardState keyguardState = KeyguardState.GONE;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(FlowKt.distinctUntilChanged(keyguardTransitionInteractor.isFinishedIn(keyguardState)), keyguardInteractor.statusBarState, new DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$1(3, null));
        ReadonlyStateFlow readonlyStateFlow = userRepositoryImpl.selectedUser;
        int i = 1;
        DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3 deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3 = new DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3(i);
        deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.flowOn(FlowKt.merge(powerInteractor$special$$inlined$map$1, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3, biometricSettingsRepositoryImpl.requiresStrongBiometricAuthForSecureLockDevice), coroutineDispatcher), new DeviceEntryFaceAuthRepositoryImpl$observeFaceAuthResettingConditions$3(this, null)), coroutineScope);
        Edge.Companion companion = Edge.Companion;
        Edge.Companion.m2319create((ContentKey) Scenes.Gone, (KeyguardState) null);
        Flow flowTransition = keyguardTransitionInteractor.transition(Edge.Companion.create$default(null, keyguardState, 1));
        DeviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1 deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$12 = new DeviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$1(i);
        deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$12.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(deviceEntryFaceAuthRepositoryImpl$isUdfps$$inlined$map$12, new DeviceEntryFaceAuthRepositoryImpl$listenForSchedulingWatchdog$2(this, null)), coroutineScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.combine(stateFlowImplMutableStateFlow, readonlyStateFlowStateIn2, readonlyStateFlowStateIn3, stateFlowImplMutableStateFlow5, new DeviceEntryFaceAuthRepositoryImpl$processPendingAuthRequests$1(this, null)), new DeviceEntryFaceAuthRepositoryImpl$processPendingAuthRequests$2(this, null)), coroutineDispatcher), coroutineScope);
        this.faceAuthCallback = new FaceManager.AuthenticationCallback() { // from class: com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$faceAuthCallback$1
            public final void onAuthenticationAcquired(int i2) {
                StateFlowImpl stateFlowImpl = this.this$0._authenticationStatus;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                AcquiredFaceAuthenticationStatus acquiredFaceAuthenticationStatus = new AcquiredFaceAuthenticationStatus();
                acquiredFaceAuthenticationStatus.acquiredInfo = i2;
                acquiredFaceAuthenticationStatus.createdAt = jElapsedRealtime;
                VarHandle.storeStoreFence();
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, acquiredFaceAuthenticationStatus);
            }

            public final void onAuthenticationError(int i2, CharSequence charSequence) {
                ErrorFaceAuthenticationStatus errorFaceAuthenticationStatus = new ErrorFaceAuthenticationStatus(i2, String.valueOf(charSequence));
                if (errorFaceAuthenticationStatus.isLockoutError()) {
                    StateFlowImpl stateFlowImpl = this.this$0._isLockedOut;
                    Boolean bool2 = Boolean.TRUE;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, bool2);
                }
                StateFlowImpl stateFlowImpl2 = this.this$0._isAuthenticated;
                Boolean bool3 = Boolean.FALSE;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, bool3);
                StateFlowImpl stateFlowImpl3 = this.this$0._authenticationStatus;
                stateFlowImpl3.getClass();
                stateFlowImpl3.updateState(null, errorFaceAuthenticationStatus);
                int i3 = errorFaceAuthenticationStatus.msgId;
                if (i3 == 1 || i3 == 2) {
                    LogBuffer logBuffer = this.this$0.faceAuthLogger.logBuffer;
                    LogMessage logMessageObtain = logBuffer.obtain("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, new FaceAuthenticationLogger$$ExternalSyntheticLambda0(14), null);
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                    logMessageImpl.str1 = String.valueOf(errorFaceAuthenticationStatus.msg);
                    logMessageImpl.int1 = i3;
                    logBuffer.commit(logMessageObtain);
                    DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl = this.this$0;
                    int i4 = deviceEntryFaceAuthRepositoryImpl.retryCount;
                    if (i4 < 5) {
                        deviceEntryFaceAuthRepositoryImpl.retryCount = i4 + 1;
                        Job job = deviceEntryFaceAuthRepositoryImpl.halErrorRetryJob;
                        if (job != null) {
                            job.cancel(null);
                        }
                        deviceEntryFaceAuthRepositoryImpl.halErrorRetryJob = CoroutineTracingKt.launchTraced$default(deviceEntryFaceAuthRepositoryImpl.applicationScope, null, null, null, new DeviceEntryFaceAuthRepositoryImpl$handleFaceHardwareError$1(deviceEntryFaceAuthRepositoryImpl, null), 7);
                    }
                }
                FaceAuthenticationLogger faceAuthenticationLogger2 = this.this$0.faceAuthLogger;
                boolean zIsLockoutError = errorFaceAuthenticationStatus.isLockoutError();
                boolean z = i3 == 5;
                LogBuffer logBuffer2 = faceAuthenticationLogger2.logBuffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, new FaceAuthenticationLogger$$ExternalSyntheticLambda0(9), null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                logMessageImpl2.int1 = i2;
                logMessageImpl2.str1 = String.valueOf(charSequence);
                logMessageImpl2.bool1 = zIsLockoutError;
                logMessageImpl2.bool2 = z;
                logBuffer2.commit(logMessageObtain2);
                DeviceEntryFaceAuthRepositoryImpl.access$onFaceAuthRequestCompleted(this.this$0);
            }

            public final void onAuthenticationFailed() {
                StateFlowImpl stateFlowImpl = this.this$0._isAuthenticated;
                Boolean bool2 = Boolean.FALSE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool2);
                this.this$0.faceAuthLogger.logBuffer.log("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, "Face authentication failed", null);
                StateFlowImpl stateFlowImpl2 = this.this$0._authenticationStatus;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                FailedFaceAuthenticationStatus failedFaceAuthenticationStatus = new FailedFaceAuthenticationStatus();
                failedFaceAuthenticationStatus.createdAt = jElapsedRealtime;
                VarHandle.storeStoreFence();
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, failedFaceAuthenticationStatus);
                if (((Boolean) this.this$0._isLockedOut.getValue()).booleanValue()) {
                    return;
                }
                DeviceEntryFaceAuthRepositoryImpl.access$onFaceAuthRequestCompleted(this.this$0);
            }

            public final void onAuthenticationHelp(int i2, CharSequence charSequence) {
                StateFlowImpl stateFlowImpl = this.this$0._authenticationStatus;
                HelpFaceAuthenticationStatus helpFaceAuthenticationStatus = new HelpFaceAuthenticationStatus(i2, SystemClock.elapsedRealtime(), charSequence != null ? charSequence.toString() : null);
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, helpFaceAuthenticationStatus);
            }

            public final void onAuthenticationSucceeded(FaceManager.AuthenticationResult authenticationResult) {
                UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(authenticationResult.getUserId() == this.this$0.userRepository.getSelectedUserInfo().id, this.this$0._isAuthenticated, null);
                StateFlowImpl stateFlowImpl = this.this$0._authenticationStatus;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                SuccessFaceAuthenticationStatus successFaceAuthenticationStatus = new SuccessFaceAuthenticationStatus();
                successFaceAuthenticationStatus.successResult = authenticationResult;
                successFaceAuthenticationStatus.createdAt = jElapsedRealtime;
                VarHandle.storeStoreFence();
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, successFaceAuthenticationStatus);
                LogBuffer logBuffer = this.this$0.faceAuthLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, new FaceAuthenticationLogger$$ExternalSyntheticLambda0(4), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.int1 = authenticationResult.getUserId();
                logMessageImpl.bool1 = authenticationResult.isStrongBiometric();
                logBuffer.commit(logMessageObtain);
                DeviceEntryFaceAuthRepositoryImpl.access$onFaceAuthRequestCompleted(this.this$0);
            }
        };
        DeviceEntryFaceAuthRepositoryImpl$detectionCallback$1 deviceEntryFaceAuthRepositoryImpl$detectionCallback$1 = new DeviceEntryFaceAuthRepositoryImpl$detectionCallback$1();
        deviceEntryFaceAuthRepositoryImpl$detectionCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.detectionCallback = deviceEntryFaceAuthRepositoryImpl$detectionCallback$1;
    }

    public static final void access$clearPendingAuthRequest(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl, String str) {
        FaceAuthenticationLogger faceAuthenticationLogger = deviceEntryFaceAuthRepositoryImpl.faceAuthLogger;
        StateFlowImpl stateFlowImpl = deviceEntryFaceAuthRepositoryImpl.pendingAuthenticateRequest;
        AuthenticationRequest authenticationRequest = (AuthenticationRequest) stateFlowImpl.getValue();
        FaceAuthUiEvent faceAuthUiEvent = authenticationRequest != null ? authenticationRequest.uiEvent : null;
        AuthenticationRequest authenticationRequest2 = (AuthenticationRequest) stateFlowImpl.getValue();
        Boolean boolValueOf = authenticationRequest2 != null ? Boolean.valueOf(authenticationRequest2.fallbackToDetection) : null;
        if (faceAuthUiEvent != null) {
            LogBuffer logBuffer = faceAuthenticationLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, new FaceAuthenticationLogger$$ExternalSyntheticLambda0(15), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = faceAuthUiEvent.getReason();
            logMessageImpl.str2 = String.valueOf(boolValueOf);
            logMessageImpl.str3 = str;
            logBuffer.commit(logMessageObtain);
        } else {
            faceAuthenticationLogger.getClass();
        }
        stateFlowImpl.setValue(null);
    }

    public static final void access$onFaceAuthRequestCompleted(DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl) {
        Job job = deviceEntryFaceAuthRepositoryImpl.cancelNotReceivedHandlerJob;
        if (job != null) {
            job.cancel(null);
        }
        StateFlowImpl stateFlowImpl = deviceEntryFaceAuthRepositoryImpl._isAuthRunning;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        deviceEntryFaceAuthRepositoryImpl.authCancellationSignal = null;
        StateFlowImpl stateFlowImpl2 = deviceEntryFaceAuthRepositoryImpl.cancellationInProgress;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, bool);
    }

    public final void cancel() {
        CancellationSignal cancellationSignal = this.authCancellationSignal;
        if (cancellationSignal == null && this.detectCancellationSignal == null) {
            return;
        }
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        Job job = this.cancelNotReceivedHandlerJob;
        if (job != null) {
            job.cancel(null);
        }
        this.cancelNotReceivedHandlerJob = CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new C06411(null), 7);
        Boolean bool = Boolean.TRUE;
        StateFlowImpl stateFlowImpl = this.cancellationInProgress;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        Boolean bool2 = Boolean.FALSE;
        StateFlowImpl stateFlowImpl2 = this._isAuthRunning;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, bool2);
        StateFlowImpl stateFlowImpl3 = this._isDetectRunning;
        stateFlowImpl3.getClass();
        stateFlowImpl3.updateState(null, bool2);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        List sensorPropertiesInternal;
        FaceSensorPropertiesInternal faceSensorPropertiesInternal;
        printWriter.println("DeviceEntryFaceAuthRepositoryImpl state:");
        printWriter.println("  cancellationInProgress: " + this.cancellationInProgress);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  _isLockedOut.value: ", this._isLockedOut.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  _isAuthRunning.value: ", this._isAuthRunning.getValue(), printWriter);
        printWriter.println("  isDetectionSupported: " + this.isDetectionSupported);
        printWriter.println("  FaceManager state:");
        printWriter.println("    faceManager: " + this.faceManager);
        FaceManager faceManager = this.faceManager;
        Boolean boolValueOf = null;
        printWriter.println("    sensorPropertiesInternal: " + (faceManager != null ? faceManager.getSensorPropertiesInternal() : null));
        FaceManager faceManager2 = this.faceManager;
        if (faceManager2 != null && (sensorPropertiesInternal = faceManager2.getSensorPropertiesInternal()) != null && (faceSensorPropertiesInternal = (FaceSensorPropertiesInternal) CollectionsKt.firstOrNull(sensorPropertiesInternal)) != null) {
            boolValueOf = Boolean.valueOf(faceSensorPropertiesInternal.supportsFaceDetection);
        }
        printWriter.println("    supportsFaceDetection: " + boolValueOf);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  _pendingAuthenticateRequest: ", this.pendingAuthenticateRequest.getValue(), printWriter);
        printWriter.println("  authCancellationSignal: " + this.authCancellationSignal);
        printWriter.println("  detectCancellationSignal: " + this.detectCancellationSignal);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  _authenticationStatus: ", this._authenticationStatus.getValue(), printWriter);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("  _detectionStatus: ", this._detectionStatus.getValue(), printWriter);
        printWriter.println("  currentUserId: " + this.userRepository.getSelectedUserInfo().id);
        printWriter.println("  keyguardSessionId: " + this.sessionTracker.getSessionId(1));
        KeyguardBypassController keyguardBypassController = this.keyguardBypassController;
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "  lockscreenBypassEnabled: ", keyguardBypassController != null ? keyguardBypassController.getBypassEnabled() : false);
    }

    public final Pair[] gatingConditionsForAuthAndDetect() {
        StateFlow stateFlow = ((DisplayStateInteractorImpl) this.displayStateInteractor).isDefaultDisplayOff;
        KeyguardState.Companion companion = KeyguardState.Companion;
        C06421 c06421 = new C06421(1, companion, KeyguardState.Companion.class, "deviceIsAwakeInState", "deviceIsAwakeInState(Lcom/android/systemui/keyguard/shared/model/KeyguardState;)Z", 0);
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.keyguardTransitionInteractor;
        Pair pair = new Pair(FlowKt.flowCombine(stateFlow, keyguardTransitionInteractor.isFinishedInStateWhere(c06421), new C06432(3, null)), "displayIsNotOffWhileFullyTransitionedToAwake");
        BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl = this.biometricSettingsRepository;
        Pair pair2 = new Pair(biometricSettingsRepositoryImpl.isFaceAuthEnrolledAndEnabled, "isFaceAuthEnrolledAndEnabled");
        KeyguardState keyguardState = KeyguardState.GONE;
        Flow flowIsFinishedIn = keyguardTransitionInteractor.isFinishedIn(keyguardState);
        Edge.Companion companion2 = Edge.Companion;
        Pair pair3 = new Pair(FlowKt.flowCombine(flowIsFinishedIn, keyguardTransitionInteractor.isInTransition(Edge.Companion.m2319create((ContentKey) Scenes.Gone, (KeyguardState) null), Edge.Companion.create$default(null, keyguardState, 1)), new AnonymousClass4(3, null)), "keyguardNotGoneAndNotTransitioningToGone");
        Pair pair4 = new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(keyguardTransitionInteractor.isInTransitionWhere(new KeyguardTransitionInteractor$$ExternalSyntheticLambda0(), new AnonymousClass5(1, companion, KeyguardState.Companion.class, "deviceIsAsleepInState", "deviceIsAsleepInState(Lcom/android/systemui/keyguard/shared/model/KeyguardState;)Z", 0))), "deviceNotTransitioningToAsleepState");
        KeyguardInteractor keyguardInteractor = this.keyguardInteractor;
        Pair pair5 = new Pair(FlowKt.combine(keyguardInteractor.isSecureCameraActive, this.alternateBouncerInteractor.isVisible, keyguardInteractor.primaryBouncerShowing, new AnonymousClass7(4, null)), "secureCameraNotActiveOrAnyBouncerIsShowing");
        Pair pair6 = new Pair(biometricSettingsRepositoryImpl.isFaceAuthSupportedInCurrentPosture, "isFaceAuthSupportedInCurrentPosture");
        Pair pair7 = new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(biometricSettingsRepositoryImpl.isCurrentUserInLockdown), "userHasNotLockedDownDevice");
        Pair pair8 = new Pair(DeviceEntryFaceAuthRepositoryKt.access$isFalse(biometricSettingsRepositoryImpl.requiresPrimaryAuthForSecureLockDevice), "doesNotRequirePrimaryAuthOnBouncerForSecureLockDevice");
        Pair pair9 = new Pair(this.keyguardRepository.isKeyguardShowing, "isKeyguardShowing");
        ReadonlyStateFlow readonlyStateFlow = this.userRepository.selectedUser;
        DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3 deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3 = new DeviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3(0);
        deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        return new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(deviceEntryFaceAuthRepositoryImpl$gatingConditionsForAuthAndDetect$$inlined$map$3, "userSwitchingNotInProgress")};
    }

    public final void requestAuthenticate(FaceAuthUiEvent faceAuthUiEvent, boolean z) {
        StateFlowImpl stateFlowImpl = this.pendingAuthenticateRequest;
        Object value = stateFlowImpl.getValue();
        FaceAuthenticationLogger faceAuthenticationLogger = this.faceAuthLogger;
        if (value != null) {
            AuthenticationRequest authenticationRequest = (AuthenticationRequest) stateFlowImpl.getValue();
            faceAuthenticationLogger.ignoredFaceAuthTrigger(authenticationRequest != null ? authenticationRequest.uiEvent : null, "Previously queued trigger skipped due to new request");
        }
        LogBuffer logBuffer = faceAuthenticationLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, new FaceAuthenticationLogger$$ExternalSyntheticLambda0(10), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = String.valueOf(faceAuthUiEvent);
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        AuthenticationRequest authenticationRequest2 = new AuthenticationRequest();
        authenticationRequest2.uiEvent = faceAuthUiEvent;
        authenticationRequest2.fallbackToDetection = z;
        VarHandle.storeStoreFence();
        stateFlowImpl.updateState(null, authenticationRequest2);
    }
}
