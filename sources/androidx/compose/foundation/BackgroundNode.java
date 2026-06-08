package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BackgroundNode extends Modifier.Node implements DrawModifierNode, ObserverModifierNode, SemanticsModifierNode {
    public float alpha;
    public Brush brush;
    public long color;
    public LayoutDirection lastLayoutDirection;
    public Outline lastOutline;
    public Shape lastShape;
    public long lastSize;
    public Shape shape;
    public Outline tmpOutline;

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        if (Intrinsics.areEqual(this.shape, RectangleShapeKt.RectangleShape)) {
            return;
        }
        Shape shape = this.shape;
        KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Shape;
        KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[27];
        semanticsConfiguration.set(semanticsPropertyKey, shape);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        Outline outline;
        Brush brush;
        AndroidPath androidPath;
        if (this.shape == RectangleShapeKt.RectangleShape) {
            if (!ULong.m2651equalsimpl0(this.color, Color.Unspecified)) {
                DrawScope.m498drawRectnJ9OG0$default(contentDrawScope, this.color, 0L, 0L, 0.0f, null, 0, 126);
            }
            Brush brush2 = this.brush;
            if (brush2 != null) {
                DrawScope.m497drawRectAsUm42w$default(contentDrawScope, brush2, 0L, 0L, this.alpha, null, 118);
            }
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
            if (!ULong.m2651equalsimpl0(this.color, Color.Unspecified)) {
                OutlineKt.m457drawOutlinewDX37Ww$default(contentDrawScope, outline2, this.color, 0.0f, 60);
            }
            Brush brush3 = this.brush;
            if (brush3 != null) {
                float f = this.alpha;
                boolean z = outline2 instanceof Outline.Rectangle;
                Fill fill = Fill.INSTANCE;
                if (z) {
                    Rect rect = ((Outline.Rectangle) outline2).rect;
                    float f2 = rect.left;
                    layoutNodeDrawScope.mo481drawRectAsUm42w(brush3, (4294967295L & ((long) Float.floatToRawIntBits(rect.top))) | (Float.floatToRawIntBits(f2) << 32), OutlineKt.size(rect), f, fill, 3);
                } else {
                    if (outline2 instanceof Outline.Rounded) {
                        Outline.Rounded rounded = (Outline.Rounded) outline2;
                        brush = brush3;
                        androidPath = rounded.roundRectPath;
                        if (androidPath == null) {
                            RoundRect roundRect = rounded.roundRect;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.bottomLeftCornerRadius >> 32));
                            float f3 = roundRect.left;
                            layoutNodeDrawScope.mo483drawRoundRectZuiqVtQ(brush, (((long) Float.floatToRawIntBits(roundRect.top)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32), (((long) Float.floatToRawIntBits(roundRect.getWidth())) << 32) | (((long) Float.floatToRawIntBits(roundRect.getHeight())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), f, fill);
                        }
                    } else {
                        if (!(outline2 instanceof Outline.Generic)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        brush = brush3;
                        androidPath = ((Outline.Generic) outline2).path;
                    }
                    layoutNodeDrawScope.mo479drawPathGBMwjPU(androidPath, brush, f, fill, 3);
                }
            }
        }
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean isImportantForBounds() {
        return false;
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
