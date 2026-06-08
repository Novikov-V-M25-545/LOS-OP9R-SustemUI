package androidx.compose.animation;

import androidx.compose.animation.core.SpringSpec;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SizeAnimationModifierElement extends ModifierNodeElement {
    public BiasAlignment alignment;
    public SpringSpec animationSpec;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        SpringSpec springSpec = this.animationSpec;
        BiasAlignment biasAlignment = this.alignment;
        SizeAnimationModifierNode sizeAnimationModifierNode = new SizeAnimationModifierNode();
        sizeAnimationModifierNode.animationSpec = springSpec;
        sizeAnimationModifierNode.alignment = biasAlignment;
        sizeAnimationModifierNode.lookaheadSize = AnimationModifierKt.InvalidSize;
        sizeAnimationModifierNode.lookaheadConstraints = ConstraintsKt.Constraints$default(0, 0, 0, 0, 15);
        sizeAnimationModifierNode.animData$delegate = SnapshotStateKt.mutableStateOf$default(null);
        VarHandle.storeStoreFence();
        return sizeAnimationModifierNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeAnimationModifierElement)) {
            return false;
        }
        SizeAnimationModifierElement sizeAnimationModifierElement = (SizeAnimationModifierElement) obj;
        return Intrinsics.areEqual(this.animationSpec, sizeAnimationModifierElement.animationSpec) && Intrinsics.areEqual(this.alignment, sizeAnimationModifierElement.alignment);
    }

    public final int hashCode() {
        return (this.alignment.hashCode() + (this.animationSpec.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "SizeAnimationModifierElement(animationSpec=" + this.animationSpec + ", alignment=" + this.alignment + ", finishedListener=null)";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        SizeAnimationModifierNode sizeAnimationModifierNode = (SizeAnimationModifierNode) node;
        sizeAnimationModifierNode.animationSpec = this.animationSpec;
        sizeAnimationModifierNode.alignment = this.alignment;
    }
}
