package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ AnnotatedString f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ TextStyle f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ Map f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        AnnotatedString annotatedString = this.f$0;
        Modifier modifier = this.f$1;
        TextStyle textStyle = this.f$2;
        Function1 function1 = this.f$3;
        int i = this.f$4;
        boolean z = this.f$5;
        int i2 = this.f$6;
        int i3 = this.f$7;
        Map map = this.f$8;
        int i4 = this.f$11;
        int i5 = this.f$12;
        ((Integer) obj2).getClass();
        BasicTextKt.m185BasicTextCL7eQgs(annotatedString, modifier, textStyle, function1, i, z, i2, i3, map, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5));
        return Unit.INSTANCE;
    }
}
