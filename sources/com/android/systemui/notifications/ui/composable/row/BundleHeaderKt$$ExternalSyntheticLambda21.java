package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderKt$$ExternalSyntheticLambda21 implements Function1 {
    public /* synthetic */ float f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContentDrawScope contentDrawScope = (ContentDrawScope) obj;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        DrawScope.m492drawCircleVaOC9Bg$default(contentDrawScope, Color.Black, (Size.m401getMinDimensionimpl(layoutNodeDrawScope.canvasDrawScope.mo504getSizeNHjbRc()) / 2.0f) + this.f$0, layoutNodeDrawScope.canvasDrawScope.mo503getCenterF1C5BW0(), 0.0f, null, 0, 56);
        layoutNodeDrawScope.drawContent();
        return Unit.INSTANCE;
    }
}
