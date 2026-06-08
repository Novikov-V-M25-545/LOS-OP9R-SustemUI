package androidx.compose.foundation.lazy.layout;

import androidx.collection.MutableObjectIntMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NearestRangeKeyIndexMap {
    public final Object[] keys;
    public final int keysStartIndex;
    public final MutableObjectIntMap map;

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d9 A[LOOP:1: B:28:0x00b9->B:34:0x00d9, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public NearestRangeKeyIndexMap(kotlin.ranges.IntRange r13, androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent r14) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap.<init>(kotlin.ranges.IntRange, androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent):void");
    }

    public final int getIndex(Object obj) {
        MutableObjectIntMap mutableObjectIntMap = this.map;
        int iFindKeyIndex = mutableObjectIntMap.findKeyIndex(obj);
        if (iFindKeyIndex >= 0) {
            return mutableObjectIntMap.values[iFindKeyIndex];
        }
        return -1;
    }

    public final Object getKey(int i) {
        int i2 = i - this.keysStartIndex;
        if (i2 < 0) {
            return null;
        }
        Object[] objArr = this.keys;
        if (i2 < objArr.length) {
            return objArr[i2];
        }
        return null;
    }
}
