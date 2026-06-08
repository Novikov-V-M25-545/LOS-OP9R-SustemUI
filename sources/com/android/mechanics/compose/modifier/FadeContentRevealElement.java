package com.android.mechanics.compose.modifier;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FadeContentRevealElement extends ModifierNodeElement {
    public float deltaY;
    public String label;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        float f = this.deltaY;
        FadeContentRevealNode fadeContentRevealNode = new FadeContentRevealNode();
        fadeContentRevealNode.deltaY = f;
        fadeContentRevealNode.lookAheadHeight$delegate = new ParcelableSnapshotMutableFloatState(Float.NaN);
        fadeContentRevealNode.layoutOffsetY$delegate = new ParcelableSnapshotMutableFloatState(Float.NaN);
        VarHandle.storeStoreFence();
        return fadeContentRevealNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FadeContentRevealElement)) {
            return false;
        }
        FadeContentRevealElement fadeContentRevealElement = (FadeContentRevealElement) obj;
        return Float.compare(this.deltaY, fadeContentRevealElement.deltaY) == 0 && Intrinsics.areEqual(this.label, fadeContentRevealElement.label);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.deltaY) * 31;
        String str = this.label;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "FadeContentRevealElement(deltaY=" + this.deltaY + ", label=" + this.label + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        float f = ((FadeContentRevealNode) node).deltaY;
        float f2 = this.deltaY;
        if (f == f2) {
            return;
        }
        throw new IllegalStateException(("Cannot update deltaY from " + f + " to " + f2).toString());
    }
}
