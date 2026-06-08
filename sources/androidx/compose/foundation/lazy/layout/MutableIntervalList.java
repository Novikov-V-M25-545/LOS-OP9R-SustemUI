package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent;
import androidx.compose.runtime.collection.MutableVector;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MutableIntervalList {
    public final MutableVector intervals = new MutableVector(0, new IntervalList$Interval[16]);
    public IntervalList$Interval lastInterval;
    public int size;

    public final void addInterval(int i, LazyLayoutIntervalContent.Interval interval) {
        if (i < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        int i2 = this.size;
        IntervalList$Interval intervalList$Interval = new IntervalList$Interval();
        intervalList$Interval.startIndex = i2;
        intervalList$Interval.size = i;
        intervalList$Interval.value = interval;
        if (i2 < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("startIndex should be >= 0");
        }
        if (i <= 0) {
            InlineClassHelperKt.throwIllegalArgumentException("size should be > 0");
        }
        VarHandle.storeStoreFence();
        this.size += i;
        this.intervals.add(intervalList$Interval);
    }

    public final IntervalList$Interval get(int i) {
        if (i < 0 || i >= this.size) {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "Index ", ", size ");
            sbM.append(this.size);
            InlineClassHelperKt.throwIndexOutOfBoundsException(sbM.toString());
        }
        IntervalList$Interval intervalList$Interval = this.lastInterval;
        if (intervalList$Interval != null) {
            int i2 = intervalList$Interval.startIndex;
            if (i < intervalList$Interval.size + i2 && i2 <= i) {
                return intervalList$Interval;
            }
        }
        MutableVector mutableVector = this.intervals;
        IntervalList$Interval intervalList$Interval2 = (IntervalList$Interval) mutableVector.content[IntervalListKt.access$binarySearch(i, mutableVector)];
        this.lastInterval = intervalList$Interval2;
        return intervalList$Interval2;
    }
}
