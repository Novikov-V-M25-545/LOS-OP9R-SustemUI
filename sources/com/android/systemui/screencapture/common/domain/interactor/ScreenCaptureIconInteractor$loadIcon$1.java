package com.android.systemui.screencapture.common.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureIconInteractor$loadIcon$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenCaptureIconInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureIconInteractor$loadIcon$1(ScreenCaptureIconInteractor screenCaptureIconInteractor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = screenCaptureIconInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        Object objM2540loadIcongIAlus = this.this$0.m2540loadIcongIAlus(null, this);
        return objM2540loadIcongIAlus == CoroutineSingletons.COROUTINE_SUSPENDED ? objM2540loadIcongIAlus : Result.m2648boximpl(objM2540loadIcongIAlus);
    }
}
