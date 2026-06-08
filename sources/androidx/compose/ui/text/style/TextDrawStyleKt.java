package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TextDrawStyleKt {
    /* JADX INFO: renamed from: modulate-DxMtmZc, reason: not valid java name */
    public static final long m715modulateDxMtmZc(float f, long j) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : ColorKt.Color(Color.m441getRedimpl(j), Color.m440getGreenimpl(j), Color.m438getBlueimpl(j), Color.m437getAlphaimpl(j) * f, Color.m439getColorSpaceimpl(j));
    }
}
