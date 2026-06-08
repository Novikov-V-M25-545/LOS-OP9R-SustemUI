package platform.test.motion.compose.values;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MotionTestValuesProviderNode extends Modifier.Node implements SemanticsModifierNode {
    public Function1 values;

    /* JADX INFO: renamed from: platform.test.motion.compose.values.MotionTestValuesProviderNode$applySemantics$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ SemanticsConfiguration $this_applySemantics;

        public final void exportAs(Object obj, MotionTestValueKey motionTestValueKey) {
            this.$this_applySemantics.set(motionTestValueKey.semanticsPropertyKey, obj);
        }
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        Function1 function1 = this.values;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_applySemantics = semanticsConfiguration;
        VarHandle.storeStoreFence();
        function1.invoke(anonymousClass1);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean getShouldClearDescendantSemantics() {
        return false;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean getShouldMergeDescendantSemantics() {
        return false;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean isImportantForBounds() {
        return true;
    }
}
