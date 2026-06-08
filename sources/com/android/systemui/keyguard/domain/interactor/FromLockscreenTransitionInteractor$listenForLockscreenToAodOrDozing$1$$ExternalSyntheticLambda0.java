package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FromLockscreenTransitionInteractor$listenForLockscreenToAodOrDozing$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FromLockscreenTransitionInteractor f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TransitionStep transitionStep = (TransitionStep) obj;
        Object value = this.f$0.keyguardInteractor.asleepKeyguardState.$$delegate_0.getValue();
        KeyguardState keyguardState = KeyguardState.AOD;
        return (value == keyguardState && transitionStep.from == keyguardState) ? TransitionModeOnCanceled.REVERSE : TransitionModeOnCanceled.LAST_VALUE;
    }
}
