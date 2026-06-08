package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ButtonLargeTokens {
    public static final float ContainerHeight = Dp.m739constructorimpl((float) 96.0d);
    public static final ShapeKeyTokens ContainerShapeSquare = null;
    public static final float LeadingSpace;
    public static final ShapeKeyTokens PressedContainerShape = null;
    public static final float TrailingSpace;

    static {
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerExtraLarge;
        Dp.m739constructorimpl((float) 12.0d);
        Dp.m739constructorimpl((float) 32.0d);
        float f = (float) 48.0d;
        LeadingSpace = Dp.m739constructorimpl(f);
        Dp.m739constructorimpl((float) 2.0d);
        ShapeKeyTokens shapeKeyTokens2 = ShapeKeyTokens.CornerLarge;
        TrailingSpace = Dp.m739constructorimpl(f);
    }
}
