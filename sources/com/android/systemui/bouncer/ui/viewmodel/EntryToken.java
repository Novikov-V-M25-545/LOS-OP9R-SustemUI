package com.android.systemui.bouncer.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface EntryToken extends Comparable {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClearAll implements EntryToken {
        public final int sequenceNumber;

        public ClearAll() {
            int i = Companion.nextSequenceNumber;
            Companion.nextSequenceNumber = i + 1;
            this.sequenceNumber = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ClearAll) && this.sequenceNumber == ((ClearAll) obj).sequenceNumber;
        }

        @Override // com.android.systemui.bouncer.ui.viewmodel.EntryToken
        public final int getSequenceNumber() {
            return this.sequenceNumber;
        }

        public final int hashCode() {
            return Integer.hashCode(this.sequenceNumber);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.sequenceNumber, "ClearAll(sequenceNumber=", ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = null;
        public static int nextSequenceNumber = 1;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Digit implements EntryToken {
    }

    @Override // java.lang.Comparable
    default int compareTo(Object obj) {
        return ComparisonsKt___ComparisonsJvmKt.compareValues(Integer.valueOf(getSequenceNumber()), Integer.valueOf(((EntryToken) obj).getSequenceNumber()));
    }

    int getSequenceNumber();
}
