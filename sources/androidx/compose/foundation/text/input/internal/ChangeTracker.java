package androidx.compose.foundation.text.input.internal;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVector;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChangeTracker {
    public MutableVector _changes = new MutableVector(0, new Change[16]);
    public MutableVector _changesTemp = new MutableVector(0, new Change[16]);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Change {
        public int originalEnd;
        public int originalStart;
        public int preEnd;
        public int preStart;

        public Change(int i, int i2, int i3, int i4) {
            this.preStart = i;
            this.preEnd = i2;
            this.originalStart = i3;
            this.originalEnd = i4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Change)) {
                return false;
            }
            Change change = (Change) obj;
            return this.preStart == change.preStart && this.preEnd == change.preEnd && this.originalStart == change.originalStart && this.originalEnd == change.originalEnd;
        }

        public final int hashCode() {
            return Integer.hashCode(this.originalEnd) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.originalStart, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.preEnd, Integer.hashCode(this.preStart) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Change(preStart=");
            sb.append(this.preStart);
            sb.append(", preEnd=");
            sb.append(this.preEnd);
            sb.append(", originalStart=");
            sb.append(this.originalStart);
            sb.append(", originalEnd=");
            return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.originalEnd, ')');
        }
    }

    public ChangeTracker(ChangeTracker changeTracker) {
        MutableVector mutableVector;
        if (changeTracker == null || (mutableVector = changeTracker._changes) == null) {
            return;
        }
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            Change change = (Change) objArr[i2];
            this._changes.add(new Change(change.preStart, change.preEnd, change.originalStart, change.originalEnd));
        }
    }

    public final void appendNewChange(Change change, int i, int i2, int i3) {
        int i4;
        MutableVector mutableVector = this._changesTemp;
        int i5 = mutableVector.size;
        if (i5 == 0) {
            i4 = 0;
        } else {
            if (i5 == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Change change2 = (Change) mutableVector.content[i5 - 1];
            i4 = change2.preEnd - change2.originalEnd;
        }
        if (change == null) {
            int i6 = i - i4;
            change = new Change(i, i2 + i3, i6, (i2 - i) + i6);
        } else {
            if (change.preStart > i) {
                change.preStart = i;
                change.originalStart = i;
            }
            int i7 = change.preEnd;
            if (i2 > i7) {
                int i8 = i7 - change.originalEnd;
                change.preEnd = i2;
                change.originalEnd = i2 - i8;
            }
            change.preEnd += i3;
        }
        mutableVector.add(change);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChangeList(changes=[");
        MutableVector mutableVector = this._changes;
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            Change change = (Change) objArr[i2];
            sb.append("(" + change.originalStart + ',' + change.originalEnd + ")->(" + change.preStart + ',' + change.preEnd + ')');
            if (i2 < this._changes.size - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
