package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iM159getViewportSizeYbymL2g;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ResizeableItemFrameViewModel resizeableItemFrameViewModel = (ResizeableItemFrameViewModel) obj;
                float floatValue = resizeableItemFrameViewModel.topDragState.offset$delegate.getFloatValue();
                Float fValueOf = Float.valueOf(floatValue);
                if ((Float.floatToRawIntBits(floatValue) & Integer.MAX_VALUE) >= 2139095040) {
                    fValueOf = null;
                }
                float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
                float floatValue2 = resizeableItemFrameViewModel.bottomDragState.offset$delegate.getFloatValue();
                Float fValueOf2 = (Float.floatToRawIntBits(floatValue2) & Integer.MAX_VALUE) < 2139095040 ? Float.valueOf(floatValue2) : null;
                return Boolean.valueOf(fFloatValue > 0.0f || (fValueOf2 != null ? fValueOf2.floatValue() : 0.0f) > 0.0f);
            case 1:
                iM159getViewportSizeYbymL2g = ((LazyGridState) obj).getLayoutInfo().slotsPerLine;
                break;
            default:
                iM159getViewportSizeYbymL2g = (int) (((LazyGridState) obj).getLayoutInfo().m159getViewportSizeYbymL2g() & 4294967295L);
                break;
        }
        return Integer.valueOf(iM159getViewportSizeYbymL2g);
    }
}
