package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ImageKt$Image$1$1$$ExternalSyntheticLambda0;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.unit.Constraints;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonTileKt$NonClippedImage$1$1 implements MeasurePolicy {
    public static final CommonTileKt$NonClippedImage$1$1 INSTANCE = new CommonTileKt$NonClippedImage$1$1();

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        return MeasureScope.layout$default(measureScope, Constraints.m728getMinWidthimpl(j), Constraints.m727getMinHeightimpl(j), null, new ImageKt$Image$1$1$$ExternalSyntheticLambda0(), 4, null);
    }
}
