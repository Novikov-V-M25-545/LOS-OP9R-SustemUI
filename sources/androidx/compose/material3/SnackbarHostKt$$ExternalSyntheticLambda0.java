package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnackbarHostKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SnackbarHostState f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function3 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        SnackbarHostKt.SnackbarHost(this.f$0, this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(391));
        return Unit.INSTANCE;
    }
}
