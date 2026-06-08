package com.android.systemui.biometrics.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LogContextInteractorImpl$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardTransitionInteractor f$1;
    public /* synthetic */ LogContextInteractorImpl f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.f$1;
        LogContextInteractorImpl logContextInteractorImpl = this.f$2;
        StateFlow stateFlow = keyguardTransitionInteractor.startedKeyguardTransitionStep;
        LogContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1 logContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1 = new LogContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1();
        logContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        logContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1.this$0 = logContextInteractorImpl;
        VarHandle.storeStoreFence();
        return logContextInteractorImpl$displayState_delegate$lambda$1$$inlined$map$1;
    }
}
