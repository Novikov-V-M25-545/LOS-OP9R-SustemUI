package com.android.systemui.communal.ui.viewmodel;

import androidx.compose.foundation.gestures.DraggableAnchorsConfig;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import kotlin.Unit;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResizeableItemFrameViewModel$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ResizeableItemFrameViewModel.GridLayoutInfo f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ResizeableItemFrameViewModel.GridLayoutInfo gridLayoutInfo = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        int i3 = this.f$3;
        DraggableAnchorsConfig draggableAnchorsConfig = (DraggableAnchorsConfig) obj;
        int i4 = gridLayoutInfo.resizeMultiple;
        if (i4 <= 0) {
            throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i4, "Step must be positive, was: ", "."));
        }
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i, i2, i4);
        if (i <= progressionLastElement) {
            while (true) {
                draggableAnchorsConfig.at(Integer.valueOf(i - i3), Integer.signum(r4) * ((int) ((gridLayoutInfo.heightPerSpanPx + gridLayoutInfo.verticalItemSpacingPx) * Math.abs(r4))));
                if (i == progressionLastElement) {
                    break;
                }
                i += i4;
            }
        }
        return Unit.INSTANCE;
    }
}
