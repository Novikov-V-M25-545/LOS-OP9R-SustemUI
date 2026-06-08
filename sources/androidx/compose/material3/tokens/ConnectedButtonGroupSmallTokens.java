package androidx.compose.material3.tokens;

import androidx.compose.foundation.shape.DpCornerSize;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ConnectedButtonGroupSmallTokens {
    public static final float BetweenSpace = Dp.m739constructorimpl((float) 2.0d);
    public static final DpCornerSize InnerCornerCornerSize;
    public static final DpCornerSize PressedInnerCornerCornerSize;

    static {
        Dp.m739constructorimpl((float) 40.0d);
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerExtraLarge;
        InnerCornerCornerSize = ShapeTokens.CornerValueSmall;
        PressedInnerCornerCornerSize = ShapeTokens.CornerValueExtraSmall;
    }
}
