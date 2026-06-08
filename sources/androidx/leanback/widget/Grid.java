package androidx.leanback.widget;

import androidx.recyclerview.widget.GapWorker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Grid {
    public int mFirstVisibleIndex;
    public int mLastVisibleIndex;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Location {
    }

    public abstract boolean appendVisibleItems(int i, boolean z);

    public abstract void collectAdjacentPrefetchPositions(int i, int i2, GapWorker.LayoutPrefetchRegistryImpl layoutPrefetchRegistryImpl);

    public abstract int findRowMax(int i, boolean z, int[] iArr);

    public abstract int findRowMin(int i, boolean z, int[] iArr);

    public abstract Location getLocation(int i);

    public abstract boolean prependVisibleItems(int i, boolean z);
}
