package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextAnnotatedStringNode$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ TextAnnotatedStringNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextAnnotatedStringNode textAnnotatedStringNode = this.f$0;
        textAnnotatedStringNode.textSubstitution = null;
        SemanticsModifierNodeKt.invalidateSemantics(textAnnotatedStringNode);
        LayoutModifierNodeKt.invalidateMeasurement(textAnnotatedStringNode);
        DrawModifierNodeKt.invalidateDraw(textAnnotatedStringNode);
        return Boolean.TRUE;
    }
}
