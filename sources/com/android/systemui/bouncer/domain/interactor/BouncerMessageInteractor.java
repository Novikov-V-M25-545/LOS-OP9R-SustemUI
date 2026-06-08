package com.android.systemui.bouncer.domain.interactor;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl;
import com.android.systemui.bouncer.data.repository.BouncerMessageRepositoryImpl;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import com.android.systemui.keyguard.data.repository.TrustRepositoryImpl;
import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerMessageInteractor {
    public final ReadonlyStateFlow authenticationFlags;
    public final BiometricSettingsRepositoryImpl biometricSettingsRepository;
    public final StateFlowImpl bouncerMessage;
    public final CountDownTimerUtil countDownTimerUtil;
    public final FacePropertyRepositoryImpl facePropertyRepository;
    public final BouncerMessageInteractor$special$$inlined$map$1 initialBouncerMessage;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isAnyBiometricsEnabledAndEnrolled;
    public final ReadonlyStateFlow isFaceAuthCurrentlyAllowedOnBouncer;
    public final ReadonlyStateFlow isFingerprintAuthCurrentlyAllowedOnBouncer;
    public final BouncerMessageInteractor$kumCallback$1 kumCallback;
    public final BouncerMessageRepositoryImpl repository;
    public final Lazy secureLockDeviceInteractor;
    public final KeyguardSecurityModel securityModel;
    public final SystemPropertiesHelper systemPropertiesHelper;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            ((Boolean) obj3).getClass();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.L$0 = (BouncerMessageModel) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            BouncerMessageModel bouncerMessageModel = (BouncerMessageModel) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (z) {
                return bouncerMessageModel;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = BouncerMessageInteractor.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((BouncerMessageModel) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BouncerMessageModel bouncerMessageModel = (BouncerMessageModel) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BouncerMessageInteractor.this.setMessage(bouncerMessageModel, null);
            return Unit.INSTANCE;
        }
    }

    public BouncerMessageInteractor(BouncerMessageRepositoryImpl bouncerMessageRepositoryImpl, UserRepositoryImpl userRepositoryImpl, CountDownTimerUtil countDownTimerUtil, KeyguardUpdateMonitor keyguardUpdateMonitor, TrustRepositoryImpl trustRepositoryImpl, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, SystemPropertiesHelper systemPropertiesHelper, PrimaryBouncerInteractor primaryBouncerInteractor, CoroutineScope coroutineScope, FacePropertyRepositoryImpl facePropertyRepositoryImpl, KeyguardSecurityModel keyguardSecurityModel, DeviceEntryBiometricsAllowedInteractor deviceEntryBiometricsAllowedInteractor, Lazy lazy) {
        this.repository = bouncerMessageRepositoryImpl;
        this.userRepository = userRepositoryImpl;
        this.countDownTimerUtil = countDownTimerUtil;
        this.biometricSettingsRepository = biometricSettingsRepositoryImpl;
        this.systemPropertiesHelper = systemPropertiesHelper;
        this.facePropertyRepository = facePropertyRepositoryImpl;
        this.securityModel = keyguardSecurityModel;
        this.secureLockDeviceInteractor = lazy;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = deviceEntryBiometricsAllowedInteractor.isFaceCurrentlyAllowedOnBouncer;
        Boolean bool = Boolean.FALSE;
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1, coroutineScope, startedEagerly, bool);
        this.isFaceAuthCurrentlyAllowedOnBouncer = readonlyStateFlowStateIn;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(deviceEntryBiometricsAllowedInteractor.isFingerprintCurrentlyAllowedOnBouncer, coroutineScope, startedEagerly, bool);
        this.isFingerprintAuthCurrentlyAllowedOnBouncer = readonlyStateFlowStateIn2;
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(biometricSettingsRepositoryImpl.authenticationFlags, coroutineScope, startedEagerly, new AuthenticationFlags(userRepositoryImpl.getSelectedUserInfo().id, 0));
        this.authenticationFlags = readonlyStateFlowStateIn3;
        BouncerMessageInteractor$kumCallback$1 bouncerMessageInteractor$kumCallback$1 = new BouncerMessageInteractor$kumCallback$1();
        bouncerMessageInteractor$kumCallback$1.$deviceEntryBiometricsAllowedInteractor = deviceEntryBiometricsAllowedInteractor;
        bouncerMessageInteractor$kumCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.kumCallback = bouncerMessageInteractor$kumCallback$1;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(biometricSettingsRepositoryImpl.isFaceAuthEnrolledAndEnabled, biometricSettingsRepositoryImpl.isFingerprintEnrolledAndEnabled, new BouncerMessageInteractorKt$or$1(3, null));
        this.isAnyBiometricsEnabledAndEnrolled = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        Flow[] flowArr = {primaryBouncerInteractor.lastShownSecurityMode, readonlyStateFlowStateIn3, trustRepositoryImpl.isCurrentUserTrustManaged(), flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, deviceEntryBiometricsAllowedInteractor.isFingerprintLockedOut, deviceEntryBiometricsAllowedInteractor.isFaceLockedOut, readonlyStateFlowStateIn2, readonlyStateFlowStateIn, (Flow) ((SecureLockDeviceInteractor) lazy.get()).enrolledStrongBiometricModalities$delegate.getValue()};
        BouncerMessageInteractor$special$$inlined$combine$1 bouncerMessageInteractor$special$$inlined$combine$1 = new BouncerMessageInteractor$special$$inlined$combine$1();
        bouncerMessageInteractor$special$$inlined$combine$1.$flows$inlined = flowArr;
        VarHandle.storeStoreFence();
        BouncerMessageInteractor$special$$inlined$map$1 bouncerMessageInteractor$special$$inlined$map$1 = new BouncerMessageInteractor$special$$inlined$map$1();
        bouncerMessageInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = bouncerMessageInteractor$special$$inlined$combine$1;
        bouncerMessageInteractor$special$$inlined$map$1.$trustRepository$inlined = trustRepositoryImpl;
        bouncerMessageInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.initialBouncerMessage = bouncerMessageInteractor$special$$inlined$map$1;
        this.bouncerMessage = bouncerMessageRepositoryImpl.bouncerMessage;
        keyguardUpdateMonitor.registerCallback(bouncerMessageInteractor$kumCallback$1);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.filterNotNull(FlowKt.combine(primaryBouncerInteractor.isShowing, bouncerMessageInteractor$special$$inlined$map$1, ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled, new AnonymousClass1(4, null))), new AnonymousClass2(null)), coroutineScope);
    }

    public final KeyguardSecurityModel.SecurityMode getCurrentSecurityMode() {
        return this.securityModel.getSecurityMode(this.userRepository.getSelectedUserInfo().id);
    }

    public final BouncerMessageModel getDefaultMessage() {
        BouncerMessageStrings bouncerMessageStrings = BouncerMessageStrings.INSTANCE;
        return BouncerMessageInteractorKt.toMessage(BouncerMessageStrings.defaultMessage(BouncerMessageInteractorKt.toAuthModel(getCurrentSecurityMode()), ((Boolean) this.isFingerprintAuthCurrentlyAllowedOnBouncer.$$delegate_0.getValue()).booleanValue(), ((Boolean) this.isFaceAuthCurrentlyAllowedOnBouncer.$$delegate_0.getValue()).booleanValue(), isSecureLockDeviceEnabled()));
    }

    public final boolean isSecureLockDeviceEnabled() {
        return ((Boolean) ((SecureLockDeviceInteractor) this.secureLockDeviceInteractor.get()).isSecureLockDeviceEnabled.$$delegate_0.getValue()).booleanValue();
    }

    public final void setFaceAcquisitionMessage(String str) {
        setMessage(BouncerMessageInteractorKt.defaultMessage(getCurrentSecurityMode(), str, ((Boolean) this.isFingerprintAuthCurrentlyAllowedOnBouncer.$$delegate_0.getValue()).booleanValue(), ((Boolean) this.isFaceAuthCurrentlyAllowedOnBouncer.$$delegate_0.getValue()).booleanValue(), isSecureLockDeviceEnabled()), BiometricSourceType.FACE);
    }

    public final void setMessage(BouncerMessageModel bouncerMessageModel, BiometricSourceType biometricSourceType) {
        if (((Boolean) ((SecureLockDeviceInteractor) this.secureLockDeviceInteractor.get()).suppressBouncerMessageUpdates.$$delegate_0.getValue()).booleanValue()) {
            return;
        }
        BouncerMessageRepositoryImpl bouncerMessageRepositoryImpl = this.repository;
        bouncerMessageRepositoryImpl._bouncerMessage.setValue(bouncerMessageModel);
        bouncerMessageRepositoryImpl.messageSource = biometricSourceType;
    }
}
