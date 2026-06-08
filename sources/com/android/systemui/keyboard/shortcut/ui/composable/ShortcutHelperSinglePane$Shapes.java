package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.RectangleShapeKt$RectangleShape$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShortcutHelperSinglePane$Shapes {
    public static final RectangleShapeKt$RectangleShape$1 singlePaneCategory;
    public static final RoundedCornerShape singlePaneFirstCategory;
    public static final RoundedCornerShape singlePaneLastCategory;
    public static final RoundedCornerShape singlePaneSingleCategory;

    static {
        float f = ShortcutHelperSinglePane$Dimensions.SinglePaneCategoryCornerRadius;
        singlePaneFirstCategory = RoundedCornerShapeKt.m183RoundedCornerShapea9UjIt4$default(f, f, 0.0f, 0.0f, 12);
        singlePaneLastCategory = RoundedCornerShapeKt.m183RoundedCornerShapea9UjIt4$default(0.0f, 0.0f, f, f, 3);
        singlePaneSingleCategory = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(f);
        singlePaneCategory = RectangleShapeKt.RectangleShape;
    }
}
