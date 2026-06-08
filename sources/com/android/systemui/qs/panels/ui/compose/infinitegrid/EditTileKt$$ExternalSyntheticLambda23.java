package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import androidx.compose.ui.geometry.Offset;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda23 implements Function0 {
    public /* synthetic */ EditTileListState f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ ScrollState f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EditTileListState editTileListState = this.f$0;
        int i = this.f$1;
        ScrollState scrollState = this.f$2;
        int i2 = this.f$3;
        long j = ((Offset) editTileListState.draggedPosition$delegate.getValue()).packedValue;
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            return null;
        }
        int iRoundToInt = MathKt.roundToInt(Float.intBitsToFloat((int) (j & 4294967295L)));
        if (iRoundToInt < i + 100) {
            return 0;
        }
        if (iRoundToInt > (scrollState.viewportSize$delegate.getIntValue() - i2) - 100) {
            return Integer.valueOf(scrollState._maxValueState.getIntValue());
        }
        return null;
    }
}
