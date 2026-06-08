package com.android.systemui.bouncer.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AuthMethodBouncerViewModel$onActivated$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthMethodBouncerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthMethodBouncerViewModel$onActivated$1(AuthMethodBouncerViewModel authMethodBouncerViewModel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = authMethodBouncerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        AuthMethodBouncerViewModel.onActivated$suspendImpl(this.this$0, this);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
