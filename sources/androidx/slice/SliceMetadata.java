package androidx.slice;

import androidx.slice.core.SliceQuery;
import androidx.slice.widget.ListContent;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliceMetadata {
    public long mExpiry;
    public long mLastUpdated;
    public ListContent mListContent;
    public Slice mSlice;
    public List mSliceActions;

    public final int getLoadingState() {
        boolean z = SliceQuery.find(this.mSlice, (String) null, "partial") != null;
        if (this.mListContent.isValid()) {
            return z ? 1 : 2;
        }
        return 0;
    }

    public final boolean isExpired() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.mExpiry;
        return (j == 0 || j == -1 || jCurrentTimeMillis <= j) ? false : true;
    }
}
