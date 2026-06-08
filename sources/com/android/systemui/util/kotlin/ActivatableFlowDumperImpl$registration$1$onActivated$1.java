package com.android.systemui.util.kotlin;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ActivatableFlowDumperImpl$registration$1$onActivated$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ActivatableFlowDumperImpl$registration$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivatableFlowDumperImpl$registration$1$onActivated$1(ActivatableFlowDumperImpl$registration$1 activatableFlowDumperImpl$registration$1, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = activatableFlowDumperImpl$registration$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        this.this$0.onActivated(this);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
