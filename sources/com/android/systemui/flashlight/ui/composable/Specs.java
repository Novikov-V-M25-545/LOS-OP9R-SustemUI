package com.android.systemui.flashlight.ui.composable;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Specs {
    public static final float BLUR_X;
    public static final float BLUR_Y;
    public static final BeamShape EdgeTreatment;
    public static final float THUMB_CENTER_TO_GAP_OUTSIDE;
    public static final float THUMB_WIDTH;
    public static final float TRACK_LENGTH = Dp.m739constructorimpl(140);
    public static final float MAX_TRACK_HEIGHT = Dp.m739constructorimpl(80);
    public static final float MIN_TRACK_HEIGHT = Dp.m739constructorimpl(22);
    public static final float THUMB_MIN_HEIGHT = Dp.m739constructorimpl(48);
    public static final float THUMB_MAX_HEIGHT = Dp.m739constructorimpl(120);

    static {
        float fM739constructorimpl = Dp.m739constructorimpl(4);
        THUMB_WIDTH = fM739constructorimpl;
        float f = 2;
        THUMB_CENTER_TO_GAP_OUTSIDE = Dp.m739constructorimpl(Dp.m739constructorimpl(fM739constructorimpl / f) + Dp.m739constructorimpl(f));
        BLUR_X = Dp.m739constructorimpl(20);
        BLUR_Y = Dp.m739constructorimpl(5);
        EdgeTreatment = new BeamShape();
    }
}
