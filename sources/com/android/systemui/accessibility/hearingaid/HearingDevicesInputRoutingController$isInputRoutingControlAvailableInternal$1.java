package com.android.systemui.accessibility.hearingaid;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class HearingDevicesInputRoutingController$isInputRoutingControlAvailableInternal$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HearingDevicesInputRoutingController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HearingDevicesInputRoutingController$isInputRoutingControlAvailableInternal$1(HearingDevicesInputRoutingController hearingDevicesInputRoutingController, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = hearingDevicesInputRoutingController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return HearingDevicesInputRoutingController.access$isInputRoutingControlAvailableInternal(this.this$0, this);
    }
}
