package com.android.systemui.securelockdevice.ui.viewmodel;

import android.util.Log;
import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ SecureLockDeviceBiometricAuthContentViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2(SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = secureLockDeviceBiometricAuthContentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2 secureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2 = (SecureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        secureLockDeviceBiometricAuthContentViewModel$confirmAuthenticated$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        PromptAuthState promptAuthState = (PromptAuthState) this.this$0._isAuthenticated.getValue();
        boolean z = promptAuthState.isAuthenticated;
        Unit unit = Unit.INSTANCE;
        if (!z) {
            Log.w("SecureLockDeviceBiometricAuthContentViewModel", "Cannot confirm authenticated when not authenticated");
            return unit;
        }
        this.this$0.secureLockDeviceInteractor.suppressBouncerMessages();
        StateFlowImpl stateFlowImpl = this.this$0._isAuthenticated;
        PromptAuthState promptAuthState2 = new PromptAuthState(promptAuthState.isAuthenticated, promptAuthState.authenticatedModality, false, promptAuthState.delay);
        promptAuthState2.wasConfirmed = true;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, promptAuthState2);
        this.this$0.bouncerHapticPlayer.playAuthenticationFeedback(true);
        StateFlowImpl stateFlowImpl2 = this.this$0._showingError;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, bool);
        StandaloneCoroutine standaloneCoroutine = this.this$0.displayErrorJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.this$0.displayErrorJob = null;
        return unit;
    }
}
