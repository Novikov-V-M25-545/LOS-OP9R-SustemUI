package androidx.compose.foundation.text;

import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyboardActionRunner {
    public FocusManager focusManager;
    public KeyboardActions keyboardActions;
    public DelegatingSoftwareKeyboardController keyboardController;

    /* JADX WARN: Removed duplicated region for block: B:47:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x005c  */
    /* JADX INFO: renamed from: runAction-KlQnJC8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m191runActionKlQnJC8(int r8) {
        /*
            r7 = this;
            r0 = 5
            r1 = 6
            r2 = 2
            r3 = 1
            r4 = 0
            r5 = 7
            if (r8 != r5) goto L13
            androidx.compose.foundation.text.KeyboardActions r6 = r7.keyboardActions
            if (r6 == 0) goto Ld
            goto Le
        Ld:
            r6 = r4
        Le:
            r6.getClass()
        L11:
            r6 = r4
            goto L56
        L13:
            if (r8 != r2) goto L1f
            androidx.compose.foundation.text.KeyboardActions r6 = r7.keyboardActions
            if (r6 == 0) goto L1a
            goto L1b
        L1a:
            r6 = r4
        L1b:
            r6.getClass()
            goto L11
        L1f:
            if (r8 != r1) goto L2b
            androidx.compose.foundation.text.KeyboardActions r6 = r7.keyboardActions
            if (r6 == 0) goto L26
            goto L27
        L26:
            r6 = r4
        L27:
            r6.getClass()
            goto L11
        L2b:
            if (r8 != r0) goto L37
            androidx.compose.foundation.text.KeyboardActions r6 = r7.keyboardActions
            if (r6 == 0) goto L32
            goto L33
        L32:
            r6 = r4
        L33:
            r6.getClass()
            goto L11
        L37:
            r6 = 3
            if (r8 != r6) goto L43
            androidx.compose.foundation.text.KeyboardActions r6 = r7.keyboardActions
            if (r6 == 0) goto L3f
            goto L40
        L3f:
            r6 = r4
        L40:
            kotlin.jvm.functions.Function1 r6 = r6.onSearch
            goto L56
        L43:
            r6 = 4
            if (r8 != r6) goto L50
            androidx.compose.foundation.text.KeyboardActions r6 = r7.keyboardActions
            if (r6 == 0) goto L4b
            goto L4c
        L4b:
            r6 = r4
        L4c:
            r6.getClass()
            goto L11
        L50:
            if (r8 != r3) goto L53
            goto L55
        L53:
            if (r8 != 0) goto L82
        L55:
            goto L11
        L56:
            if (r6 == 0) goto L5c
            r6.invoke(r7)
            return r3
        L5c:
            if (r8 != r1) goto L69
            androidx.compose.ui.focus.FocusManager r7 = r7.focusManager
            if (r7 == 0) goto L63
            r4 = r7
        L63:
            androidx.compose.ui.focus.FocusOwnerImpl r4 = (androidx.compose.ui.focus.FocusOwnerImpl) r4
            r4.m361moveFocus3ESFkO8(r3)
            return r3
        L69:
            if (r8 != r0) goto L76
            androidx.compose.ui.focus.FocusManager r7 = r7.focusManager
            if (r7 == 0) goto L70
            r4 = r7
        L70:
            androidx.compose.ui.focus.FocusOwnerImpl r4 = (androidx.compose.ui.focus.FocusOwnerImpl) r4
            r4.m361moveFocus3ESFkO8(r2)
            return r3
        L76:
            if (r8 != r5) goto L80
            androidx.compose.ui.platform.DelegatingSoftwareKeyboardController r7 = r7.keyboardController
            if (r7 == 0) goto L80
            r7.hide()
            return r3
        L80:
            r7 = 0
            return r7
        L82:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "invalid ImeAction"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.KeyboardActionRunner.m191runActionKlQnJC8(int):boolean");
    }
}
