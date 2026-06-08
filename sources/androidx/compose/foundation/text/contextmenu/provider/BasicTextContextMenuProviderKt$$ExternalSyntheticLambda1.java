package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTextContextMenuProviderKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ ProvidableCompositionLocal f$1;
    public /* synthetic */ Function5 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        ProvidableCompositionLocal providableCompositionLocal = this.f$1;
        Function5 function5 = this.f$2;
        Function2 function2 = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).intValue();
        BasicTextContextMenuProviderKt.ProvideBasicTextContextMenu(modifier, providableCompositionLocal, function5, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
