package com.android.settingslib.media;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SuggestedDeviceConnectionManager$awaitConnectToDevice$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SuggestedDeviceConnectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedDeviceConnectionManager$awaitConnectToDevice$1(SuggestedDeviceConnectionManager suggestedDeviceConnectionManager, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.this$0 = suggestedDeviceConnectionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
        return SuggestedDeviceConnectionManager.access$awaitConnectToDevice(this.this$0, null, null, this);
    }
}
