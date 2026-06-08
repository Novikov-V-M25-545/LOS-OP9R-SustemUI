package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.wm.shell.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BouncerInteractor$isOneHandedModeSupported$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ BouncerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BouncerInteractor$isOneHandedModeSupported$1(BouncerInteractor bouncerInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = bouncerInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        BouncerInteractor$isOneHandedModeSupported$1 bouncerInteractor$isOneHandedModeSupported$1 = new BouncerInteractor$isOneHandedModeSupported$1(this.this$0, (Continuation) obj4);
        bouncerInteractor$isOneHandedModeSupported$1.Z$0 = zBooleanValue;
        bouncerInteractor$isOneHandedModeSupported$1.L$0 = (AuthenticationMethodModel) obj2;
        return bouncerInteractor$isOneHandedModeSupported$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        AuthenticationMethodModel authenticationMethodModel = (AuthenticationMethodModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(z || (this.this$0.repository.applicationContext.getResources().getBoolean(R.bool.can_use_one_handed_bouncer) && !(authenticationMethodModel instanceof AuthenticationMethodModel.Password)));
    }
}
