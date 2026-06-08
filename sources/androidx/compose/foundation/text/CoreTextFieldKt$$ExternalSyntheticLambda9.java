package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CoreTextFieldKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                CoreTextFieldKt$CoreTextField$lambda$33$lambda$32$$inlined$onDispose$1 coreTextFieldKt$CoreTextField$lambda$33$lambda$32$$inlined$onDispose$1 = new CoreTextFieldKt$CoreTextField$lambda$33$lambda$32$$inlined$onDispose$1();
                coreTextFieldKt$CoreTextField$lambda$33$lambda$32$$inlined$onDispose$1.$manager$inlined = (TextFieldSelectionManager) obj2;
                VarHandle.storeStoreFence();
                break;
            case 1:
                ((TextFieldSelectionManager) obj2).showSelectionToolbar$foundation();
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((LegacyTextFieldState) obj2).isInTouchMode$delegate.setValue(bool);
                break;
        }
        return unit;
    }
}
