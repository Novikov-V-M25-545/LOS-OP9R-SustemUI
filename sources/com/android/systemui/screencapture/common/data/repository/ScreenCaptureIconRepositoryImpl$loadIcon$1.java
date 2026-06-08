package com.android.systemui.screencapture.common.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureIconRepositoryImpl$loadIcon$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenCaptureIconRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureIconRepositoryImpl$loadIcon$1(ScreenCaptureIconRepositoryImpl screenCaptureIconRepositoryImpl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = screenCaptureIconRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        Object objM2537loadIconBWLJW6A = this.this$0.m2537loadIconBWLJW6A(null, 0, false, this);
        return objM2537loadIconBWLJW6A == CoroutineSingletons.COROUTINE_SUSPENDED ? objM2537loadIconBWLJW6A : Result.m2648boximpl(objM2537loadIconBWLJW6A);
    }
}
