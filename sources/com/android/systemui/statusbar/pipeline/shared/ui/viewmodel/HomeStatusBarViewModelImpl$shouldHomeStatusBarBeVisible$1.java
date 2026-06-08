package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function6;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class HomeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1 extends SuspendLambda implements Function6 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    /* synthetic */ boolean Z$1;
    /* synthetic */ boolean Z$2;
    /* synthetic */ boolean Z$3;
    int label;

    public HomeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1(Continuation continuation) {
        super(6, continuation);
    }

    @Override // kotlin.jvm.functions.Function6
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
        HomeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1 homeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1 = new HomeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1((Continuation) obj6);
        homeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1.Z$0 = zBooleanValue;
        homeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1.Z$1 = zBooleanValue2;
        homeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1.L$0 = (PinnedStatus) obj3;
        homeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1.Z$2 = zBooleanValue3;
        homeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1.Z$3 = zBooleanValue4;
        return homeStatusBarViewModelImpl$shouldHomeStatusBarBeVisible$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        boolean z2 = this.Z$1;
        boolean z3 = this.Z$2;
        boolean z4 = this.Z$3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boolean.valueOf((!z || z2 || z3 || z4) ? false : true);
    }
}
