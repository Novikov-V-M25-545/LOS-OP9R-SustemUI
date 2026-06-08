package androidx.compose.ui.text.input;

import androidx.compose.runtime.saveable.SaveableHolder;
import androidx.compose.ui.text.SaversKt;
import androidx.compose.ui.text.TextRange;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldValue$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SaveableHolder saveableHolder = (SaveableHolder) obj;
        TextFieldValue textFieldValue = (TextFieldValue) obj2;
        return CollectionsKt__CollectionsKt.arrayListOf(SaversKt.save(textFieldValue.annotatedString, SaversKt.AnnotatedStringSaver, saveableHolder), SaversKt.save(TextRange.m672boximpl(textFieldValue.selection), SaversKt.TextRangeSaver, saveableHolder));
    }
}
