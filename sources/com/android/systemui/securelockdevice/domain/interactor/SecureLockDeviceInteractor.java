package com.android.systemui.securelockdevice.domain.interactor;

import android.security.authenticationpolicy.AuthenticationPolicyManager;
import android.security.authenticationpolicy.DisableSecureLockDeviceParams;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.domain.interactor.FacePropertyInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricSettingsInteractor;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepositoryImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SecureLockDeviceInteractor {
    public final StateFlowImpl _isBiometricAuthVisible;
    public final StateFlowImpl _isFullyUnlockedAndReadyToDismiss;
    public final StateFlowImpl _showConfirmBiometricAuthButton;
    public final StateFlowImpl _showTryAgainButton;
    public final StateFlowImpl _showingError;
    public final StateFlowImpl _strongBiometricAuthenticationComplete;
    public final AuthenticationPolicyManager authenticationPolicyManager;
    public final SystemUIDeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    public Runnable disappearAnimationFinishedRunnable;
    public final Lazy enrolledStrongBiometricModalities$delegate;
    public final Lazy hasFace$delegate;
    public final Lazy hasFingerprint$delegate;
    public final ReadonlyStateFlow isAuthenticatedButPendingDismissal;
    public final ReadonlyStateFlow isBiometricAuthVisible;
    public final ReadonlyStateFlow isFullyUnlockedAndReadyToDismiss;
    public final ReadonlyStateFlow isSecureLockDeviceEnabled;
    public final dagger.Lazy keyguardTransitionInteractor;
    public Long lastProcessedFaceAuthSuccessTime;
    public final LockPatternUtils lockPatternUtils;
    public final LogBuffer logBuffer;
    public final ReadonlyStateFlow requiresPrimaryAuthForSecureLockDevice;
    public final ReadonlyStateFlow requiresStrongBiometricAuthForSecureLockDevice;
    public final SecureLockDeviceRepositoryImpl secureLockDeviceRepository;
    public final SelectedUserInteractor selectedUserInteractor;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 shouldListenForBiometricAuth;
    public final ReadonlyStateFlow showConfirmBiometricAuthButton;
    public final ReadonlyStateFlow showTryAgainButton;
    public final ReadonlyStateFlow showingError;
    public final ReadonlyStateFlow suppressBouncerMessageUpdates;

    /* JADX INFO: renamed from: com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass4 implements FlowCollector {
            public /* synthetic */ SecureLockDeviceInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).getClass();
                SecureLockDeviceInteractor secureLockDeviceInteractor = this.this$0;
                secureLockDeviceInteractor.logBuffer.log("SecureLockDeviceInteractor", LogLevel.DEBUG, "onGoneTransitionFinished", null);
                AuthenticationPolicyManager authenticationPolicyManager = secureLockDeviceInteractor.authenticationPolicyManager;
                if (authenticationPolicyManager != null) {
                    authenticationPolicyManager.disableSecureLockDevice(new DisableSecureLockDeviceParams("Disabling secure lock device on completed two-factor primary and strong biometric authentication"));
                }
                secureLockDeviceInteractor.resetBiometricAuthState(false);
                StateFlowImpl stateFlowImpl = secureLockDeviceInteractor._isFullyUnlockedAndReadyToDismiss;
                Boolean bool = Boolean.FALSE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
                StateFlowImpl stateFlowImpl2 = secureLockDeviceInteractor._strongBiometricAuthenticationComplete;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, bool);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SecureLockDeviceInteractor.this.new AnonymousClass1(continuation);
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
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            SecureLockDeviceInteractor secureLockDeviceInteractor = SecureLockDeviceInteractor.this;
            ReadonlyStateFlow readonlyStateFlow = secureLockDeviceInteractor.isFullyUnlockedAndReadyToDismiss;
            SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1 secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1 = new SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1(0);
            secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = readonlyStateFlow;
            VarHandle.storeStoreFence();
            ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$1, new SecureLockDeviceInteractor$1$invokeSuspend$$inlined$flatMapLatest$1(secureLockDeviceInteractor, null));
            SecureLockDeviceInteractor secureLockDeviceInteractor2 = SecureLockDeviceInteractor.this;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = secureLockDeviceInteractor2;
            VarHandle.storeStoreFence();
            this.label = 1;
            SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$2$2 secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$2$2 = new SecureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$2$2();
            secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$2$2.$this_unsafeFlow = anonymousClass4;
            VarHandle.storeStoreFence();
            Object objCollect = channelFlowTransformLatestTransformLatest.collect(secureLockDeviceInteractor$1$invokeSuspend$$inlined$filter$2$2, this);
            if (objCollect != coroutineSingletons) {
                objCollect = unit;
            }
            return objCollect == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    public SecureLockDeviceInteractor(CoroutineScope coroutineScope, LogBuffer logBuffer, SecureLockDeviceRepositoryImpl secureLockDeviceRepositoryImpl, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor, dagger.Lazy lazy, FacePropertyInteractor facePropertyInteractor, LockPatternUtils lockPatternUtils, AuthenticationPolicyManager authenticationPolicyManager, SelectedUserInteractor selectedUserInteractor, dagger.Lazy lazy2) {
        this.logBuffer = logBuffer;
        this.secureLockDeviceRepository = secureLockDeviceRepositoryImpl;
        this.deviceEntryFaceAuthInteractor = systemUIDeviceEntryFaceAuthInteractor;
        this.lockPatternUtils = lockPatternUtils;
        this.authenticationPolicyManager = authenticationPolicyManager;
        this.selectedUserInteractor = selectedUserInteractor;
        this.keyguardTransitionInteractor = lazy2;
        CallbackFlowBuilder callbackFlowBuilder = secureLockDeviceRepositoryImpl.isSecureLockDeviceEnabled;
        Boolean bool = Boolean.FALSE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        this.isSecureLockDeviceEnabled = FlowKt.stateIn(callbackFlowBuilder, coroutineScope, startedEagerly, bool);
        this.requiresPrimaryAuthForSecureLockDevice = FlowKt.stateIn(secureLockDeviceRepositoryImpl.requiresPrimaryAuthForSecureLockDevice, coroutineScope, startedEagerly, bool);
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(secureLockDeviceRepositoryImpl.requiresStrongBiometricAuthForSecureLockDevice, coroutineScope, startedEagerly, bool);
        this.requiresStrongBiometricAuthForSecureLockDevice = readonlyStateFlowStateIn;
        this.suppressBouncerMessageUpdates = FlowKt.stateIn(secureLockDeviceRepositoryImpl.suppressBouncerMessageUpdates, coroutineScope, startedEagerly, bool);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isBiometricAuthVisible = stateFlowImplMutableStateFlow;
        this.isBiometricAuthVisible = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._strongBiometricAuthenticationComplete = stateFlowImplMutableStateFlow2;
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isFullyUnlockedAndReadyToDismiss = stateFlowImplMutableStateFlow3;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        this.isFullyUnlockedAndReadyToDismiss = readonlyStateFlow;
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
        this.isAuthenticatedButPendingDismissal = FlowKt.stateIn(FlowKt.flowCombine(stateFlowImplMutableStateFlow2, readonlyStateFlow, new SecureLockDeviceInteractor$isAuthenticatedButPendingDismissal$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._showConfirmBiometricAuthButton = stateFlowImplMutableStateFlow4;
        ReadonlyStateFlow readonlyStateFlow2 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow4);
        this.showConfirmBiometricAuthButton = readonlyStateFlow2;
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(bool);
        this._showTryAgainButton = stateFlowImplMutableStateFlow5;
        ReadonlyStateFlow readonlyStateFlow3 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow5);
        this.showTryAgainButton = readonlyStateFlow3;
        StateFlowImpl stateFlowImplMutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        this._showingError = stateFlowImplMutableStateFlow6;
        this.showingError = new ReadonlyStateFlow(stateFlowImplMutableStateFlow6);
        this.shouldListenForBiometricAuth = FlowKt.combine(readonlyStateFlowStateIn, readonlyStateFlow2, readonlyStateFlow3, new SecureLockDeviceInteractor$shouldListenForBiometricAuth$1(4, null));
        SecureLockDeviceInteractor$$ExternalSyntheticLambda0 secureLockDeviceInteractor$$ExternalSyntheticLambda0 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda0();
        secureLockDeviceInteractor$$ExternalSyntheticLambda0.f$0 = deviceEntryBiometricSettingsInteractor;
        secureLockDeviceInteractor$$ExternalSyntheticLambda0.f$1 = lazy;
        secureLockDeviceInteractor$$ExternalSyntheticLambda0.f$2 = facePropertyInteractor;
        VarHandle.storeStoreFence();
        this.enrolledStrongBiometricModalities$delegate = LazyKt__LazyJVMKt.lazy(secureLockDeviceInteractor$$ExternalSyntheticLambda0);
        SecureLockDeviceInteractor$$ExternalSyntheticLambda1 secureLockDeviceInteractor$$ExternalSyntheticLambda1 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda1(0);
        secureLockDeviceInteractor$$ExternalSyntheticLambda1.f$0 = this;
        secureLockDeviceInteractor$$ExternalSyntheticLambda1.f$1 = coroutineScope;
        VarHandle.storeStoreFence();
        this.hasFingerprint$delegate = LazyKt__LazyJVMKt.lazy(secureLockDeviceInteractor$$ExternalSyntheticLambda1);
        SecureLockDeviceInteractor$$ExternalSyntheticLambda1 secureLockDeviceInteractor$$ExternalSyntheticLambda12 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda1(1);
        secureLockDeviceInteractor$$ExternalSyntheticLambda12.f$0 = this;
        secureLockDeviceInteractor$$ExternalSyntheticLambda12.f$1 = coroutineScope;
        VarHandle.storeStoreFence();
        this.hasFace$delegate = LazyKt__LazyJVMKt.lazy(secureLockDeviceInteractor$$ExternalSyntheticLambda12);
    }

    public final void onBiometricAuthUiHidden() {
        LogLevel logLevel = LogLevel.DEBUG;
        SecureLockDeviceInteractor$$ExternalSyntheticLambda3 secureLockDeviceInteractor$$ExternalSyntheticLambda3 = new SecureLockDeviceInteractor$$ExternalSyntheticLambda3(0);
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("SecureLockDeviceInteractor", logLevel, secureLockDeviceInteractor$$ExternalSyntheticLambda3, null);
        StateFlowImpl stateFlowImpl = this._isFullyUnlockedAndReadyToDismiss;
        ((LogMessageImpl) logMessageObtain).bool1 = ((Boolean) stateFlowImpl.getValue()).booleanValue();
        logBuffer.commit(logMessageObtain);
        this.deviceEntryFaceAuthInteractor.repository.cancel();
        if (((Boolean) stateFlowImpl.getValue()).booleanValue()) {
            return;
        }
        logBuffer.log("SecureLockDeviceInteractor", logLevel, "User exited secure lock device biometric auth screen without authenticating, set secure lock device strong auth flag.", null);
        this.lockPatternUtils.requireStrongAuth(LineageHardwareManager.FEATURE_TOUCH_HOVERING, this.selectedUserInteractor.getSelectedUserId());
        resetBiometricAuthState(false);
    }

    public final void resetBiometricAuthState(boolean z) {
        this.logBuffer.log("SecureLockDeviceInteractor", LogLevel.DEBUG, ClockEventController$$ExternalSyntheticOutline0.m("resetBiometricAuthState(isBiometricAuthRequested ", ")", z), null);
        StateFlowImpl stateFlowImpl = this.secureLockDeviceRepository.suppressBouncerMessageUpdates;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        if (!z) {
            StateFlowImpl stateFlowImpl2 = this._isBiometricAuthVisible;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, bool);
        }
        StateFlowImpl stateFlowImpl3 = this._showConfirmBiometricAuthButton;
        stateFlowImpl3.getClass();
        stateFlowImpl3.updateState(null, bool);
        StateFlowImpl stateFlowImpl4 = this._showTryAgainButton;
        stateFlowImpl4.getClass();
        stateFlowImpl4.updateState(null, bool);
        StateFlowImpl stateFlowImpl5 = this._showingError;
        stateFlowImpl5.getClass();
        stateFlowImpl5.updateState(null, bool);
    }

    public final void suppressBouncerMessages() {
        this.logBuffer.log("SecureLockDeviceInteractor", LogLevel.DEBUG, "suppressBouncerMessages", null);
        StateFlowImpl stateFlowImpl = this.secureLockDeviceRepository.suppressBouncerMessageUpdates;
        Boolean bool = Boolean.TRUE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }
}
