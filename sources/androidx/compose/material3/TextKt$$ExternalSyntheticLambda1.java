package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ TextAlign f$10;
    public /* synthetic */ long f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ TextStyle f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ long f$2;
    public /* synthetic */ int f$20;
    public /* synthetic */ long f$4;
    public /* synthetic */ FontWeight f$6;
    public /* synthetic */ long f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        Modifier modifier = this.f$1;
        long j = this.f$2;
        long j2 = this.f$4;
        FontWeight fontWeight = this.f$6;
        long j3 = this.f$8;
        TextAlign textAlign = this.f$10;
        long j4 = this.f$11;
        int i = this.f$12;
        boolean z = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        TextStyle textStyle = this.f$17;
        int i4 = this.f$18;
        int i5 = this.f$19;
        int i6 = this.f$20;
        ((Integer) obj2).getClass();
        TextKt.m310TextNvy7gAk(str, modifier, j, j2, fontWeight, j3, textAlign, j4, i, z, i2, i3, textStyle, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }
}
