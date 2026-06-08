package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.text.AnnotatedString;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnnotatedStringResolveInlineContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AnnotatedString f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AnnotatedString annotatedString = this.f$0;
        List list = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        AnnotatedStringResolveInlineContentKt.InlineChildren(annotatedString, list, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
