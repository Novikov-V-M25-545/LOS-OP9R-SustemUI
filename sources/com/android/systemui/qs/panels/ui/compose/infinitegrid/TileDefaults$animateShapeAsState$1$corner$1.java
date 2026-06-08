package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileDefaults$animateShapeAsState$1$corner$1 implements CornerSize {
    public /* synthetic */ State $animatedCornerRadius$delegate;

    @Override // androidx.compose.foundation.shape.CornerSize
    /* JADX INFO: renamed from: toPx-TmRCtEA */
    public final float mo179toPxTmRCtEA(long j, Density density) {
        return density.mo58toPx0680j_4(((Dp) this.$animatedCornerRadius$delegate.getValue()).value);
    }
}
