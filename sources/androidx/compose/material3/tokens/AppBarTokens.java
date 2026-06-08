package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AppBarTokens {
    public static final ColorSchemeKeyTokens ContainerColor;
    public static final ColorSchemeKeyTokens LeadingIconColor;
    public static final ColorSchemeKeyTokens OnScrollContainerColor;
    public static final ColorSchemeKeyTokens SubtitleColor;
    public static final ColorSchemeKeyTokens TitleColor;
    public static final ColorSchemeKeyTokens TrailingIconColor;

    static {
        Dp.m739constructorimpl((float) 32.0d);
        ContainerColor = ColorSchemeKeyTokens.Surface;
        float f = ElevationTokens.Level0;
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerExtraLarge;
        Dp.m739constructorimpl((float) 0.0d);
        Dp.m739constructorimpl((float) 24.0d);
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurface;
        LeadingIconColor = colorSchemeKeyTokens;
        float f2 = (float) 4.0d;
        Dp.m739constructorimpl(f2);
        OnScrollContainerColor = ColorSchemeKeyTokens.SurfaceContainer;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurfaceVariant;
        SubtitleColor = colorSchemeKeyTokens2;
        TitleColor = colorSchemeKeyTokens;
        TrailingIconColor = colorSchemeKeyTokens2;
        Dp.m739constructorimpl(f2);
    }
}
