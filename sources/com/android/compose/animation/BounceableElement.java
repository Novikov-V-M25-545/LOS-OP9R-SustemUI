package com.android.compose.animation;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BounceableElement extends ModifierNodeElement {
    public boolean bounceEnd;
    public BounceableTileViewModel bounceable;
    public BounceableTileViewModel nextBounceable;
    public Orientation orientation;
    public BounceableTileViewModel previousBounceable;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        BounceableTileViewModel bounceableTileViewModel = this.bounceable;
        BounceableTileViewModel bounceableTileViewModel2 = this.previousBounceable;
        BounceableTileViewModel bounceableTileViewModel3 = this.nextBounceable;
        Orientation orientation = this.orientation;
        boolean z = this.bounceEnd;
        BounceableNode bounceableNode = new BounceableNode();
        bounceableNode.bounceable = bounceableTileViewModel;
        bounceableNode.previousBounceable = bounceableTileViewModel2;
        bounceableNode.nextBounceable = bounceableTileViewModel3;
        bounceableNode.orientation = orientation;
        bounceableNode.bounceEnd = z;
        return bounceableNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BounceableElement)) {
            return false;
        }
        BounceableElement bounceableElement = (BounceableElement) obj;
        return Intrinsics.areEqual(this.bounceable, bounceableElement.bounceable) && Intrinsics.areEqual(this.previousBounceable, bounceableElement.previousBounceable) && Intrinsics.areEqual(this.nextBounceable, bounceableElement.nextBounceable) && this.orientation == bounceableElement.orientation && this.bounceEnd == bounceableElement.bounceEnd;
    }

    public final int hashCode() {
        int iHashCode = this.bounceable.hashCode() * 31;
        BounceableTileViewModel bounceableTileViewModel = this.previousBounceable;
        int iHashCode2 = (iHashCode + (bounceableTileViewModel == null ? 0 : bounceableTileViewModel.hashCode())) * 31;
        BounceableTileViewModel bounceableTileViewModel2 = this.nextBounceable;
        int iHashCode3 = bounceableTileViewModel2 != null ? bounceableTileViewModel2.hashCode() : 0;
        return Boolean.hashCode(this.bounceEnd) + ((this.orientation.hashCode() + ((iHashCode2 + iHashCode3) * 31)) * 31);
    }

    public final String toString() {
        BounceableTileViewModel bounceableTileViewModel = this.bounceable;
        BounceableTileViewModel bounceableTileViewModel2 = this.previousBounceable;
        BounceableTileViewModel bounceableTileViewModel3 = this.nextBounceable;
        Orientation orientation = this.orientation;
        boolean z = this.bounceEnd;
        StringBuilder sb = new StringBuilder("BounceableElement(bounceable=");
        sb.append(bounceableTileViewModel);
        sb.append(", previousBounceable=");
        sb.append(bounceableTileViewModel2);
        sb.append(", nextBounceable=");
        sb.append(bounceableTileViewModel3);
        sb.append(", orientation=");
        sb.append(orientation);
        sb.append(", bounceEnd=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z, ")");
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        BounceableNode bounceableNode = (BounceableNode) node;
        bounceableNode.bounceable = this.bounceable;
        bounceableNode.previousBounceable = this.previousBounceable;
        bounceableNode.nextBounceable = this.nextBounceable;
        bounceableNode.orientation = this.orientation;
        bounceableNode.bounceEnd = this.bounceEnd;
    }
}
