package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ButtonSmallTokens {
    public static final float ContainerHeight = Dp.m739constructorimpl((float) 40.0d);
    public static final ShapeKeyTokens ContainerShapeRound = ShapeKeyTokens.CornerFull;
    public static final float IconLabelSpace;
    public static final float LeadingSpace;
    public static final ShapeKeyTokens SelectedContainerShapeSquare = null;
    public static final float TrailingSpace;

    static {
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerMedium;
        IconLabelSpace = Dp.m739constructorimpl((float) 8.0d);
        Dp.m739constructorimpl((float) 20.0d);
        float f = (float) 16.0d;
        LeadingSpace = Dp.m739constructorimpl(f);
        Dp.m739constructorimpl((float) 1.0d);
        TrailingSpace = Dp.m739constructorimpl(f);
    }
}
