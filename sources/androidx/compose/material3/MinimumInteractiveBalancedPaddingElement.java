package androidx.compose.material3;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class MinimumInteractiveBalancedPaddingElement extends ModifierNodeElement {
    public FiniteAnimationSpec animationSpec;
    public boolean hasVisibleLeadingContent;
    public boolean hasVisibleTrailingContent;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        boolean z = this.hasVisibleLeadingContent;
        boolean z2 = this.hasVisibleTrailingContent;
        FiniteAnimationSpec finiteAnimationSpec = this.animationSpec;
        MinimumInteractiveBalancedPaddingNode minimumInteractiveBalancedPaddingNode = new MinimumInteractiveBalancedPaddingNode();
        minimumInteractiveBalancedPaddingNode.hasVisibleLeadingContent = z;
        minimumInteractiveBalancedPaddingNode.hasVisibleTrailingContent = z2;
        minimumInteractiveBalancedPaddingNode.animationSpec = finiteAnimationSpec;
        minimumInteractiveBalancedPaddingNode.paddingAnimation = AnimatableKt.Animatable((z || z2) ? 0.0f : 1.0f, 0.01f);
        return minimumInteractiveBalancedPaddingNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MinimumInteractiveBalancedPaddingElement)) {
            return false;
        }
        MinimumInteractiveBalancedPaddingElement minimumInteractiveBalancedPaddingElement = (MinimumInteractiveBalancedPaddingElement) obj;
        return this.hasVisibleLeadingContent == minimumInteractiveBalancedPaddingElement.hasVisibleLeadingContent && this.hasVisibleTrailingContent == minimumInteractiveBalancedPaddingElement.hasVisibleTrailingContent && Intrinsics.areEqual(this.animationSpec, minimumInteractiveBalancedPaddingElement.animationSpec);
    }

    public final int hashCode() {
        return this.animationSpec.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.hasVisibleLeadingContent) * 31, 31, this.hasVisibleTrailingContent);
    }

    public final String toString() {
        return "MinimumInteractiveBalancedPaddingElement(hasVisibleLeadingContent=" + this.hasVisibleLeadingContent + ", hasVisibleTrailingContent=" + this.hasVisibleTrailingContent + ", animationSpec=" + this.animationSpec + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        MinimumInteractiveBalancedPaddingNode minimumInteractiveBalancedPaddingNode = (MinimumInteractiveBalancedPaddingNode) node;
        minimumInteractiveBalancedPaddingNode.hasVisibleLeadingContent = this.hasVisibleLeadingContent;
        minimumInteractiveBalancedPaddingNode.hasVisibleTrailingContent = this.hasVisibleTrailingContent;
        minimumInteractiveBalancedPaddingNode.animationSpec = this.animationSpec;
        BuildersKt.launch$default(minimumInteractiveBalancedPaddingNode.getCoroutineScope(), null, null, new MinimumInteractiveBalancedPaddingNode$updateAnimation$1(minimumInteractiveBalancedPaddingNode, null), 3);
    }
}
