package androidx.compose.foundation.text;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.text.AnnotatedString;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ AnnotatedString f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AnnotatedString annotatedString;
        TextLinkScope textLinkScope = this.f$0;
        AnnotatedString annotatedString2 = this.f$1;
        if (textLinkScope != null) {
            SnapshotStateList snapshotStateList = textLinkScope.annotators;
            if (snapshotStateList.isEmpty()) {
                annotatedString = textLinkScope.text;
            } else {
                AnnotatedString annotatedString3 = textLinkScope.text;
                TextAnnotatorScope textAnnotatorScope = new TextAnnotatorScope();
                textAnnotatorScope.initialText = annotatedString3;
                textAnnotatorScope.styledText = annotatedString3;
                VarHandle.storeStoreFence();
                int size = snapshotStateList.size();
                for (int i = 0; i < size; i++) {
                    ((Function1) snapshotStateList.get(i)).invoke(textAnnotatorScope);
                }
                annotatedString = textAnnotatorScope.styledText;
            }
            textLinkScope.text = annotatedString;
            if (annotatedString != null) {
                return annotatedString;
            }
        }
        return annotatedString2;
    }
}
