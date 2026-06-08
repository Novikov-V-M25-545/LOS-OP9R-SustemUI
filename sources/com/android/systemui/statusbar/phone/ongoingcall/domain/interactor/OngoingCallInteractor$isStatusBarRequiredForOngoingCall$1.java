package com.android.systemui.statusbar.phone.ongoingcall.domain.interactor;

import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class OngoingCallInteractor$isStatusBarRequiredForOngoingCall$1 extends SuspendLambda implements Function4 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    int label;
    final /* synthetic */ OngoingCallInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OngoingCallInteractor$isStatusBarRequiredForOngoingCall$1(OngoingCallInteractor ongoingCallInteractor, Continuation continuation) {
        super(4, continuation);
        this.this$0 = ongoingCallInteractor;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        OngoingCallInteractor$isStatusBarRequiredForOngoingCall$1 ongoingCallInteractor$isStatusBarRequiredForOngoingCall$1 = new OngoingCallInteractor$isStatusBarRequiredForOngoingCall$1(this.this$0, (Continuation) obj4);
        ongoingCallInteractor$isStatusBarRequiredForOngoingCall$1.L$0 = (OngoingCallModel) obj;
        ongoingCallInteractor$isStatusBarRequiredForOngoingCall$1.Z$0 = zBooleanValue;
        ongoingCallInteractor$isStatusBarRequiredForOngoingCall$1.Z$1 = zBooleanValue2;
        return ongoingCallInteractor$isStatusBarRequiredForOngoingCall$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OngoingCallModel ongoingCallModel = (OngoingCallModel) this.L$0;
        boolean z = this.Z$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.getClass();
        return Boolean.valueOf((!(ongoingCallModel instanceof OngoingCallModel.InCall) || ((OngoingCallModel.InCall) ongoingCallModel).isAppVisible || z) ? false : true);
    }
}
