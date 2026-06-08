package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.tokens.ButtonSmallTokens;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ToggleButtonDefaults {
    public static final float MinHeight = ButtonSmallTokens.ContainerHeight;

    static {
        float f = ButtonSmallTokens.LeadingSpace;
        float f2 = ButtonSmallTokens.TrailingSpace;
        float fM739constructorimpl = Dp.m739constructorimpl(8);
        PaddingKt.m123PaddingValuesa9UjIt4(f, fM739constructorimpl, f2, fM739constructorimpl);
    }
}
