package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PromptViewModel$isCredentialButtonVisible$1 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;

    public PromptViewModel$isCredentialButtonVisible$1(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj5).booleanValue();
        PromptViewModel$isCredentialButtonVisible$1 promptViewModel$isCredentialButtonVisible$1 = new PromptViewModel$isCredentialButtonVisible$1((Continuation) obj6);
        promptViewModel$isCredentialButtonVisible$1.L$0 = (PromptSize) obj;
        promptViewModel$isCredentialButtonVisible$1.L$1 = (PromptAuthState) obj3;
        promptViewModel$isCredentialButtonVisible$1.Z$0 = zBooleanValue;
        promptViewModel$isCredentialButtonVisible$1.Z$1 = zBooleanValue2;
        return promptViewModel$isCredentialButtonVisible$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PromptSize promptSize = (PromptSize) this.L$0;
        PromptAuthState promptAuthState = (PromptAuthState) this.L$1;
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(PromptSizeKt.isMedium(promptSize) && !promptAuthState.isAuthenticated && z && !z2);
    }
}
