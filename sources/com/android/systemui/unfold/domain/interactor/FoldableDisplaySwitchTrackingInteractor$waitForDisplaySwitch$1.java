package com.android.systemui.unfold.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FoldableDisplaySwitchTrackingInteractor$waitForDisplaySwitch$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FoldableDisplaySwitchTrackingInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldableDisplaySwitchTrackingInteractor$waitForDisplaySwitch$1(FoldableDisplaySwitchTrackingInteractor foldableDisplaySwitchTrackingInteractor, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = foldableDisplaySwitchTrackingInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return FoldableDisplaySwitchTrackingInteractor.access$waitForDisplaySwitch(this.this$0, null, this);
    }
}
