package androidx.compose.material3;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheetKt$ModalBottomSheetContent$7$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ CoroutineScope f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SheetState sheetState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        if (((Boolean) sheetState.anchoredDraggableState.confirmValueChange.invoke(SheetValue.PartiallyExpanded)).booleanValue()) {
            BuildersKt.launch$default(coroutineScope, null, null, new ModalBottomSheetKt$ModalBottomSheetContent$7$2$2$1$1$3$1(sheetState, null), 3);
        }
        return Boolean.TRUE;
    }
}
