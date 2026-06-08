package com.android.systemui.lifecycle;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.lifecycle.Hydrator;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class Hydrator$hydratedStateOf$3$onActivated$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Hydrator.AnonymousClass3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Hydrator$hydratedStateOf$3$onActivated$1(Hydrator.AnonymousClass3 anonymousClass3, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = anonymousClass3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        this.this$0.onActivated(this);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
