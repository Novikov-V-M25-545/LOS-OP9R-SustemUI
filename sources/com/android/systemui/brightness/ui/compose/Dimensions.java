package com.android.systemui.brightness.ui.compose;

import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Dimensions {
    public static final float IconPadding;
    public static final long IconSize;
    public static final long SliderBackgroundFrameSize;
    public static final float SliderBackgroundRoundedCorner = Dp.m739constructorimpl(24);
    public static final float SliderTrackRoundedCorner = Dp.m739constructorimpl(12);
    public static final float ThumbTrackGapSize;

    static {
        float f = 6;
        SliderBackgroundFrameSize = DpKt.m742DpSizeYgX7TsA(Dp.m739constructorimpl(10), Dp.m739constructorimpl(f));
        float f2 = 28;
        IconSize = DpKt.m742DpSizeYgX7TsA(Dp.m739constructorimpl(f2), Dp.m739constructorimpl(f2));
        IconPadding = Dp.m739constructorimpl(f);
        ThumbTrackGapSize = Dp.m739constructorimpl(f);
    }
}
