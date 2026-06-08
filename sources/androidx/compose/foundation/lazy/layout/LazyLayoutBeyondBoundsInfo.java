package androidx.compose.foundation.lazy.layout;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.collection.MutableVector;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutBeyondBoundsInfo {
    public final MutableVector beyondBoundsItems = new MutableVector(0, new Interval[16]);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Interval {
        public int end;
        public int start;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Interval)) {
                return false;
            }
            Interval interval = (Interval) obj;
            return this.start == interval.start && this.end == interval.end;
        }

        public final int hashCode() {
            return Integer.hashCode(this.end) + (Integer.hashCode(this.start) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Interval(start=");
            sb.append(this.start);
            sb.append(", end=");
            return IntIntPair$$ExternalSyntheticOutline0.m(sb, this.end, ')');
        }
    }

    public final Interval addInterval(int i, int i2) {
        Interval interval = new Interval();
        interval.start = i;
        interval.end = i2;
        if (i < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("negative start index");
        }
        if (i2 < i) {
            InlineClassHelperKt.throwIllegalArgumentException("end index greater than start");
        }
        VarHandle.storeStoreFence();
        this.beyondBoundsItems.add(interval);
        return interval;
    }
}
