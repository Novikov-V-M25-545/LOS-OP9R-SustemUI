package com.android.systemui.qs.ui.composable;

import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QuickSettingsShade$systemGestureExclusionInShade$1$1 implements Function1 {
    public /* synthetic */ Density $density;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fMo58toPx0680j_4 = this.$density.mo58toPx0680j_4(QuickSettingsShade$Dimensions.Padding);
        float fMo551getSizeYbymL2g = (2 * fMo58toPx0680j_4) + ((int) (r8.mo551getSizeYbymL2g() >> 32));
        return RectKt.m395Recttz77jQw((((long) Float.floatToRawIntBits(-fMo58toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits((int) (((LayoutCoordinates) obj).mo551getSizeYbymL2g() & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(fMo551getSizeYbymL2g) << 32));
    }
}
