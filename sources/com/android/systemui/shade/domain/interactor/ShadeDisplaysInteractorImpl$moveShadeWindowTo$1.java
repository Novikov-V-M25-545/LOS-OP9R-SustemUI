package com.android.systemui.shade.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ShadeDisplaysInteractorImpl$moveShadeWindowTo$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShadeDisplaysInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeDisplaysInteractorImpl$moveShadeWindowTo$1(ShadeDisplaysInteractorImpl shadeDisplaysInteractorImpl, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = shadeDisplaysInteractorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return ShadeDisplaysInteractorImpl.access$moveShadeWindowTo(this.this$0, 0, this);
    }
}
