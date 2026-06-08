package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableOrderedScatterSet;
import androidx.compose.ui.layout.SubcomposeSlotReusePolicy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutItemReusePolicy implements SubcomposeSlotReusePolicy {
    public MutableObjectIntMap countPerType;
    public LazyLayoutItemContentFactory factory;

    @Override // androidx.compose.ui.layout.SubcomposeSlotReusePolicy
    public final boolean areCompatible(Object obj, Object obj2) {
        LazyLayoutItemContentFactory lazyLayoutItemContentFactory = this.factory;
        return Intrinsics.areEqual(lazyLayoutItemContentFactory.getContentType(obj), lazyLayoutItemContentFactory.getContentType(obj2));
    }

    @Override // androidx.compose.ui.layout.SubcomposeSlotReusePolicy
    public final void getSlotsToRetain(SubcomposeSlotReusePolicy.SlotIdsSet slotIdsSet) {
        MutableObjectIntMap mutableObjectIntMap = this.countPerType;
        mutableObjectIntMap.clear();
        MutableOrderedScatterSet mutableOrderedScatterSet = slotIdsSet.set;
        Object[] objArr = mutableOrderedScatterSet.elements;
        long[] jArr = mutableOrderedScatterSet.nodes;
        int i = mutableOrderedScatterSet.tail;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object contentType = this.factory.getContentType(obj);
            int iFindKeyIndex = mutableObjectIntMap.findKeyIndex(contentType);
            int i3 = iFindKeyIndex >= 0 ? mutableObjectIntMap.values[iFindKeyIndex] : 0;
            if (i3 == 7) {
                slotIdsSet.remove(obj);
            } else {
                mutableObjectIntMap.set(i3 + 1, contentType);
            }
            i = i2;
        }
    }
}
