package com.android.mechanics.debug;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import com.android.mechanics.MotionValue;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DebugMotionValueNode extends Modifier.Node implements CompositionLocalConsumerModifierNode, ObserverModifierNode {
    public MotionValue motionValue;

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        onObservedReadsChanged();
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        DebugMotionValueNode$$ExternalSyntheticLambda0 debugMotionValueNode$$ExternalSyntheticLambda0 = new DebugMotionValueNode$$ExternalSyntheticLambda0();
        debugMotionValueNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, debugMotionValueNode$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
    }
}
