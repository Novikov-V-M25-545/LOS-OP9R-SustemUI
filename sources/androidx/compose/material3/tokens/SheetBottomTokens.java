package androidx.compose.material3.tokens;

import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SheetBottomTokens {
    public static final ColorSchemeKeyTokens DockedContainerColor = null;
    public static final ShapeKeyTokens DockedContainerShape;
    public static final ColorSchemeKeyTokens DockedDragHandleColor;
    public static final float DockedDragHandleHeight;
    public static final float DockedDragHandleWidth;
    public static final float DockedModalContainerElevation;

    static {
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.SurfaceContainerLow;
        DockedContainerShape = ShapeKeyTokens.CornerExtraLargeTop;
        DockedDragHandleColor = ColorSchemeKeyTokens.OnSurfaceVariant;
        DockedDragHandleHeight = Dp.m739constructorimpl((float) 4.0d);
        DockedDragHandleWidth = Dp.m739constructorimpl((float) 32.0d);
        DockedModalContainerElevation = ElevationTokens.Level1;
    }
}
