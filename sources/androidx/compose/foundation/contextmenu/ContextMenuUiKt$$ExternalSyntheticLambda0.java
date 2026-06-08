package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContextMenuUiKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ ContextMenuColors f$1;
    public /* synthetic */ Function f$2;
    public /* synthetic */ int f$4;

    public /* synthetic */ ContextMenuUiKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                ContextMenuColors contextMenuColors = this.f$1;
                Function1 function1 = (Function1) this.f$2;
                int i = this.f$4;
                ((Integer) obj2).getClass();
                ContextMenuUiKt.ContextMenuColumnBuilder(modifier, contextMenuColors, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1), i);
                break;
            default:
                ContextMenuColors contextMenuColors2 = this.f$1;
                Modifier modifier2 = this.f$0;
                Function3 function3 = (Function3) this.f$2;
                int i2 = this.f$4;
                ((Integer) obj2).getClass();
                ContextMenuUiKt.ContextMenuColumn(contextMenuColors2, modifier2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
