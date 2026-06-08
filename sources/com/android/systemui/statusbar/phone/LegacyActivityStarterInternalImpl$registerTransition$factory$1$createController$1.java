package com.android.systemui.statusbar.phone;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class LegacyActivityStarterInternalImpl$registerTransition$factory$1$createController$1 extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LegacyActivityStarterInternalImpl$registerTransition$factory$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyActivityStarterInternalImpl$registerTransition$factory$1$createController$1(LegacyActivityStarterInternalImpl$registerTransition$factory$1 legacyActivityStarterInternalImpl$registerTransition$factory$1, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = legacyActivityStarterInternalImpl$registerTransition$factory$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return this.this$0.createController(false, this);
    }
}
