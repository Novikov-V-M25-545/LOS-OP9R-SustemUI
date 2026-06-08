package com.android.systemui.deviceentry.domain.interactor;

import android.app.trust.TrustManager;
import android.content.Context;
import com.android.compose.animation.scene.ContentKey;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.data.repository.CameraInfo;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl;
import com.android.systemui.biometrics.shared.model.FaceSensorInfo;
import com.android.systemui.biometrics.shared.model.SensorStrength;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.camera.domain.interactor.CameraSensorPrivacyInteractor;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfig;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.deviceentry.shared.model.ErrorFaceAuthenticationStatus;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.log.FaceAuthenticationLogger;
import com.android.systemui.log.FaceAuthenticationLogger$$ExternalSyntheticLambda0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$2;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SystemUIDeviceEntryFaceAuthInteractor implements DeviceEntryFaceAuthInteractor {
    public final StateFlowImpl _pendingFaceAuthConfirmationInSecureLockDevice;
    public final StateFlowImpl _pendingRetryBiometricAuthInSecureLockDevice;
    public final AlternateBouncerInteractor alternateBouncerInteractor;
    public final CoroutineScope applicationScope;
    public final ChannelLimitedFlowMerge authenticationStatus;
    public final BiometricSettingsRepositoryImpl biometricSettingsRepository;
    public final Context context;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 detectionStatus;
    public final DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor;
    public final FaceAuthenticationLogger faceAuthenticationLogger;
    public final StateFlowImpl faceAuthenticationStatusOverride;
    public final FacePropertyRepositoryImpl facePropertyRepository;
    public final SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 faceSuccess;
    public final FaceWakeUpTriggersConfig faceWakeUpTriggersConfig;
    public final StateFlowImpl isAuthenticated;
    public final Lazy isBouncerShowingSoon$delegate;
    public final Lazy isBouncerVisible$delegate;
    public final ReadonlyStateFlow isBypassEnabled;
    public final ReadonlyStateFlow isCameraPrivacyInterfering;
    public final StateFlowImpl isLockedOut;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final List listeners = new ArrayList();
    public final CoroutineDispatcher mainDispatcher;
    public final MobileConnectionsRepository mobileConnectionsRepository;
    public final PowerInteractor powerInteractor;
    public final dagger.Lazy primaryBouncerInteractor;
    public final DeviceEntryFaceAuthRepositoryImpl repository;
    public final TrustManager trustManager;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$10, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass10 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass10 INSTANCE = new AnonymousClass10();

        public AnonymousClass10() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            Boolean bool2 = (Boolean) obj2;
            bool2.booleanValue();
            return new Pair(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$15, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass15 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass15 INSTANCE = new AnonymousClass15();

        public AnonymousClass15() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return new Pair(bool, (SelectedUserModel) obj2);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$16, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass16 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        Object L$1;
        boolean Z$0;
        int label;

        public AnonymousClass16(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass16 anonymousClass16 = SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass16(continuation);
            anonymousClass16.L$0 = obj;
            return anonymousClass16;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass16) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                SelectedUserModel selectedUserModel = (SelectedUserModel) pair.component2();
                if (zBooleanValue) {
                    SystemUIDeviceEntryFaceAuthInteractor.this.faceAuthenticationLogger.logBuffer.log("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, "Face auth has been locked out: Fingerprint locked out", null);
                    if (SystemUIDeviceEntryFaceAuthInteractor.this.isFaceAuthEnabledAndEnrolled()) {
                        StateFlowImpl stateFlowImpl = SystemUIDeviceEntryFaceAuthInteractor.this.repository._isLockedOut;
                        Boolean bool = Boolean.TRUE;
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, bool);
                    }
                } else {
                    SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = SystemUIDeviceEntryFaceAuthInteractor.this;
                    int i2 = selectedUserModel.userInfo.id;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.Z$0 = zBooleanValue;
                    this.label = 1;
                    if (SystemUIDeviceEntryFaceAuthInteractor.access$resetLockedOutState(systemUIDeviceEntryFaceAuthInteractor, i2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass2(continuation);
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
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SystemUIDeviceEntryFaceAuthInteractor.this.faceAuthenticationLogger.logBuffer.log("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, "Triggering face auth because primary bouncer will show soon", null);
            SystemUIDeviceEntryFaceAuthInteractor.this.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_UPDATED_PRIMARY_BOUNCER_SHOWN_OR_WILL_BE_SHOWN, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$21, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass21 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass21 INSTANCE = new AnonymousClass21();

        public AnonymousClass21() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj).intValue();
            Boolean bool = (Boolean) obj2;
            bool.booleanValue();
            return new Pair(new Integer(iIntValue), bool);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$22, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass22 extends SuspendLambda implements Function2 {
        int I$0;
        /* synthetic */ Object L$0;
        boolean Z$0;
        int label;

        public AnonymousClass22(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass22 anonymousClass22 = SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass22(continuation);
            anonymousClass22.L$0 = obj;
            return anonymousClass22;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass22) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
        
            if (kotlinx.coroutines.YieldKt.yield(r7) == r1) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = r7.L$0
                kotlin.Pair r0 = (kotlin.Pair) r0
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r7.label
                r3 = 0
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L29
                if (r2 == r6) goto L21
                if (r2 != r5) goto L19
                boolean r0 = r7.Z$0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L6a
            L19:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L21:
                boolean r0 = r7.Z$0
                int r2 = r7.I$0
                kotlin.ResultKt.throwOnFailure(r8)
                goto L5b
            L29:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r0.component1()
                java.lang.Number r8 = (java.lang.Number) r8
                int r2 = r8.intValue()
                java.lang.Object r8 = r0.component2()
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor r0 = com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.this
                boolean r0 = r0.isFaceAuthEnabledAndEnrolled()
                if (r0 != 0) goto L49
                return r4
            L49:
                com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor r0 = com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.this
                r7.L$0 = r3
                r7.I$0 = r2
                r7.Z$0 = r8
                r7.label = r6
                java.lang.Object r0 = com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.access$resetLockedOutState(r0, r2, r7)
                if (r0 != r1) goto L5a
                goto L69
            L5a:
                r0 = r8
            L5b:
                r7.L$0 = r3
                r7.I$0 = r2
                r7.Z$0 = r0
                r7.label = r5
                java.lang.Object r8 = kotlinx.coroutines.YieldKt.yield(r7)
                if (r8 != r1) goto L6a
            L69:
                return r1
            L6a:
                com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor r7 = com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.this
                com.android.systemui.deviceentry.shared.FaceAuthUiEvent r8 = com.android.systemui.deviceentry.shared.FaceAuthUiEvent.FACE_AUTH_UPDATED_USER_SWITCHING
                r0 = r0 ^ r6
                r7.runFaceAuth(r8, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.AnonymousClass22.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$23, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass23 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass23(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass23 anonymousClass23 = SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass23(continuation);
            anonymousClass23.L$0 = obj;
            return anonymousClass23;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass23 anonymousClass23 = (AnonymousClass23) create((CameraInfo) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass23.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CameraInfo cameraInfo = (CameraInfo) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (cameraInfo != null) {
                SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = SystemUIDeviceEntryFaceAuthInteractor.this;
                if (systemUIDeviceEntryFaceAuthInteractor.isAuthRunning() || systemUIDeviceEntryFaceAuthInteractor.isDetectRunning()) {
                    SystemUIDeviceEntryFaceAuthInteractor.this.repository.cancel();
                    SystemUIDeviceEntryFaceAuthInteractor.this.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_CAMERA_AVAILABLE_CHANGED, true);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass3(continuation);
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
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SystemUIDeviceEntryFaceAuthInteractor.this.faceAuthenticationLogger.logBuffer.log("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, "Triggering face auth because alternate bouncer is visible", null);
            SystemUIDeviceEntryFaceAuthInteractor.this.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_ALTERNATE_BIOMETRIC_BOUNCER_SHOWN, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass6(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass6 anonymousClass6 = (AnonymousClass6) create((TransitionStep) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass6.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WakefulnessModel wakefulnessModel = (WakefulnessModel) SystemUIDeviceEntryFaceAuthInteractor.this.powerInteractor.detailedWakefulness.getValue();
            LogBuffer logBuffer = SystemUIDeviceEntryFaceAuthInteractor.this.faceAuthenticationLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, new FaceAuthenticationLogger$$ExternalSyntheticLambda0(7), null);
            ((LogMessageImpl) logMessageObtain).str1 = String.valueOf(wakefulnessModel != null ? wakefulnessModel.lastWakeReason : null);
            logBuffer.commit(logMessageObtain);
            FaceAuthUiEvent faceAuthUiEvent = FaceAuthUiEvent.FACE_AUTH_UPDATED_KEYGUARD_VISIBILITY_CHANGED;
            faceAuthUiEvent.setExtraInfo(wakefulnessModel.lastWakeReason.getPowerManagerWakeReason());
            SystemUIDeviceEntryFaceAuthInteractor.this.runFaceAuth(faceAuthUiEvent, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$start$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass7(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SystemUIDeviceEntryFaceAuthInteractor.this.new AnonymousClass7(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            AnonymousClass7 anonymousClass7 = (AnonymousClass7) create(bool, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass7.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SystemUIDeviceEntryFaceAuthInteractor.this.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_SIM_PIN_SUCCESS, true);
            return Unit.INSTANCE;
        }
    }

    public SystemUIDeviceEntryFaceAuthInteractor(Context context, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl, dagger.Lazy lazy, AlternateBouncerInteractor alternateBouncerInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, FaceAuthenticationLogger faceAuthenticationLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, UserRepositoryImpl userRepositoryImpl, FacePropertyRepositoryImpl facePropertyRepositoryImpl, FaceWakeUpTriggersConfig faceWakeUpTriggersConfig, PowerInteractor powerInteractor, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, TrustManager trustManager, dagger.Lazy lazy2, DeviceEntryFaceAuthStatusInteractor deviceEntryFaceAuthStatusInteractor, CameraSensorPrivacyInteractor cameraSensorPrivacyInteractor, MobileConnectionsRepository mobileConnectionsRepository) {
        this.context = context;
        this.applicationScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.repository = deviceEntryFaceAuthRepositoryImpl;
        this.primaryBouncerInteractor = lazy;
        this.alternateBouncerInteractor = alternateBouncerInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.faceAuthenticationLogger = faceAuthenticationLogger;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.deviceEntryFingerprintAuthInteractor = deviceEntryFingerprintAuthInteractor;
        this.userRepository = userRepositoryImpl;
        this.facePropertyRepository = facePropertyRepositoryImpl;
        this.faceWakeUpTriggersConfig = faceWakeUpTriggersConfig;
        this.powerInteractor = powerInteractor;
        this.biometricSettingsRepository = biometricSettingsRepositoryImpl;
        this.trustManager = trustManager;
        this.mobileConnectionsRepository = mobileConnectionsRepository;
        SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(0);
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.isBouncerVisible$delegate = LazyKt__LazyJVMKt.lazy(systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0);
        int i = 1;
        SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda02 = new SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(i);
        systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.isBouncerShowingSoon$delegate = LazyKt__LazyJVMKt.lazy(systemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda02);
        Boolean bool = Boolean.FALSE;
        this._pendingFaceAuthConfirmationInSecureLockDevice = StateFlowKt.MutableStateFlow(bool);
        this._pendingRetryBiometricAuthInSecureLockDevice = StateFlowKt.MutableStateFlow(bool);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.faceAuthenticationStatusOverride = stateFlowImplMutableStateFlow;
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(FlowKt.filterNotNull(stateFlowImplMutableStateFlow), FlowKt.filterNotNull(deviceEntryFaceAuthStatusInteractor.authenticationStatus));
        this.authenticationStatus = channelLimitedFlowMergeMerge;
        this.detectionStatus = FlowKt.filterNotNull(deviceEntryFaceAuthRepositoryImpl._detectionStatus);
        this.isLockedOut = deviceEntryFaceAuthRepositoryImpl.isLockedOut;
        this.isAuthenticated = deviceEntryFaceAuthRepositoryImpl.isAuthenticated;
        this.isCameraPrivacyInterfering = FlowKt.stateIn(FlowKt.transformLatest(biometricSettingsRepositoryImpl.isFaceAuthEnrolledAndEnabled, new SystemUIDeviceEntryFaceAuthInteractor$special$$inlined$flatMapLatest$1(null, cameraSensorPrivacyInteractor)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.isBypassEnabled = deviceEntryFaceAuthRepositoryImpl.isBypassEnabled;
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1(i);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        VarHandle.storeStoreFence();
        this.faceSuccess = systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$resetLockedOutState(com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor r4, int r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$resetLockedOutState$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$resetLockedOutState$1 r0 = (com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$resetLockedOutState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$resetLockedOutState$1 r0 = new com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor$resetLockedOutState$1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L70
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl r6 = r4.facePropertyRepository
            r0.I$0 = r5
            r0.label = r3
            kotlinx.coroutines.flow.ReadonlyStateFlow r0 = r6.sensorInfo
            kotlinx.coroutines.flow.StateFlow r2 = r0.$$delegate_0
            java.lang.Object r2 = r2.getValue()
            if (r2 == 0) goto L6a
            android.hardware.face.FaceManager r6 = r6.faceManager
            if (r6 != 0) goto L4a
            goto L6a
        L4a:
            kotlinx.coroutines.flow.StateFlow r0 = r0.$$delegate_0
            java.lang.Object r0 = r0.getValue()
            r0.getClass()
            com.android.systemui.biometrics.shared.model.FaceSensorInfo r0 = (com.android.systemui.biometrics.shared.model.FaceSensorInfo) r0
            int r0 = r0.id
            int r5 = r6.getLockoutModeForUser(r0, r5)
            if (r5 == r3) goto L67
            r6 = 2
            if (r5 == r6) goto L64
            com.android.systemui.biometrics.shared.model.LockoutMode r5 = com.android.systemui.biometrics.shared.model.LockoutMode.NONE
        L62:
            r6 = r5
            goto L6d
        L64:
            com.android.systemui.biometrics.shared.model.LockoutMode r5 = com.android.systemui.biometrics.shared.model.LockoutMode.PERMANENT
            goto L62
        L67:
            com.android.systemui.biometrics.shared.model.LockoutMode r5 = com.android.systemui.biometrics.shared.model.LockoutMode.TIMED
            goto L62
        L6a:
            com.android.systemui.biometrics.shared.model.LockoutMode r5 = com.android.systemui.biometrics.shared.model.LockoutMode.NONE
            goto L62
        L6d:
            if (r6 != r1) goto L70
            return r1
        L70:
            com.android.systemui.biometrics.shared.model.LockoutMode r6 = (com.android.systemui.biometrics.shared.model.LockoutMode) r6
            com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl r4 = r4.repository
            com.android.systemui.biometrics.shared.model.LockoutMode r5 = com.android.systemui.biometrics.shared.model.LockoutMode.PERMANENT
            if (r6 == r5) goto L7e
            com.android.systemui.biometrics.shared.model.LockoutMode r5 = com.android.systemui.biometrics.shared.model.LockoutMode.TIMED
            if (r6 != r5) goto L7d
            goto L7e
        L7d:
            r3 = 0
        L7e:
            kotlinx.coroutines.flow.StateFlowImpl r4 = r4._isLockedOut
            r5 = 0
            com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(r3, r4, r5)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor.access$resetLockedOutState(com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean canFaceAuthRun() {
        return ((Boolean) this.repository.canRunFaceAuth.$$delegate_0.getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final Flow getAuthenticationStatus() {
        return this.authenticationStatus;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isAuthRunning() {
        return ((Boolean) this.repository._isAuthRunning.getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final StateFlow isAuthenticated() {
        return this.isAuthenticated;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final Flow isBypassEnabled() {
        return this.isBypassEnabled;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final StateFlow isCameraPrivacyInterfering() {
        return this.isCameraPrivacyInterfering;
    }

    public final boolean isDetectRunning() {
        return ((Boolean) this.repository.isDetectRunning.getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isFaceAuthEnabledAndEnrolled() {
        return ((Boolean) this.biometricSettingsRepository.isFaceAuthEnrolledAndEnabled.$$delegate_0.getValue()).booleanValue();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final boolean isFaceAuthStrong() {
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) this.facePropertyRepository.sensorInfo.$$delegate_0.getValue();
        return (faceSensorInfo != null ? faceSensorInfo.strength : null) == SensorStrength.STRONG;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final StateFlow isLockedOut() {
        return this.isLockedOut;
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onAccessibilityAction() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_ACCESSIBILITY_ACTION, false);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onDeviceLifted() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_PICK_UP_GESTURE_TRIGGERED, true);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onNotificationPanelClicked() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_NOTIFICATION_PANEL_CLICKED, true);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onPrimaryBouncerUserInput() {
        this.repository.cancel();
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onShadeExpansionStarted() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_QS_EXPANDED, false);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onSwipeUpOnBouncer() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SWIPE_UP_ON_BOUNCER, false);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onUdfpsSensorTouched() {
        runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_UDFPS_POINTER_DOWN, false);
    }

    @Override // com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor
    public final void onWalletLaunched() {
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) this.facePropertyRepository.sensorInfo.$$delegate_0.getValue();
        if ((faceSensorInfo != null ? faceSensorInfo.strength : null) == SensorStrength.STRONG) {
            runFaceAuth(FaceAuthUiEvent.FACE_AUTH_TRIGGERED_OCCLUDING_APP_REQUESTED, true);
        }
    }

    public final void runFaceAuth(FaceAuthUiEvent faceAuthUiEvent, boolean z) {
        if (((Boolean) this._pendingFaceAuthConfirmationInSecureLockDevice.getValue()).booleanValue() || ((Boolean) this._pendingRetryBiometricAuthInSecureLockDevice.getValue()).booleanValue()) {
            return;
        }
        DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl = this.repository;
        boolean zBooleanValue = ((Boolean) deviceEntryFaceAuthRepositoryImpl.isLockedOut.getValue()).booleanValue();
        StateFlowImpl stateFlowImpl = this.faceAuthenticationStatusOverride;
        if (zBooleanValue && !((Boolean) this.isBypassEnabled.$$delegate_0.getValue()).booleanValue()) {
            ErrorFaceAuthenticationStatus errorFaceAuthenticationStatus = new ErrorFaceAuthenticationStatus(9, this.context.getResources().getString(R.string.keyguard_face_unlock_unavailable));
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, errorFaceAuthenticationStatus);
        } else {
            stateFlowImpl.setValue(null);
            LogBuffer logBuffer = this.faceAuthenticationLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, new FaceAuthenticationLogger$$ExternalSyntheticLambda0(2), null);
            ((LogMessageImpl) logMessageObtain).str1 = faceAuthUiEvent.getReason();
            logBuffer.commit(logMessageObtain);
            deviceEntryFaceAuthRepositoryImpl.requestAuthenticate(faceAuthUiEvent, z);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = keyguardUpdateMonitor.mFaceAuthInteractor;
        if (systemUIDeviceEntryFaceAuthInteractor != null) {
            systemUIDeviceEntryFaceAuthInteractor.listeners.remove(keyguardUpdateMonitor.mFaceAuthenticationListener);
        }
        keyguardUpdateMonitor.mFaceAuthInteractor = this;
        this.listeners.add(keyguardUpdateMonitor.mFaceAuthenticationListener);
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(this.authenticationStatus, new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$1(this, null));
        CoroutineDispatcher coroutineDispatcher = this.mainDispatcher;
        Flow flowFlowOn = FlowKt.flowOn(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, coroutineDispatcher);
        CoroutineScope coroutineScope = this.applicationScope;
        FlowKt.launchIn(flowFlowOn, coroutineScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(this.detectionStatus, new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$2(this, null)), coroutineDispatcher), coroutineScope);
        DeviceEntryFaceAuthRepositoryImpl deviceEntryFaceAuthRepositoryImpl = this.repository;
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(deviceEntryFaceAuthRepositoryImpl.isLockedOut, new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$3(this, null)), coroutineDispatcher), coroutineScope);
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(deviceEntryFaceAuthRepositoryImpl._isAuthRunning, new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$4(this, null)), coroutineDispatcher), coroutineScope);
        StateFlowImpl stateFlowImpl = deviceEntryFaceAuthRepositoryImpl.isAuthenticated;
        UserRepositoryImpl userRepositoryImpl = this.userRepository;
        UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = userRepositoryImpl.selectedUserInfo;
        ReadonlyStateFlow readonlyStateFlow = userRepositoryImpl.selectedUser;
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(FlowKt.onEach(com.android.systemui.util.kotlin.FlowKt.sample(stateFlowImpl, userRepositoryImpl$special$$inlined$map$2, SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$7.INSTANCE), new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$8(this, null)), new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$9(this, null)), coroutineDispatcher), coroutineScope);
        BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl = this.biometricSettingsRepository;
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(biometricSettingsRepositoryImpl.isFaceAuthEnrolledAndEnabled, new SystemUIDeviceEntryFaceAuthInteractor$observeFaceAuthStateUpdates$10(this, null)), coroutineDispatcher), coroutineScope);
        FlowKt.launchIn(this.isCameraPrivacyInterfering, coroutineScope);
        this.faceAuthenticationLogger.logBuffer.log("DeviceEntryFaceAuthRepositoryLog", LogLevel.DEBUG, "KeyguardFaceAuthInteractor started", null);
        SafeFlow safeFlowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise((Flow) this.isBouncerShowingSoon$delegate.getValue());
        int i = 0;
        SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1(i);
        systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1.$this_unsafeTransform$inlined = safeFlowPairwise;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1(i);
        systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1, new AnonymousClass2(null)), coroutineScope);
        SafeFlow safeFlowPairwise2 = com.android.systemui.util.kotlin.FlowKt.pairwise(this.alternateBouncerInteractor.isVisible);
        SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$12 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1(i);
        systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$12.$this_unsafeTransform$inlined = safeFlowPairwise2;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$12 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1(i);
        systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$12.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$12;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$12, new AnonymousClass3(null)), coroutineScope);
        ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.AOD;
        KeyguardState keyguardState2 = KeyguardState.LOCKSCREEN;
        Edge.StateToState stateToState = new Edge.StateToState(keyguardState, keyguardState2);
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.keyguardTransitionInteractor;
        listBuilderCreateListBuilder.add(keyguardTransitionInteractor.transition(stateToState));
        listBuilderCreateListBuilder.add(keyguardTransitionInteractor.transition(new Edge.StateToState(KeyguardState.OFF, keyguardState2)));
        listBuilderCreateListBuilder.add(keyguardTransitionInteractor.transition(new Edge.StateToState(KeyguardState.DOZING, keyguardState2)));
        Edge.Companion.create((ContentKey) Scenes.Dream, keyguardState2);
        listBuilderCreateListBuilder.add(keyguardTransitionInteractor.transition(new Edge.StateToState(KeyguardState.DREAMING, keyguardState2)));
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(listBuilderCreateListBuilder.build());
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1(i);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2();
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$1;
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2.this$0 = this;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$2, new AnonymousClass6(null)), coroutineScope);
        SafeFlow safeFlowPairwise3 = com.android.systemui.util.kotlin.FlowKt.pairwise(this.mobileConnectionsRepository.isAnySimSecure());
        int i2 = 1;
        SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$13 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$1(i2);
        systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$13.$this_unsafeTransform$inlined = safeFlowPairwise3;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1 systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$13 = new SystemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$1(i2);
        systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$13.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$filter$13;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(systemUIDeviceEntryFaceAuthInteractorKt$whenItFlipsToTrue$$inlined$map$13, new AnonymousClass7(null)), coroutineScope);
        SafeFlow safeFlowSample = com.android.systemui.util.kotlin.FlowKt.sample(this.deviceEntryFingerprintAuthInteractor.isLockedOut, biometricSettingsRepositoryImpl.isFaceAuthEnrolledAndEnabled, AnonymousClass10.INSTANCE);
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$3 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$3 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$3(i);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$3.$this_unsafeTransform$inlined = safeFlowSample;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1(i);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$3;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(com.android.systemui.util.kotlin.FlowKt.sample(systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1, readonlyStateFlow, AnonymousClass15.INSTANCE), new AnonymousClass16(null)), coroutineScope);
        SafeFlow safeFlowPairwise4 = com.android.systemui.util.kotlin.FlowKt.pairwise(readonlyStateFlow);
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$3 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$32 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$3(i2);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$32.$this_unsafeTransform$inlined = safeFlowPairwise4;
        VarHandle.storeStoreFence();
        SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1 systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$12 = new SystemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$1(i2);
        systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$12.$this_unsafeTransform$inlined = systemUIDeviceEntryFaceAuthInteractor$start$$inlined$filter$32;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(com.android.systemui.util.kotlin.FlowKt.sample(systemUIDeviceEntryFaceAuthInteractor$start$$inlined$map$12, (Flow) this.isBouncerVisible$delegate.getValue(), AnonymousClass21.INSTANCE), new AnonymousClass22(null)), coroutineScope);
        FlowKt.launchIn(FlowKt.onEach(this.facePropertyRepository.cameraInfo, new AnonymousClass23(null)), coroutineScope);
    }
}
