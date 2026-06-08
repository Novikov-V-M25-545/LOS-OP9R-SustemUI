package com.android.systemui.communal.ui.viewmodel;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResizeableItemFrameViewModel$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ResizeableItemFrameViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iIntValue;
        int i = this.$r8$classId;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.f$0;
        switch (i) {
            case 0:
                iIntValue = ((Number) resizeableItemFrameViewModel.topDragState.settledValue$delegate.getValue()).intValue();
                break;
            default:
                iIntValue = ((Number) resizeableItemFrameViewModel.bottomDragState.settledValue$delegate.getValue()).intValue();
                break;
        }
        return Integer.valueOf(iIntValue);
    }
}
