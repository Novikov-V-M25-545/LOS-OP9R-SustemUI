package androidx.compose.ui.platform;

import androidx.compose.ui.input.InputMode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AndroidComposeView$_inputModeManager$1 extends Lambda implements Function1 {
    final /* synthetic */ AndroidComposeView this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = ((InputMode) obj).value;
        boolean zRequestFocusFromTouch = true;
        if (i == 1) {
            zRequestFocusFromTouch = this.this$0.isInTouchMode();
        } else if (i != 2) {
            zRequestFocusFromTouch = false;
        } else if (this.this$0.isInTouchMode()) {
            zRequestFocusFromTouch = this.this$0.requestFocusFromTouch();
        }
        return Boolean.valueOf(zRequestFocusFromTouch);
    }
}
