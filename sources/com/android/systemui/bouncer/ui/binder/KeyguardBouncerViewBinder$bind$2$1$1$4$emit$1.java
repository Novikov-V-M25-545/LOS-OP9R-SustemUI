package com.android.systemui.bouncer.ui.binder;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardBouncerViewBinder$bind$2$1$1$4$emit$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ KeyguardBouncerViewBinder$bind$2.AnonymousClass1.C00851.AnonymousClass4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardBouncerViewBinder$bind$2$1$1$4$emit$1(KeyguardBouncerViewBinder$bind$2.AnonymousClass1.C00851.AnonymousClass4 anonymousClass4, Continuation continuation) {
        super(continuation);
        this.this$0 = anonymousClass4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        this.this$0.emit((Pair) null, (Continuation) this);
        return Unit.INSTANCE;
    }
}
