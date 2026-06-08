package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CoreTextFieldKt$previewKeyEventToDeselectOnBack$1 implements Function1 {
    public /* synthetic */ TextFieldSelectionManager $manager;
    public /* synthetic */ LegacyTextFieldState $state;

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r3) {
        /*
            r2 = this;
            androidx.compose.ui.input.key.KeyEvent r3 = (androidx.compose.ui.input.key.KeyEvent) r3
            android.view.KeyEvent r3 = r3.nativeKeyEvent
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r2.$state
            androidx.compose.foundation.text.HandleState r0 = r0.getHandleState()
            androidx.compose.foundation.text.HandleState r1 = androidx.compose.foundation.text.HandleState.Selection
            if (r0 != r1) goto L23
            int r0 = r3.getKeyCode()
            r1 = 4
            if (r0 != r1) goto L23
            int r3 = androidx.compose.ui.input.key.KeyEvent_androidKt.m525getTypeZmokQxo(r3)
            r0 = 1
            if (r3 != r0) goto L23
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r2 = r2.$manager
            r3 = 0
            r2.m236deselect_kEHs6E$foundation(r3)
            goto L24
        L23:
            r0 = 0
        L24:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.CoreTextFieldKt$previewKeyEventToDeselectOnBack$1.invoke(java.lang.Object):java.lang.Object");
    }
}
