package com.android.systemui.kairos.internal;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransactionStore {
    public ArrayList storage;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Key {
        public int index;

        public final boolean equals(Object obj) {
            return (obj instanceof Key) && this.index == ((Key) obj).index;
        }

        public final int hashCode() {
            return Integer.hashCode(this.index);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.index, "Key(index=", ")");
        }
    }

    /* JADX INFO: renamed from: get-66F5WcU, reason: not valid java name */
    public final Object m2298get66F5WcU(int i) {
        ArrayList arrayList = this.storage;
        if (i >= 0 && i < arrayList.size()) {
            return arrayList.get(i);
        }
        throw new IllegalStateException(("no value for " + ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(i, "Key(index=", ")") + " in this transaction").toString());
    }
}
