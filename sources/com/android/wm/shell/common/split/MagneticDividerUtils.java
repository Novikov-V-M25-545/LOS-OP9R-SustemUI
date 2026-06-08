package com.android.wm.shell.common.split;

import androidx.compose.ui.unit.Dp;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spring.SpringParametersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MagneticDividerUtils {
    public static final float DEFAULT_MAGNETIC_ATTACH_THRESHOLD = Dp.m739constructorimpl(56);
    public static final float MINIMUM_SPACE_BETWEEN_SNAP_ZONES = Dp.m739constructorimpl(4);
    public static final long MagneticSpring = SpringParametersKt.SpringParameters(850.0f, 0.95f);
    public static final SemanticKey SNAP_POSITION_KEY = new SemanticKey(new Object(), "snapPosition");

    /* JADX INFO: renamed from: getDEFAULT_MAGNETIC_ATTACH_THRESHOLD-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m2611getDEFAULT_MAGNETIC_ATTACH_THRESHOLDD9Ej5fM$annotations() {
    }
}
