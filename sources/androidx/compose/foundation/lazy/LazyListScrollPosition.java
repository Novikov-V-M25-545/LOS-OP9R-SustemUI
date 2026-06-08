package androidx.compose.foundation.lazy;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyListScrollPosition {
    public boolean hadFirstNotEmptyLayout;
    public ParcelableSnapshotMutableIntState index$delegate;
    public Object lastKnownFirstItemKey;
    public LazyLayoutNearestRangeState nearestRangeState;
    public ParcelableSnapshotMutableIntState scrollOffset$delegate;

    public final void update(int i, int i2) {
        if (i < 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("Index should be non-negative (" + i + ')');
        }
        this.index$delegate.setIntValue(i);
        this.nearestRangeState.update(i);
        this.scrollOffset$delegate.setIntValue(i2);
    }
}
