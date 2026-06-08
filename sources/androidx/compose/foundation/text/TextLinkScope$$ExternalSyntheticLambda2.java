package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextLinkScope$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ TextLinkScope f$0;
    public /* synthetic */ Object[] f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextLinkScope textLinkScope = this.f$0;
        Object[] objArr = this.f$1;
        Function1 function1 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).intValue();
        textLinkScope.StyleAnnotation(objArr, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
