package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TooltipKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ PopupPositionProvider f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ TooltipState f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PopupPositionProvider popupPositionProvider = this.f$0;
        Function3 function3 = this.f$1;
        TooltipState tooltipState = this.f$2;
        Modifier modifier = this.f$3;
        Function0 function0 = this.f$4;
        boolean z = this.f$6;
        Function2 function2 = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).getClass();
        TooltipKt.TooltipBox(popupPositionProvider, function3, tooltipState, modifier, function0, z, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
