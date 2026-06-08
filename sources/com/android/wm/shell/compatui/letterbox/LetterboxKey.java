package com.android.wm.shell.compatui.letterbox;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxKey {
    public final int displayId;
    public final int taskId;

    public LetterboxKey(int i, int i2) {
        this.displayId = i;
        this.taskId = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LetterboxKey)) {
            return false;
        }
        LetterboxKey letterboxKey = (LetterboxKey) obj;
        return this.displayId == letterboxKey.displayId && this.taskId == letterboxKey.taskId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.taskId) + (Integer.hashCode(this.displayId) * 31);
    }

    public final String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m(this.displayId, this.taskId, "LetterboxKey(displayId=", ", taskId=", ")");
    }
}
