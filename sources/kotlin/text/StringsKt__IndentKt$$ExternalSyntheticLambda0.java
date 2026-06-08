package kotlin.text;

import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StringsKt__IndentKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        String str2 = (String) obj;
        return StringsKt.isBlank(str2) ? str2.length() < str.length() ? str : str2 : TextUndoManager$$ExternalSyntheticOutline0.m(str, str2);
    }
}
