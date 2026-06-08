package com.android.systemui.communal.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class WidgetTrampolineInteractor$waitForActivityStartByPolling$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WidgetTrampolineInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetTrampolineInteractor$waitForActivityStartByPolling$1(WidgetTrampolineInteractor widgetTrampolineInteractor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = widgetTrampolineInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return WidgetTrampolineInteractor.access$waitForActivityStartByPolling(this.this$0, 0L, this);
    }
}
