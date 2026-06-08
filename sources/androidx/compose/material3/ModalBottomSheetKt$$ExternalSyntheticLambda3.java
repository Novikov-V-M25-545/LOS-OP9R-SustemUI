package androidx.compose.material3;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheetKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ SheetState f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CoroutineScope coroutineScope = this.f$0;
        SheetState sheetState = this.f$1;
        Function0 function0 = this.f$2;
        StandaloneCoroutine standaloneCoroutineLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1(sheetState, ((Float) obj).floatValue(), null), 3);
        ModalBottomSheetKt$$ExternalSyntheticLambda6 modalBottomSheetKt$$ExternalSyntheticLambda6 = new ModalBottomSheetKt$$ExternalSyntheticLambda6(1);
        modalBottomSheetKt$$ExternalSyntheticLambda6.f$0 = sheetState;
        modalBottomSheetKt$$ExternalSyntheticLambda6.f$1 = function0;
        VarHandle.storeStoreFence();
        standaloneCoroutineLaunch$default.invokeOnCompletion(modalBottomSheetKt$$ExternalSyntheticLambda6);
        return Unit.INSTANCE;
    }
}
