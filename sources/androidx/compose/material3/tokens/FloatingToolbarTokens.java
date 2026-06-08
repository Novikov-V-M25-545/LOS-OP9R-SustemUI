package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FloatingToolbarTokens {
    public static final float ContainerHeight;
    public static final float ContainerLeadingSpace;
    public static final ShapeKeyTokens ContainerShape;
    public static final float ContainerTrailingSpace;
    public static final ColorSchemeKeyTokens StandardContainerColor;

    static {
        Dp.m739constructorimpl((float) 4.0d);
        Dp.m739constructorimpl((float) 16.0d);
        ContainerHeight = Dp.m739constructorimpl((float) 64.0d);
        float f = (float) 8.0d;
        ContainerLeadingSpace = Dp.m739constructorimpl(f);
        ContainerShape = ShapeKeyTokens.CornerFull;
        ContainerTrailingSpace = Dp.m739constructorimpl(f);
        StandardContainerColor = ColorSchemeKeyTokens.SurfaceContainer;
    }
}
