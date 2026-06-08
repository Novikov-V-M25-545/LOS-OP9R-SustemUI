package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutAnimateItemElement extends ModifierNodeElement {
    public SpringSpec fadeInSpec;
    public FiniteAnimationSpec fadeOutSpec;
    public FiniteAnimationSpec placementSpec;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        SpringSpec springSpec = this.fadeInSpec;
        FiniteAnimationSpec finiteAnimationSpec = this.placementSpec;
        FiniteAnimationSpec finiteAnimationSpec2 = this.fadeOutSpec;
        LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNode = new LazyLayoutAnimationSpecsNode();
        lazyLayoutAnimationSpecsNode.fadeInSpec = springSpec;
        lazyLayoutAnimationSpecsNode.placementSpec = finiteAnimationSpec;
        lazyLayoutAnimationSpecsNode.fadeOutSpec = finiteAnimationSpec2;
        return lazyLayoutAnimationSpecsNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutAnimateItemElement)) {
            return false;
        }
        LazyLayoutAnimateItemElement lazyLayoutAnimateItemElement = (LazyLayoutAnimateItemElement) obj;
        return Intrinsics.areEqual(this.fadeInSpec, lazyLayoutAnimateItemElement.fadeInSpec) && Intrinsics.areEqual(this.placementSpec, lazyLayoutAnimateItemElement.placementSpec) && Intrinsics.areEqual(this.fadeOutSpec, lazyLayoutAnimateItemElement.fadeOutSpec);
    }

    public final int hashCode() {
        SpringSpec springSpec = this.fadeInSpec;
        int iHashCode = (springSpec == null ? 0 : springSpec.hashCode()) * 31;
        FiniteAnimationSpec finiteAnimationSpec = this.placementSpec;
        int iHashCode2 = (iHashCode + (finiteAnimationSpec == null ? 0 : finiteAnimationSpec.hashCode())) * 31;
        FiniteAnimationSpec finiteAnimationSpec2 = this.fadeOutSpec;
        return iHashCode2 + (finiteAnimationSpec2 != null ? finiteAnimationSpec2.hashCode() : 0);
    }

    public final String toString() {
        return "LazyLayoutAnimateItemElement(fadeInSpec=" + this.fadeInSpec + ", placementSpec=" + this.placementSpec + ", fadeOutSpec=" + this.fadeOutSpec + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNode = (LazyLayoutAnimationSpecsNode) node;
        lazyLayoutAnimationSpecsNode.fadeInSpec = this.fadeInSpec;
        lazyLayoutAnimationSpecsNode.placementSpec = this.placementSpec;
        lazyLayoutAnimationSpecsNode.fadeOutSpec = this.fadeOutSpec;
    }
}
