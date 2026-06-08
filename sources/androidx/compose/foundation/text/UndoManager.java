package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.TextFieldValue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UndoManager {
    public boolean forceNextSnapshot;
    public Long lastSnapshot;
    public Entry redoStack;
    public int storedCharacters;
    public Entry undoStack;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Entry {
        public Entry next;
        public TextFieldValue value;

        public Entry(Entry entry, TextFieldValue textFieldValue) {
            this.next = entry;
            this.value = textFieldValue;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void makeSnapshot(androidx.compose.ui.text.input.TextFieldValue r5) {
        /*
            r4 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r5.annotatedString
            r1 = 0
            r4.forceNextSnapshot = r1
            androidx.compose.foundation.text.UndoManager$Entry r1 = r4.undoStack
            r2 = 0
            if (r1 == 0) goto Ld
            androidx.compose.ui.text.input.TextFieldValue r1 = r1.value
            goto Le
        Ld:
            r1 = r2
        Le:
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L15
            goto L69
        L15:
            java.lang.String r1 = r0.text
            androidx.compose.foundation.text.UndoManager$Entry r3 = r4.undoStack
            if (r3 == 0) goto L22
            androidx.compose.ui.text.input.TextFieldValue r3 = r3.value
            androidx.compose.ui.text.AnnotatedString r3 = r3.annotatedString
            java.lang.String r3 = r3.text
            goto L23
        L22:
            r3 = r2
        L23:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L30
            androidx.compose.foundation.text.UndoManager$Entry r4 = r4.undoStack
            if (r4 == 0) goto L69
            r4.value = r5
            return
        L30:
            androidx.compose.foundation.text.UndoManager$Entry r1 = r4.undoStack
            androidx.compose.foundation.text.UndoManager$Entry r3 = new androidx.compose.foundation.text.UndoManager$Entry
            r3.<init>(r1, r5)
            r4.undoStack = r3
            r4.redoStack = r2
            int r5 = r4.storedCharacters
            java.lang.String r0 = r0.text
            int r0 = r0.length()
            int r0 = r0 + r5
            r4.storedCharacters = r0
            r5 = 100000(0x186a0, float:1.4013E-40)
            if (r0 <= r5) goto L69
            androidx.compose.foundation.text.UndoManager$Entry r4 = r4.undoStack
            if (r4 == 0) goto L52
            androidx.compose.foundation.text.UndoManager$Entry r5 = r4.next
            goto L53
        L52:
            r5 = r2
        L53:
            if (r5 != 0) goto L56
            goto L69
        L56:
            if (r4 == 0) goto L5f
            androidx.compose.foundation.text.UndoManager$Entry r5 = r4.next
            if (r5 == 0) goto L5f
            androidx.compose.foundation.text.UndoManager$Entry r5 = r5.next
            goto L60
        L5f:
            r5 = r2
        L60:
            if (r5 == 0) goto L65
            androidx.compose.foundation.text.UndoManager$Entry r4 = r4.next
            goto L56
        L65:
            if (r4 == 0) goto L69
            r4.next = r2
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.UndoManager.makeSnapshot(androidx.compose.ui.text.input.TextFieldValue):void");
    }
}
