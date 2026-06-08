package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ WindowInsets f$5;
    public /* synthetic */ TopAppBarColors f$6;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        Modifier modifier = this.f$1;
        Function2 function22 = this.f$2;
        Function3 function3 = this.f$3;
        float f = this.f$4;
        WindowInsets windowInsets = this.f$5;
        TopAppBarColors topAppBarColors = this.f$6;
        int i = this.f$8;
        ((Integer) obj2).getClass();
        AppBarKt.m245TopAppBarGHTll3U(function2, modifier, function22, function3, f, windowInsets, topAppBarColors, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
