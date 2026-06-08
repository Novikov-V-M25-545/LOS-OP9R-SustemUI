package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.shared.domain.model.StatusBarDisableFlagsVisibilityModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class HomeStatusBarViewModelImpl$shouldShowOperatorNameView$1 extends SuspendLambda implements Function5 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    int label;

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        HomeStatusBarViewModelImpl$shouldShowOperatorNameView$1 homeStatusBarViewModelImpl$shouldShowOperatorNameView$1 = new HomeStatusBarViewModelImpl$shouldShowOperatorNameView$1(5, (Continuation) obj5);
        homeStatusBarViewModelImpl$shouldShowOperatorNameView$1.Z$0 = zBooleanValue;
        homeStatusBarViewModelImpl$shouldShowOperatorNameView$1.Z$1 = zBooleanValue2;
        homeStatusBarViewModelImpl$shouldShowOperatorNameView$1.L$0 = (StatusBarDisableFlagsVisibilityModel) obj3;
        homeStatusBarViewModelImpl$shouldShowOperatorNameView$1.Z$2 = zBooleanValue3;
        return homeStatusBarViewModelImpl$shouldShowOperatorNameView$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        StatusBarDisableFlagsVisibilityModel statusBarDisableFlagsVisibilityModel = (StatusBarDisableFlagsVisibilityModel) this.L$0;
        boolean z3 = this.Z$2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf(z && !z2 && statusBarDisableFlagsVisibilityModel.isSystemInfoAllowed && z3);
    }
}
