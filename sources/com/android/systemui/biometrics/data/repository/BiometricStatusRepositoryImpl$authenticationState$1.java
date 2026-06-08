package com.android.systemui.biometrics.data.repository;

import android.hardware.biometrics.AuthenticationStateListener;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.biometrics.events.AuthenticationAcquiredInfo;
import android.hardware.biometrics.events.AuthenticationErrorInfo;
import android.hardware.biometrics.events.AuthenticationFailedInfo;
import android.hardware.biometrics.events.AuthenticationHelpInfo;
import android.hardware.biometrics.events.AuthenticationStartedInfo;
import android.hardware.biometrics.events.AuthenticationStoppedInfo;
import android.hardware.biometrics.events.AuthenticationSucceededInfo;
import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import com.android.systemui.biometrics.shared.model.AuthenticationState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricStatusRepositoryImpl$authenticationState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricStatusRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricStatusRepositoryImpl$authenticationState$1(BiometricStatusRepositoryImpl biometricStatusRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = biometricStatusRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BiometricStatusRepositoryImpl$authenticationState$1 biometricStatusRepositoryImpl$authenticationState$1 = new BiometricStatusRepositoryImpl$authenticationState$1(this.this$0, continuation);
        biometricStatusRepositoryImpl$authenticationState$1.L$0 = obj;
        return biometricStatusRepositoryImpl$authenticationState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BiometricStatusRepositoryImpl$authenticationState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 = new BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0();
            biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            AuthenticationStateListener authenticationStateListener = new AuthenticationStateListener.Stub() { // from class: com.android.systemui.biometrics.data.repository.BiometricStatusRepositoryImpl$authenticationState$1$authenticationStateListener$1
                public final void onAuthenticationAcquired(AuthenticationAcquiredInfo authenticationAcquiredInfo) {
                    BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02 = biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0;
                    BiometricSourceType biometricSourceType = authenticationAcquiredInfo.getBiometricSourceType();
                    AuthenticationReason authenticationReasonAccess$toAuthenticationReason = BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationAcquiredInfo.getRequestReason());
                    int acquiredInfo = authenticationAcquiredInfo.getAcquiredInfo();
                    AuthenticationState.Acquired acquired = new AuthenticationState.Acquired();
                    acquired.biometricSourceType = biometricSourceType;
                    acquired.requestReason = authenticationReasonAccess$toAuthenticationReason;
                    acquired.acquiredInfo = acquiredInfo;
                    VarHandle.storeStoreFence();
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02.invoke(acquired);
                }

                public final void onAuthenticationError(AuthenticationErrorInfo authenticationErrorInfo) {
                    BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02 = biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0;
                    BiometricSourceType biometricSourceType = authenticationErrorInfo.getBiometricSourceType();
                    String errString = authenticationErrorInfo.getErrString();
                    int errCode = authenticationErrorInfo.getErrCode();
                    AuthenticationReason authenticationReasonAccess$toAuthenticationReason = BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationErrorInfo.getRequestReason());
                    AuthenticationState.Error error = new AuthenticationState.Error();
                    error.biometricSourceType = biometricSourceType;
                    error.errString = errString;
                    error.errCode = errCode;
                    error.requestReason = authenticationReasonAccess$toAuthenticationReason;
                    VarHandle.storeStoreFence();
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02.invoke(error);
                }

                public final void onAuthenticationFailed(AuthenticationFailedInfo authenticationFailedInfo) {
                    BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02 = biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0;
                    BiometricSourceType biometricSourceType = authenticationFailedInfo.getBiometricSourceType();
                    AuthenticationReason authenticationReasonAccess$toAuthenticationReason = BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationFailedInfo.getRequestReason());
                    int userId = authenticationFailedInfo.getUserId();
                    AuthenticationState.Failed failed = new AuthenticationState.Failed();
                    failed.biometricSourceType = biometricSourceType;
                    failed.requestReason = authenticationReasonAccess$toAuthenticationReason;
                    failed.userId = userId;
                    VarHandle.storeStoreFence();
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02.invoke(failed);
                }

                public final void onAuthenticationHelp(AuthenticationHelpInfo authenticationHelpInfo) {
                    BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02 = biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0;
                    BiometricSourceType biometricSourceType = authenticationHelpInfo.getBiometricSourceType();
                    String helpString = authenticationHelpInfo.getHelpString();
                    int helpCode = authenticationHelpInfo.getHelpCode();
                    AuthenticationReason authenticationReasonAccess$toAuthenticationReason = BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationHelpInfo.getRequestReason());
                    AuthenticationState.Help help = new AuthenticationState.Help();
                    help.biometricSourceType = biometricSourceType;
                    help.helpString = helpString;
                    help.helpCode = helpCode;
                    help.requestReason = authenticationReasonAccess$toAuthenticationReason;
                    VarHandle.storeStoreFence();
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02.invoke(help);
                }

                public final void onAuthenticationStarted(AuthenticationStartedInfo authenticationStartedInfo) {
                    BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02 = biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0;
                    BiometricSourceType biometricSourceType = authenticationStartedInfo.getBiometricSourceType();
                    AuthenticationReason authenticationReasonAccess$toAuthenticationReason = BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationStartedInfo.getRequestReason());
                    AuthenticationState.Started started = new AuthenticationState.Started();
                    started.biometricSourceType = biometricSourceType;
                    started.requestReason = authenticationReasonAccess$toAuthenticationReason;
                    VarHandle.storeStoreFence();
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02.invoke(started);
                }

                public final void onAuthenticationStopped(AuthenticationStoppedInfo authenticationStoppedInfo) {
                    BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02 = biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0;
                    BiometricSourceType biometricSourceType = authenticationStoppedInfo.getBiometricSourceType();
                    AuthenticationState.Stopped stopped = new AuthenticationState.Stopped();
                    stopped.biometricSourceType = biometricSourceType;
                    VarHandle.storeStoreFence();
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02.invoke(stopped);
                }

                public final void onAuthenticationSucceeded(AuthenticationSucceededInfo authenticationSucceededInfo) {
                    BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02 = biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0;
                    BiometricSourceType biometricSourceType = authenticationSucceededInfo.getBiometricSourceType();
                    boolean zIsIsStrongBiometric = authenticationSucceededInfo.isIsStrongBiometric();
                    AuthenticationReason authenticationReasonAccess$toAuthenticationReason = BiometricStatusRepositoryKt.access$toAuthenticationReason(authenticationSucceededInfo.getRequestReason());
                    int userId = authenticationSucceededInfo.getUserId();
                    AuthenticationState.Succeeded succeeded = new AuthenticationState.Succeeded();
                    succeeded.biometricSourceType = biometricSourceType;
                    succeeded.isStrongBiometric = zIsIsStrongBiometric;
                    succeeded.requestReason = authenticationReasonAccess$toAuthenticationReason;
                    succeeded.userId = userId;
                    VarHandle.storeStoreFence();
                    biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda02.invoke(succeeded);
                }
            };
            AuthenticationState.Idle idle = new AuthenticationState.Idle();
            VarHandle.storeStoreFence();
            biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0.invoke(idle);
            BiometricManager biometricManager = this.this$0.biometricManager;
            if (biometricManager != null) {
                biometricManager.registerAuthenticationStateListener(authenticationStateListener);
            }
            BiometricStatusRepositoryImpl biometricStatusRepositoryImpl = this.this$0;
            BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1 biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1 = new BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1();
            biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1.f$0 = biometricStatusRepositoryImpl;
            biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1.f$1 = authenticationStateListener;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, biometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda1, this) == coroutineSingletons) {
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
