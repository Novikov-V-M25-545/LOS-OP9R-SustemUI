package com.android.systemui.bouncer.ui.viewmodel;

import com.android.systemui.authentication.domain.interactor.AuthenticationResult;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AuthMethodBouncerViewModel$onActivated$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AuthMethodBouncerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthMethodBouncerViewModel$onActivated$2(AuthMethodBouncerViewModel authMethodBouncerViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = authMethodBouncerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AuthMethodBouncerViewModel$onActivated$2 authMethodBouncerViewModel$onActivated$2 = new AuthMethodBouncerViewModel$onActivated$2(this.this$0, continuation);
        authMethodBouncerViewModel$onActivated$2.L$0 = obj;
        return authMethodBouncerViewModel$onActivated$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthMethodBouncerViewModel$onActivated$2) create((AuthMethodBouncerViewModel.AuthenticationRequest) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        BouncerHapticPlayer bouncerHapticPlayer;
        AuthMethodBouncerViewModel.AuthenticationRequest authenticationRequest = (AuthMethodBouncerViewModel.AuthenticationRequest) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) this.this$0.isInputEnabled.getValue()).booleanValue()) {
                BouncerInteractor bouncerInteractor = this.this$0.interactor;
                List list = authenticationRequest.input;
                this.L$0 = authenticationRequest;
                this.label = 1;
                obj = bouncerInteractor.authenticate(list, false, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return unit;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AuthenticationResult authenticationResult = (AuthenticationResult) obj;
        AuthenticationResult authenticationResult2 = AuthenticationResult.SKIPPED;
        if (authenticationResult == authenticationResult2) {
            authenticationRequest.getClass();
        }
        AuthMethodBouncerViewModel authMethodBouncerViewModel = this.this$0;
        authMethodBouncerViewModel.getClass();
        if (authenticationResult != authenticationResult2 && (bouncerHapticPlayer = authMethodBouncerViewModel.bouncerHapticPlayer) != null) {
            bouncerHapticPlayer.playAuthenticationFeedback(authenticationResult == AuthenticationResult.SUCCEEDED);
        }
        StateFlowImpl stateFlowImpl = this.this$0._animateFailure;
        AuthenticationResult authenticationResult3 = AuthenticationResult.SUCCEEDED;
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(authenticationResult != authenticationResult3, stateFlowImpl, null);
        this.this$0.clearInput();
        if (authenticationResult == authenticationResult3) {
            this.this$0.onSuccessfulAuthentication();
        }
        return unit;
    }
}
