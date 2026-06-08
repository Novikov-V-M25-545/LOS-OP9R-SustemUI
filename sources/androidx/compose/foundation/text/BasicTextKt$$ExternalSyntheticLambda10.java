package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda10 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ AnnotatedString f$1;
    public /* synthetic */ FontFamilyResolverImpl f$10;
    public /* synthetic */ Function1 f$13;
    public /* synthetic */ int f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Map f$4;
    public /* synthetic */ TextStyle f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Modifier modifier = this.f$0;
        AnnotatedString annotatedString = this.f$1;
        Function1 function1 = this.f$2;
        boolean z = this.f$3;
        Map map = this.f$4;
        TextStyle textStyle = this.f$5;
        int i = this.f$6;
        boolean z2 = this.f$7;
        int i2 = this.f$8;
        int i3 = this.f$9;
        FontFamilyResolverImpl fontFamilyResolverImpl = this.f$10;
        Function1 function12 = this.f$13;
        int i4 = this.f$15;
        int i5 = this.f$16;
        ((Integer) obj2).getClass();
        BasicTextKt.m187LayoutWithLinksAndInlineContent11Od_4g(modifier, annotatedString, function1, z, map, textStyle, i, z2, i2, i3, fontFamilyResolverImpl, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5));
        return Unit.INSTANCE;
    }
}
