package com.android.systemui.securelockdevice.ui.viewmodel;

import com.android.systemui.biometrics.shared.model.BiometricModality;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1;
import com.android.systemui.keyguard.shared.model.SuccessFingerprintAuthenticationStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$4 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$4$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
            super(2, continuation);
            this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SuccessFingerprintAuthenticationStatus) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
                BiometricModality biometricModality = BiometricModality.Fingerprint;
                this.label = 1;
                if (secureLockDeviceBiometricAuthContentViewModel.showAuthenticated(biometricModality, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$4(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SecureLockDeviceBiometricAuthContentViewModel$listenForFingerprintMessages$4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel = this.this$0;
            DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$1 = secureLockDeviceBiometricAuthContentViewModel.fingerprintSuccessStatus;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(secureLockDeviceBiometricAuthContentViewModel, null);
            this.label = 1;
            if (FlowKt.collectLatest(deviceEntryFingerprintAuthInteractor$special$$inlined$map$1, anonymousClass1, this) == coroutineSingletons) {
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
