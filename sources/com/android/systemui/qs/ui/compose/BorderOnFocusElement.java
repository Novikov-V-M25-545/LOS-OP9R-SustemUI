package com.android.systemui.qs.ui.compose;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BorderOnFocusElement extends ModifierNodeElement {
    public long color;
    public CornerSize cornerSize;
    public float padding;
    public float strokeWidth;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        long j = this.color;
        CornerSize cornerSize = this.cornerSize;
        float f = this.strokeWidth;
        float f2 = this.padding;
        BorderOnFocusNode borderOnFocusNode = new BorderOnFocusNode();
        borderOnFocusNode.color = j;
        borderOnFocusNode.cornerSize = cornerSize;
        borderOnFocusNode.strokeWidth = f;
        borderOnFocusNode.padding = f2;
        borderOnFocusNode.focused$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
        VarHandle.storeStoreFence();
        return borderOnFocusNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderOnFocusElement)) {
            return false;
        }
        BorderOnFocusElement borderOnFocusElement = (BorderOnFocusElement) obj;
        long j = this.color;
        long j2 = borderOnFocusElement.color;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && Intrinsics.areEqual(this.cornerSize, borderOnFocusElement.cornerSize) && Dp.m740equalsimpl0(this.strokeWidth, borderOnFocusElement.strokeWidth) && Dp.m740equalsimpl0(this.padding, borderOnFocusElement.padding);
    }

    public final int hashCode() {
        long j = this.color;
        int i = Color.$r8$clinit;
        int iHashCode = (this.cornerSize.hashCode() + (Long.hashCode(j) * 31)) * 31;
        float f = this.strokeWidth;
        float f2 = Dp.Hairline;
        return Float.hashCode(this.padding) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(iHashCode, f, 31);
    }

    public final String toString() {
        return "BorderOnFocusElement(color=" + Color.m442toStringimpl(this.color) + ", cornerSize=" + this.cornerSize + ", strokeWidth=" + Dp.m741toStringimpl(this.strokeWidth) + ", padding=" + Dp.m741toStringimpl(this.padding) + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        BorderOnFocusNode borderOnFocusNode = (BorderOnFocusNode) node;
        borderOnFocusNode.color = this.color;
        borderOnFocusNode.cornerSize = this.cornerSize;
        borderOnFocusNode.strokeWidth = this.strokeWidth;
        borderOnFocusNode.padding = this.padding;
    }
}
