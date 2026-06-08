package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Density;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NeverDecreaseWidthElement extends ModifierNodeElement {
    public Density density;
    public Locale locale;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new NeverDecreaseWidthNode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NeverDecreaseWidthElement)) {
            return false;
        }
        NeverDecreaseWidthElement neverDecreaseWidthElement = (NeverDecreaseWidthElement) obj;
        return Intrinsics.areEqual(this.density, neverDecreaseWidthElement.density) && Intrinsics.areEqual(this.locale, neverDecreaseWidthElement.locale);
    }

    public final int hashCode() {
        int iHashCode = this.density.hashCode() * 31;
        Locale locale = this.locale;
        return iHashCode + (locale == null ? 0 : locale.hashCode());
    }

    public final String toString() {
        return "NeverDecreaseWidthElement(density=" + this.density + ", locale=" + this.locale + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((NeverDecreaseWidthNode) node).minWidth = 0;
    }
}
