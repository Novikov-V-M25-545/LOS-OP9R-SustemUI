package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.TextFieldTextLayoutModifier$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.text.TextMeasurer;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class HideTextIfDoesNotFitElement extends ModifierNodeElement {
    public float endPadding;
    public float maxTextWidth;
    public float startPadding;
    public String text;
    public TextMeasurer textMeasurer;
    public TextStyle textStyle;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        String str = this.text;
        TextStyle textStyle = this.textStyle;
        TextMeasurer textMeasurer = this.textMeasurer;
        float f = this.maxTextWidth;
        float f2 = this.startPadding;
        float f3 = this.endPadding;
        HideTextIfDoesNotFitNode hideTextIfDoesNotFitNode = new HideTextIfDoesNotFitNode();
        hideTextIfDoesNotFitNode.text = str;
        hideTextIfDoesNotFitNode.textStyle = textStyle;
        hideTextIfDoesNotFitNode.textMeasurer = textMeasurer;
        hideTextIfDoesNotFitNode.maxTextWidth = f;
        hideTextIfDoesNotFitNode.startPadding = f2;
        hideTextIfDoesNotFitNode.endPadding = f3;
        return hideTextIfDoesNotFitNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HideTextIfDoesNotFitElement)) {
            return false;
        }
        HideTextIfDoesNotFitElement hideTextIfDoesNotFitElement = (HideTextIfDoesNotFitElement) obj;
        return Intrinsics.areEqual(this.text, hideTextIfDoesNotFitElement.text) && Intrinsics.areEqual(this.textStyle, hideTextIfDoesNotFitElement.textStyle) && Intrinsics.areEqual(this.textMeasurer, hideTextIfDoesNotFitElement.textMeasurer) && Dp.m740equalsimpl0(this.maxTextWidth, hideTextIfDoesNotFitElement.maxTextWidth) && Dp.m740equalsimpl0(this.startPadding, hideTextIfDoesNotFitElement.startPadding) && Dp.m740equalsimpl0(this.endPadding, hideTextIfDoesNotFitElement.endPadding);
    }

    public final int hashCode() {
        int iHashCode = (this.textMeasurer.hashCode() + TextFieldTextLayoutModifier$$ExternalSyntheticOutline0.m(this.textStyle, this.text.hashCode() * 31, 31)) * 31;
        float f = this.maxTextWidth;
        float f2 = Dp.Hairline;
        return Float.hashCode(this.endPadding) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(iHashCode, f, 31), this.startPadding, 31);
    }

    public final String toString() {
        return "HideTextIfDoesNotFitElement(text=" + this.text + ", textStyle=" + this.textStyle + ", textMeasurer=" + this.textMeasurer + ", maxTextWidth=" + Dp.m741toStringimpl(this.maxTextWidth) + ", startPadding=" + Dp.m741toStringimpl(this.startPadding) + ", endPadding=" + Dp.m741toStringimpl(this.endPadding) + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        HideTextIfDoesNotFitNode hideTextIfDoesNotFitNode = (HideTextIfDoesNotFitNode) node;
        hideTextIfDoesNotFitNode.text = this.text;
        hideTextIfDoesNotFitNode.textStyle = this.textStyle;
        hideTextIfDoesNotFitNode.textMeasurer = this.textMeasurer;
        hideTextIfDoesNotFitNode.maxTextWidth = this.maxTextWidth;
        hideTextIfDoesNotFitNode.startPadding = this.startPadding;
        hideTextIfDoesNotFitNode.endPadding = this.endPadding;
    }
}
