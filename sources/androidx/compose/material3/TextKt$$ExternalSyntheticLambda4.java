package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ AnnotatedString f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ TextAlign f$10;
    public /* synthetic */ long f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ Map f$16;
    public /* synthetic */ Function1 f$17;
    public /* synthetic */ TextStyle f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ long f$2;
    public /* synthetic */ int f$20;
    public /* synthetic */ int f$21;
    public /* synthetic */ long f$4;
    public /* synthetic */ long f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AnnotatedString annotatedString = this.f$0;
        Modifier modifier = this.f$1;
        long j = this.f$2;
        long j2 = this.f$4;
        long j3 = this.f$8;
        TextAlign textAlign = this.f$10;
        long j4 = this.f$11;
        int i = this.f$12;
        boolean z = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        Map map = this.f$16;
        Function1 function1 = this.f$17;
        TextStyle textStyle = this.f$18;
        int i4 = this.f$19;
        int i5 = this.f$20;
        int i6 = this.f$21;
        ((Integer) obj2).getClass();
        TextKt.m311TextZ58ophY(annotatedString, modifier, j, j2, j3, textAlign, j4, i, z, i2, i3, map, function1, textStyle, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }
}
