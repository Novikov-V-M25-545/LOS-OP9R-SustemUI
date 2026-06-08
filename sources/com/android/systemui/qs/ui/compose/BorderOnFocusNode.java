package com.android.systemui.qs.ui.compose;

import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BorderOnFocusNode extends Modifier.Node implements FocusEventModifierNode, DrawModifierNode {
    public long color;
    public CornerSize cornerSize;
    public ParcelableSnapshotMutableState focused$delegate;
    public float padding;
    public float strokeWidth;

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void draw(ContentDrawScope contentDrawScope) {
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope.drawContent();
        Rect rectInflate = RectKt.m395Recttz77jQw(0L, layoutNodeDrawScope.canvasDrawScope.mo504getSizeNHjbRc()).inflate(layoutNodeDrawScope.mo58toPx0680j_4(this.padding));
        if (((Boolean) this.focused$delegate.getValue()).booleanValue()) {
            long j = this.color;
            long jM393getTopLeftF1C5BW0 = rectInflate.m393getTopLeftF1C5BW0();
            long jM392getSizeNHjbRc = rectInflate.m392getSizeNHjbRc();
            float fMo179toPxTmRCtEA = this.cornerSize.mo179toPxTmRCtEA(rectInflate.m392getSizeNHjbRc(), layoutNodeDrawScope);
            DrawScope.m500drawRoundRectuAw5IA$default(layoutNodeDrawScope, j, jM393getTopLeftF1C5BW0, jM392getSizeNHjbRc, (((long) Float.floatToRawIntBits(fMo179toPxTmRCtEA)) << 32) | (((long) Float.floatToRawIntBits(fMo179toPxTmRCtEA)) & 4294967295L), new Stroke(layoutNodeDrawScope.mo58toPx0680j_4(this.strokeWidth), 0.0f, 0, 0, null, 30), 0.0f, 224);
        }
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void onFocusEvent(FocusStateImpl focusStateImpl) {
        this.focused$delegate.setValue(Boolean.valueOf(focusStateImpl.isFocused()));
    }
}
