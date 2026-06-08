package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.ui.node.TraversableNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextContextMenuModifierKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((Function1) obj).invoke((TextContextMenuBuilderScope) obj2);
                return Unit.INSTANCE;
            default:
                TextContextMenuModifierKt$$ExternalSyntheticLambda0 textContextMenuModifierKt$$ExternalSyntheticLambda0 = (TextContextMenuModifierKt$$ExternalSyntheticLambda0) obj2;
                TraversableNode traversableNode = (TraversableNode) obj;
                if (!(traversableNode instanceof AddTextContextMenuDataComponentsNode)) {
                    throw new IllegalStateException("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                }
                textContextMenuModifierKt$$ExternalSyntheticLambda0.invoke(((AddTextContextMenuDataComponentsNode) traversableNode).builder);
                return Boolean.TRUE;
        }
    }
}
