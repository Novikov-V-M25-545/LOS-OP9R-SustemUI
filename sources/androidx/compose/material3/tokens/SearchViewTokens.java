package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SearchViewTokens {
    public static final ColorSchemeKeyTokens DividerColor;
    public static final ShapeKeyTokens FullScreenContainerShape;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Error;
        float f = ElevationTokens.Level0;
        DividerColor = ColorSchemeKeyTokens.Outline;
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerExtraLarge;
        Dp.m739constructorimpl((float) 56.0d);
        FullScreenContainerShape = ShapeKeyTokens.CornerNone;
        Dp.m739constructorimpl((float) 72.0d);
        TypographyKeyTokens typographyKeyTokens = TypographyKeyTokens.BodyMedium;
    }
}
