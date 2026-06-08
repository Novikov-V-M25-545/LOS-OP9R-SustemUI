package androidx.compose.foundation.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextLinkScope f$0;

    public /* synthetic */ BasicTextKt$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zAreEqual;
        boolean zAreEqual2;
        int i = this.$r8$classId;
        TextLinkScope textLinkScope = this.f$0;
        switch (i) {
            case 0:
                if (textLinkScope != null) {
                    AnnotatedString annotatedString = textLinkScope.text;
                    TextLayoutResult textLayoutResult = (TextLayoutResult) textLinkScope.textLayoutResult$delegate.getValue();
                    zAreEqual = Intrinsics.areEqual(annotatedString, textLayoutResult != null ? textLayoutResult.layoutInput.text : null);
                } else {
                    zAreEqual = false;
                }
                return Boolean.valueOf(zAreEqual);
            default:
                if (textLinkScope != null) {
                    AnnotatedString annotatedString2 = textLinkScope.text;
                    TextLayoutResult textLayoutResult2 = (TextLayoutResult) textLinkScope.textLayoutResult$delegate.getValue();
                    zAreEqual2 = Intrinsics.areEqual(annotatedString2, textLayoutResult2 != null ? textLayoutResult2.layoutInput.text : null);
                } else {
                    zAreEqual2 = false;
                }
                return Boolean.valueOf(zAreEqual2);
        }
    }
}
