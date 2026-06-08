package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import androidx.compose.material3.TooltipStateImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ TooltipState f$1;
    public /* synthetic */ CoroutineScope f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        TooltipState tooltipState = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        if (function0 == null) {
            TooltipStateImpl tooltipStateImpl = (TooltipStateImpl) tooltipState;
            if (tooltipStateImpl.isVisible()) {
                BuildersKt.launch$default(coroutineScope, null, null, new BasicTooltipKt$TooltipPopup$1$1$1(tooltipStateImpl, null), 3);
            }
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
