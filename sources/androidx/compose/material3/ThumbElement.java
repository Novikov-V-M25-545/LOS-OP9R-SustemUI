package androidx.compose.material3;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ThumbElement extends ModifierNodeElement {
    public FiniteAnimationSpec animationSpec;
    public boolean checked;
    public InteractionSource interactionSource;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        InteractionSource interactionSource = this.interactionSource;
        boolean z = this.checked;
        FiniteAnimationSpec finiteAnimationSpec = this.animationSpec;
        ThumbNode thumbNode = new ThumbNode();
        thumbNode.interactionSource = interactionSource;
        thumbNode.checked = z;
        thumbNode.animationSpec = finiteAnimationSpec;
        thumbNode.initialOffset = Float.NaN;
        thumbNode.initialSize = Float.NaN;
        return thumbNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbElement)) {
            return false;
        }
        ThumbElement thumbElement = (ThumbElement) obj;
        return Intrinsics.areEqual(this.interactionSource, thumbElement.interactionSource) && this.checked == thumbElement.checked && Intrinsics.areEqual(this.animationSpec, thumbElement.animationSpec);
    }

    public final int hashCode() {
        return this.animationSpec.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(this.interactionSource.hashCode() * 31, 31, this.checked);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.interactionSource + ", checked=" + this.checked + ", animationSpec=" + this.animationSpec + ')';
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ThumbNode thumbNode = (ThumbNode) node;
        thumbNode.interactionSource = this.interactionSource;
        boolean z = thumbNode.checked;
        boolean z2 = this.checked;
        if (z != z2) {
            LayoutModifierNodeKt.invalidateMeasurement(thumbNode);
        }
        thumbNode.checked = z2;
        thumbNode.animationSpec = this.animationSpec;
        if (thumbNode.sizeAnim == null && !Float.isNaN(thumbNode.initialSize)) {
            thumbNode.sizeAnim = AnimatableKt.Animatable(thumbNode.initialSize, 0.01f);
        }
        if (thumbNode.offsetAnim != null || Float.isNaN(thumbNode.initialOffset)) {
            return;
        }
        thumbNode.offsetAnim = AnimatableKt.Animatable(thumbNode.initialOffset, 0.01f);
    }
}
