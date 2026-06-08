package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommonContextMenuAreaKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ TextFieldSelectionManager f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldSelectionManager textFieldSelectionManager = this.f$0;
        Function2 function2 = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).intValue();
        CommonContextMenuAreaKt.CommonContextMenuArea(textFieldSelectionManager, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
