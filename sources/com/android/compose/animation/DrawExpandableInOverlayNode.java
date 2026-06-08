package com.android.compose.animation;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.GraphicsLayerKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import com.android.systemui.animation.TransitionAnimator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DrawExpandableInOverlayNode extends Modifier.Node implements DrawModifierNode {
    public int[] composeViewLocationOnScreen;
    public GraphicsLayer contentGraphicsLayer;
    public ExpandableControllerImpl controller;

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        TransitionAnimator.State state = (TransitionAnimator.State) this.controller.animatorState$delegate.getValue();
        if (state != null) {
            if (!state.visible) {
                state = null;
            }
            TransitionAnimator.State state2 = state;
            if (state2 == null) {
                return;
            }
            float f = state2.top;
            int[] iArr = this.composeViewLocationOnScreen;
            float f2 = f - iArr[1];
            float f3 = state2.left - iArr[0];
            CanvasDrawScope canvasDrawScope = ((LayoutNodeDrawScope) contentDrawScope).canvasDrawScope;
            canvasDrawScope.drawContext.transform.translate(f3, f2);
            try {
                long j = ((Color) this.controller.color.invoke()).value;
                BorderStroke borderStroke = this.controller.borderStroke;
                float width = state2.getWidth();
                ExpandableKt.m823drawBackgroundHilfTbk(contentDrawScope, state2, j, borderStroke, (((long) Float.floatToRawIntBits(state2.getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32));
                long jM392getSizeNHjbRc = ((Rect) this.controller.boundsInComposeViewRoot$delegate.getValue()).m392getSizeNHjbRc();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jM392getSizeNHjbRc >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM392getSizeNHjbRc & 4294967295L));
                float fMin = Math.min(state2.getWidth() / fIntBitsToFloat, state2.getHeight() / fIntBitsToFloat2);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(state2.getHeight() / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(state2.getWidth() / 2.0f) << 32);
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = ((LayoutNodeDrawScope) contentDrawScope).canvasDrawScope.drawContext;
                long jM485getSizeNHjbRc = canvasDrawScope$drawContext$1.m485getSizeNHjbRc();
                canvasDrawScope$drawContext$1.getCanvas().save();
                try {
                    canvasDrawScope$drawContext$1.transform.m490scale0AR0LA0(fMin, fMin, jFloatToRawIntBits);
                    float width2 = (state2.getWidth() - fIntBitsToFloat) / 2.0f;
                    float height = (state2.getHeight() - fIntBitsToFloat2) / 2.0f;
                    ((LayoutNodeDrawScope) contentDrawScope).canvasDrawScope.drawContext.transform.translate(width2, height);
                    try {
                        GraphicsLayerKt.drawLayer(contentDrawScope, this.contentGraphicsLayer);
                    } finally {
                        ((LayoutNodeDrawScope) contentDrawScope).canvasDrawScope.drawContext.transform.translate(-width2, -height);
                    }
                } finally {
                    canvasDrawScope$drawContext$1.getCanvas().restore();
                    canvasDrawScope$drawContext$1.m486setSizeuvyYCjk(jM485getSizeNHjbRc);
                }
            } finally {
                canvasDrawScope.drawContext.transform.translate(-f3, -f2);
            }
        }
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.controller.currentNodeInOverlay = this;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        if (Intrinsics.areEqual(this.controller.currentNodeInOverlay, this)) {
            this.controller.currentNodeInOverlay = null;
        }
    }
}
