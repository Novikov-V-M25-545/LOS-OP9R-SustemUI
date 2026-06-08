package androidx.compose.foundation.text.selection;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SelectionAdjustmentKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SelectableInfo f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SelectableInfo selectableInfo = this.f$0;
        return Integer.valueOf(selectableInfo.textLayoutResult.multiParagraph.getLineForOffset(this.f$1));
    }
}
