package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ButtonMediumTokens {
    public static final float ContainerHeight = Dp.m739constructorimpl((float) 56.0d);
    public static final ShapeKeyTokens ContainerShapeSquare = null;
    public static final float LeadingSpace;
    public static final ShapeKeyTokens PressedContainerShape = null;
    public static final float TrailingSpace;

    static {
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerLarge;
        Dp.m739constructorimpl((float) 8.0d);
        float f = (float) 24.0d;
        Dp.m739constructorimpl(f);
        LeadingSpace = Dp.m739constructorimpl(f);
        Dp.m739constructorimpl((float) 1.0d);
        ShapeKeyTokens shapeKeyTokens2 = ShapeKeyTokens.CornerMedium;
        TrailingSpace = Dp.m739constructorimpl(f);
    }
}
