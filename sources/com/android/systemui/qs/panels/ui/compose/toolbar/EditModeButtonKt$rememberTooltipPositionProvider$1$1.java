package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.foundation.layout.AndroidWindowInsets;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditModeButtonKt$rememberTooltipPositionProvider$1$1 implements PopupPositionProvider {
    public /* synthetic */ Density $density;
    public /* synthetic */ int $tooltipAnchorSpacing;
    public /* synthetic */ AndroidWindowInsets $windowInsets;

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public final long mo49calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        int i = (int) (j2 >> 32);
        int width = ((intRect.getWidth() - i) / 2) + intRect.left;
        if (width < 0) {
            width = intRect.left;
        } else if (width + i > ((int) (j >> 32))) {
            width = intRect.right - i;
        }
        int i2 = this.$windowInsets.getInsets$foundation_layout().top;
        int i3 = intRect.bottom;
        int i4 = this.$tooltipAnchorSpacing;
        int i5 = (i3 + i4) - i2;
        int i6 = (int) (j2 & 4294967295L);
        if (i5 + i6 > ((int) (j & 4294967295L))) {
            i5 = ((intRect.top - i6) - i4) - i2;
        }
        return (((long) width) << 32) | (((long) i5) & 4294967295L);
    }
}
