package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SliderPercentageElement extends ModifierNodeElement {
    public Function0 percentage;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Function0 function0 = this.percentage;
        SliderPercentageNode sliderPercentageNode = new SliderPercentageNode();
        sliderPercentageNode.percentage = function0;
        return sliderPercentageNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SliderPercentageElement) && Intrinsics.areEqual(this.percentage, ((SliderPercentageElement) obj).percentage);
    }

    public final int hashCode() {
        return this.percentage.hashCode();
    }

    public final String toString() {
        return "SliderPercentageElement(percentage=" + this.percentage + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((SliderPercentageNode) node).percentage = this.percentage;
    }
}
