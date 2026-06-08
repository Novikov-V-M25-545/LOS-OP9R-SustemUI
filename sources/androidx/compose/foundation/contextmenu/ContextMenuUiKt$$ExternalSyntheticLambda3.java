package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ContextMenuUiKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ ContextMenuColors f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        boolean z = this.f$1;
        ContextMenuColors contextMenuColors = this.f$2;
        Modifier modifier = this.f$3;
        Function3 function3 = this.f$4;
        Function0 function0 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        ContextMenuUiKt.ContextMenuItem(str, z, contextMenuColors, modifier, function3, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
