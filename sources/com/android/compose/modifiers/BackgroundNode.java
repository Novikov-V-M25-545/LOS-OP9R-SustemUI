package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BackgroundNode extends Modifier.Node implements DrawModifierNode, ObserverModifierNode {
    public Function0 alpha;
    public Function0 color;
    public LayoutDirection lastLayoutDirection;
    public Outline lastOutline;
    public Shape lastShape;
    public long lastSize;
    public Shape shape;
    public Outline tmpOutline;

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        Outline outline;
        if (this.shape == RectangleShapeKt.RectangleShape) {
            DrawScope.m498drawRectnJ9OG0$default(contentDrawScope, ((Color) this.color.invoke()).value, 0L, 0L, ((Number) this.alpha.invoke()).floatValue(), null, 0, 118);
        } else {
            LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
            CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
            if (Size.m399equalsimpl0(canvasDrawScope.mo504getSizeNHjbRc(), this.lastSize) && layoutNodeDrawScope.getLayoutDirection() == this.lastLayoutDirection && Intrinsics.areEqual(this.lastShape, this.shape)) {
                outline = this.lastOutline;
                outline.getClass();
            } else {
                BackgroundNode$$ExternalSyntheticLambda0 backgroundNode$$ExternalSyntheticLambda0 = new BackgroundNode$$ExternalSyntheticLambda0();
                backgroundNode$$ExternalSyntheticLambda0.f$0 = this;
                backgroundNode$$ExternalSyntheticLambda0.f$1 = layoutNodeDrawScope;
                VarHandle.storeStoreFence();
                ObserverModifierNodeKt.observeReads(this, backgroundNode$$ExternalSyntheticLambda0);
                outline = this.tmpOutline;
                this.tmpOutline = null;
            }
            Outline outline2 = outline;
            this.lastOutline = outline2;
            this.lastSize = canvasDrawScope.mo504getSizeNHjbRc();
            this.lastLayoutDirection = layoutNodeDrawScope.getLayoutDirection();
            this.lastShape = this.shape;
            outline2.getClass();
            OutlineKt.m457drawOutlinewDX37Ww$default(contentDrawScope, outline2, ((Color) this.color.invoke()).value, ((Number) this.alpha.invoke()).floatValue(), 56);
        }
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        this.lastSize = 9205357640488583168L;
        this.lastLayoutDirection = null;
        this.lastOutline = null;
        this.lastShape = null;
        DrawModifierNodeKt.invalidateDraw(this);
    }
}
