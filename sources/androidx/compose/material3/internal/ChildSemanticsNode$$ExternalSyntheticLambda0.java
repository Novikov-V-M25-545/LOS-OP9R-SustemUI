package androidx.compose.material3.internal;

import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ChildSemanticsNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SemanticsConfiguration f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsConfiguration semanticsConfiguration = this.f$0;
        ParentSemanticsNode parentSemanticsNode = (ParentSemanticsNode) ((TraversableNode) obj);
        parentSemanticsNode.semanticsConsumed = true;
        parentSemanticsNode.properties.invoke(semanticsConfiguration);
        SemanticsModifierNodeKt.invalidateSemantics(parentSemanticsNode);
        return Boolean.FALSE;
    }
}
