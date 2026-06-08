package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ PopupPositionProvider f$0;
    public /* synthetic */ TooltipState f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ CoroutineScope f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        PopupPositionProvider popupPositionProvider = this.f$0;
        TooltipState tooltipState = this.f$1;
        Function0 function0 = this.f$2;
        CoroutineScope coroutineScope = this.f$3;
        boolean z = this.f$4;
        Function2 function2 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).intValue();
        BasicTooltipKt.TooltipPopup(popupPositionProvider, tooltipState, function0, coroutineScope, z, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
