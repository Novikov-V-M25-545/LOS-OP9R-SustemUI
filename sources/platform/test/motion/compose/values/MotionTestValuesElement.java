package platform.test.motion.compose.values;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MotionTestValuesElement extends ModifierNodeElement {
    public Function1 values;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Function1 function1 = this.values;
        MotionTestValuesNode motionTestValuesNode = new MotionTestValuesNode();
        motionTestValuesNode.values = function1;
        return motionTestValuesNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MotionTestValuesElement) && Intrinsics.areEqual(this.values, ((MotionTestValuesElement) obj).values);
    }

    public final int hashCode() {
        return this.values.hashCode();
    }

    public final String toString() {
        return "MotionTestValuesElement(values=" + this.values + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        MotionTestValuesNode motionTestValuesNode = (MotionTestValuesNode) node;
        Function1 function1 = this.values;
        if (motionTestValuesNode.values != function1) {
            motionTestValuesNode.values = function1;
            MotionTestValuesProviderNode motionTestValuesProviderNode = motionTestValuesNode.delegateProvideNode;
            if (motionTestValuesProviderNode != null) {
                motionTestValuesProviderNode.values = function1;
            }
            if (motionTestValuesProviderNode != null) {
                SemanticsModifierNodeKt.invalidateSemantics(motionTestValuesProviderNode);
            }
        }
    }
}
