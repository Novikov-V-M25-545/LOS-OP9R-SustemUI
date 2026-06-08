package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldSelectionManagerKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ ResolvedTextDirection f$1;
    public /* synthetic */ TextFieldSelectionManager f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        ResolvedTextDirection resolvedTextDirection = this.f$1;
        TextFieldSelectionManager textFieldSelectionManager = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        TextFieldSelectionManagerKt.TextFieldSelectionHandle(z, resolvedTextDirection, textFieldSelectionManager, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
