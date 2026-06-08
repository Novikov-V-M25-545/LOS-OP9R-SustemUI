package com.android.systemui.statusbar.pipeline.shared.ui.viewmodel;

import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SystemInfoCombinedVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class HomeStatusBarViewModelImpl$systemInfoCombinedVis$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HomeStatusBarViewModelImpl$systemInfoCombinedVis$1 homeStatusBarViewModelImpl$systemInfoCombinedVis$1 = new HomeStatusBarViewModelImpl$systemInfoCombinedVis$1(3, (Continuation) obj3);
        homeStatusBarViewModelImpl$systemInfoCombinedVis$1.L$0 = (VisibilityModel) obj;
        homeStatusBarViewModelImpl$systemInfoCombinedVis$1.L$1 = (SystemEventAnimationState) obj2;
        return homeStatusBarViewModelImpl$systemInfoCombinedVis$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VisibilityModel visibilityModel = (VisibilityModel) this.L$0;
        SystemEventAnimationState systemEventAnimationState = (SystemEventAnimationState) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new SystemInfoCombinedVisibilityModel(visibilityModel, systemEventAnimationState);
    }
}
