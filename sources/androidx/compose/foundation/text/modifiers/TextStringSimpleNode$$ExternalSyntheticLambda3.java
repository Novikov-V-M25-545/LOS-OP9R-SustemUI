package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextStringSimpleNode$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ TextStringSimpleNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextStringSimpleNode textStringSimpleNode = this.f$0;
        textStringSimpleNode.textSubstitution = null;
        SemanticsModifierNodeKt.invalidateSemantics(textStringSimpleNode);
        LayoutModifierNodeKt.invalidateMeasurement(textStringSimpleNode);
        DrawModifierNodeKt.invalidateDraw(textStringSimpleNode);
        return Boolean.TRUE;
    }
}
