package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SearchBarTokens {
    public static final ColorSchemeKeyTokens ContainerColor;
    public static final float ContainerHeight;
    public static final ShapeKeyTokens ContainerShape;
    public static final ColorSchemeKeyTokens InputTextColor;
    public static final ColorSchemeKeyTokens LeadingIconColor;
    public static final ColorSchemeKeyTokens SupportingTextColor;
    public static final ColorSchemeKeyTokens TrailingIconColor;

    static {
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerFull;
        Dp.m739constructorimpl((float) 30.0d);
        ContainerColor = ColorSchemeKeyTokens.SurfaceContainerHigh;
        float f = ElevationTokens.Level0;
        ContainerHeight = Dp.m739constructorimpl((float) 56.0d);
        ContainerShape = shapeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.OnSurfaceVariant;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurface;
        InputTextColor = colorSchemeKeyTokens2;
        TypographyKeyTokens typographyKeyTokens = TypographyKeyTokens.BodyMedium;
        LeadingIconColor = colorSchemeKeyTokens2;
        SupportingTextColor = colorSchemeKeyTokens;
        TrailingIconColor = colorSchemeKeyTokens;
    }
}
