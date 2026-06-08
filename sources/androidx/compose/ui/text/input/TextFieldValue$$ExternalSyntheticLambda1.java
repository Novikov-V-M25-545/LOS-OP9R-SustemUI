package androidx.compose.ui.text.input;

import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SaversKt;
import androidx.compose.ui.text.TextRange;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldValue$$ExternalSyntheticLambda1 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        Object obj2 = list.get(0);
        SaverKt.AnonymousClass1 anonymousClass1 = SaversKt.AnnotatedStringSaver;
        Boolean bool = Boolean.FALSE;
        AnnotatedString annotatedString = (Intrinsics.areEqual(obj2, bool) || obj2 == null) ? null : (AnnotatedString) anonymousClass1.$restore.invoke(obj2);
        annotatedString.getClass();
        Object obj3 = list.get(1);
        int i = TextRange.$r8$clinit;
        TextRange textRange = (Intrinsics.areEqual(obj3, bool) || obj3 == null) ? null : (TextRange) SaversKt.TextRangeSaver.$restore.invoke(obj3);
        textRange.getClass();
        return new TextFieldValue(annotatedString, textRange.packedValue, (TextRange) null);
    }
}
