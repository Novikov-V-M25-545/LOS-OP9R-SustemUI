package androidx.compose.foundation.text;

import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextLinkScope textLinkScope = this.f$0;
        Function1 function1 = this.f$1;
        TextLayoutResult textLayoutResult = (TextLayoutResult) obj;
        if (textLinkScope != null) {
            textLinkScope.textLayoutResult$delegate.setValue(textLayoutResult);
        }
        if (function1 != null) {
            function1.invoke(textLayoutResult);
        }
        return Unit.INSTANCE;
    }
}
