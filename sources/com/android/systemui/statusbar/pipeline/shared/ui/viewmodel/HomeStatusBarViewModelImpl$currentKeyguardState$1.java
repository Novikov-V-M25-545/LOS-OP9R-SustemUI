package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.table.TableLogBufferImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class HomeStatusBarViewModelImpl$currentKeyguardState$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HomeStatusBarViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeStatusBarViewModelImpl$currentKeyguardState$1(HomeStatusBarViewModelImpl homeStatusBarViewModelImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = homeStatusBarViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        HomeStatusBarViewModelImpl$currentKeyguardState$1 homeStatusBarViewModelImpl$currentKeyguardState$1 = new HomeStatusBarViewModelImpl$currentKeyguardState$1(this.this$0, continuation);
        homeStatusBarViewModelImpl$currentKeyguardState$1.L$0 = obj;
        return homeStatusBarViewModelImpl$currentKeyguardState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        HomeStatusBarViewModelImpl$currentKeyguardState$1 homeStatusBarViewModelImpl$currentKeyguardState$1 = (HomeStatusBarViewModelImpl$currentKeyguardState$1) create((KeyguardState) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        homeStatusBarViewModelImpl$currentKeyguardState$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        KeyguardState keyguardState = (KeyguardState) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((TableLogBufferImpl) this.this$0.tableLogger).logChange("", "keyguardState", keyguardState.name(), false);
        return Unit.INSTANCE;
    }
}
