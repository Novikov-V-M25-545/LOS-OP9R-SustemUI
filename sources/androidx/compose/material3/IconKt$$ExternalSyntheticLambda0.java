package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IconKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AndroidImageBitmap f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AndroidImageBitmap androidImageBitmap = this.f$0;
        String str = this.f$1;
        Modifier modifier = this.f$2;
        long j = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).getClass();
        IconKt.m268Iconww6aTOc(androidImageBitmap, str, modifier, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
