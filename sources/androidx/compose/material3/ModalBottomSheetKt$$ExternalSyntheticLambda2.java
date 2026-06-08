package androidx.compose.material3;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheetKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ ModalBottomSheetKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                SheetState sheetState = this.f$0;
                CoroutineScope coroutineScope = this.f$1;
                Function0 function0 = (Function0) this.f$2;
                if (((Boolean) sheetState.anchoredDraggableState.confirmValueChange.invoke(SheetValue.Hidden)).booleanValue()) {
                    StandaloneCoroutine standaloneCoroutineLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$1(sheetState, null), 3);
                    ModalBottomSheetKt$$ExternalSyntheticLambda6 modalBottomSheetKt$$ExternalSyntheticLambda6 = new ModalBottomSheetKt$$ExternalSyntheticLambda6(0);
                    modalBottomSheetKt$$ExternalSyntheticLambda6.f$0 = sheetState;
                    modalBottomSheetKt$$ExternalSyntheticLambda6.f$1 = function0;
                    VarHandle.storeStoreFence();
                    standaloneCoroutineLaunch$default.invokeOnCompletion(modalBottomSheetKt$$ExternalSyntheticLambda6);
                }
                return unit;
            case 1:
                SheetState sheetState2 = this.f$0;
                Function0 function02 = (Function0) this.f$2;
                CoroutineScope coroutineScope2 = this.f$1;
                int iOrdinal = ((SheetValue) sheetState2.anchoredDraggableState.currentValue$delegate.getValue()).ordinal();
                if (iOrdinal == 1) {
                    function02.invoke();
                } else if (iOrdinal != 2) {
                    BuildersKt.launch$default(coroutineScope2, null, null, new ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$2(sheetState2, null), 3);
                } else {
                    BuildersKt.launch$default(coroutineScope2, null, null, new ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1(sheetState2, null), 3);
                }
                return unit;
            default:
                SheetState sheetState3 = this.f$0;
                CoroutineScope coroutineScope3 = this.f$1;
                SheetState sheetState4 = (SheetState) this.f$2;
                if (((Boolean) sheetState3.anchoredDraggableState.confirmValueChange.invoke(SheetValue.Expanded)).booleanValue()) {
                    BuildersKt.launch$default(coroutineScope3, null, null, new ModalBottomSheetKt$ModalBottomSheetContent$7$2$2$1$1$2$1(sheetState4, null), 3);
                }
                return Boolean.TRUE;
        }
    }
}
