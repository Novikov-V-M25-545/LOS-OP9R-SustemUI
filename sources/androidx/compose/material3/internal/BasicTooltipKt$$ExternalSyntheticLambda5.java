package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ TooltipState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        TooltipState tooltipState = this.f$2;
        BasicTooltipKt$$ExternalSyntheticLambda6 basicTooltipKt$$ExternalSyntheticLambda6 = new BasicTooltipKt$$ExternalSyntheticLambda6();
        basicTooltipKt$$ExternalSyntheticLambda6.f$0 = coroutineScope;
        basicTooltipKt$$ExternalSyntheticLambda6.f$1 = tooltipState;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onLongClick((SemanticsConfiguration) obj, str, basicTooltipKt$$ExternalSyntheticLambda6);
        return Unit.INSTANCE;
    }
}
