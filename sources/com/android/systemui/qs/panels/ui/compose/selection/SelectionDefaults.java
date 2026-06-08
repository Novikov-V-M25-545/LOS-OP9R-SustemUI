package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SelectionDefaults {
    public static final float BadgeXOffset;
    public static final float BadgeYOffset;
    public static final float SelectedBorderWidth = Dp.m739constructorimpl(2);
    public static final float BadgeSize = Dp.m739constructorimpl(24);
    public static final long BadgeIconSize = TextUnitKt.getSp(16);
    public static final float ResizingPillWidth = Dp.m739constructorimpl(8);
    public static final float ResizingPillHeight = Dp.m739constructorimpl(16);

    static {
        float f = 4;
        BadgeXOffset = Dp.m739constructorimpl(-Dp.m739constructorimpl(f));
        BadgeYOffset = Dp.m739constructorimpl(f);
    }
}
