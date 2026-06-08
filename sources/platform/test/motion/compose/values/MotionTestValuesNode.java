package platform.test.motion.compose.values;

import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MotionTestValuesNode extends DelegatingNode implements CompositionLocalConsumerModifierNode {
    public MotionTestValuesProviderNode delegateProvideNode;
    public Function1 values;

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        if (((Boolean) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, LocalEnableMotionTestingKt.LocalEnableMotionTestValueCollection)).booleanValue()) {
            Function1 function1 = this.values;
            MotionTestValuesProviderNode motionTestValuesProviderNode = new MotionTestValuesProviderNode();
            motionTestValuesProviderNode.values = function1;
            delegate(motionTestValuesProviderNode);
            this.delegateProvideNode = motionTestValuesProviderNode;
        }
    }
}
