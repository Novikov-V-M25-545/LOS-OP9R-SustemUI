package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnackbarHostKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ SnackbarData f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function3 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SnackbarData snackbarData = this.f$0;
        Modifier modifier = this.f$1;
        Function3 function3 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        SnackbarHostKt.FadeInFadeOutWithScale(snackbarData, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
