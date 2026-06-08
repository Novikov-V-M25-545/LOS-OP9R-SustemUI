package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ int f$10;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ SearchBarColors f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ WindowInsets f$8;
    public /* synthetic */ Function3 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        Function1 function1 = this.f$2;
        Modifier modifier = this.f$3;
        Shape shape = this.f$4;
        SearchBarColors searchBarColors = this.f$5;
        float f = this.f$6;
        float f2 = this.f$7;
        WindowInsets windowInsets = this.f$8;
        Function3 function3 = this.f$9;
        int i = this.f$10;
        ((Integer) obj2).getClass();
        SearchBarKt.m287SearchBarY92LkZI(function2, function1, modifier, shape, searchBarColors, f, f2, windowInsets, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
