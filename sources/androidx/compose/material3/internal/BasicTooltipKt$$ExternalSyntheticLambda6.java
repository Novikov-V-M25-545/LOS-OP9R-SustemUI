package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ TooltipState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BuildersKt.launch$default(this.f$0, null, null, new BasicTooltipKt$anchorSemantics$1$1$1(this.f$1, null), 3);
        return Boolean.TRUE;
    }
}
