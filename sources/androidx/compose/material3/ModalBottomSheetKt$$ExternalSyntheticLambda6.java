package androidx.compose.material3;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheetKt$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SheetState sheetState = this.f$0;
                Function0 function0 = this.f$1;
                if (!sheetState.isVisible()) {
                    function0.invoke();
                }
                break;
            default:
                SheetState sheetState2 = this.f$0;
                Function0 function02 = this.f$1;
                if (!sheetState2.isVisible()) {
                    function02.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
