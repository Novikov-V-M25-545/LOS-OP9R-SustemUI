package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaselineButtonTokens {
    public static final float LeadingSpace;
    public static final float TrailingSpace;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Error;
        float f = ElevationTokens.Level0;
        Dp.m739constructorimpl((float) 40.0d);
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerExtraLarge;
        Dp.m739constructorimpl((float) 8.0d);
        Dp.m739constructorimpl((float) 20.0d);
        float f2 = (float) 24.0d;
        LeadingSpace = Dp.m739constructorimpl(f2);
        TrailingSpace = Dp.m739constructorimpl(f2);
    }
}
