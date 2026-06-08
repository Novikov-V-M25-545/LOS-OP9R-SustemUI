package com.android.systemui.display.ui.viewmodel;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ConnectingDisplayViewModel$handleNewPendingDisplay$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ConnectingDisplayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectingDisplayViewModel$handleNewPendingDisplay$1(ConnectingDisplayViewModel connectingDisplayViewModel, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = connectingDisplayViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return ConnectingDisplayViewModel.access$handleNewPendingDisplay(this.this$0, null, false, false, this);
    }
}
