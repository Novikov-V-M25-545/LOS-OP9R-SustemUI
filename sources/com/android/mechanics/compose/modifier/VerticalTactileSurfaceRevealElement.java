package com.android.mechanics.compose.modifier;

import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.android.mechanics.effects.RevealOnThreshold;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class VerticalTactileSurfaceRevealElement extends ModifierNodeElement {
    public float deltaY;
    public String label;
    public RevealOnThreshold revealOnThreshold;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        float f = this.deltaY;
        VerticalTactileSurfaceRevealNode verticalTactileSurfaceRevealNode = new VerticalTactileSurfaceRevealNode();
        verticalTactileSurfaceRevealNode.deltaY = f;
        verticalTactileSurfaceRevealNode.lookAheadHeight$delegate = new ParcelableSnapshotMutableFloatState(Float.NaN);
        verticalTactileSurfaceRevealNode.layoutOffsetY$delegate = new ParcelableSnapshotMutableFloatState(Float.NaN);
        VarHandle.storeStoreFence();
        return verticalTactileSurfaceRevealNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerticalTactileSurfaceRevealElement)) {
            return false;
        }
        VerticalTactileSurfaceRevealElement verticalTactileSurfaceRevealElement = (VerticalTactileSurfaceRevealElement) obj;
        return Float.compare(this.deltaY, verticalTactileSurfaceRevealElement.deltaY) == 0 && Intrinsics.areEqual(this.revealOnThreshold, verticalTactileSurfaceRevealElement.revealOnThreshold) && Intrinsics.areEqual(this.label, verticalTactileSurfaceRevealElement.label);
    }

    public final int hashCode() {
        int iHashCode = (this.revealOnThreshold.hashCode() + (Float.hashCode(this.deltaY) * 31)) * 31;
        String str = this.label;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        float f = this.deltaY;
        RevealOnThreshold revealOnThreshold = this.revealOnThreshold;
        String str = this.label;
        StringBuilder sb = new StringBuilder("VerticalTactileSurfaceRevealElement(deltaY=");
        sb.append(f);
        sb.append(", revealOnThreshold=");
        sb.append(revealOnThreshold);
        sb.append(", label=");
        return MediaType$$ExternalSyntheticOutline0.m(sb, str, ")");
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        float f = ((VerticalTactileSurfaceRevealNode) node).deltaY;
        float f2 = this.deltaY;
        if (f == f2) {
            return;
        }
        throw new IllegalStateException(("Cannot update deltaY from " + f + " to " + f2).toString());
    }
}
