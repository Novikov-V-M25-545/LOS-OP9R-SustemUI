package com.android.systemui.kairos.internal.util;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Bag {
    public MutableObjectIntMap intMap;

    public final void addAllKeysTo(MutableScatterSet mutableScatterSet) {
        MutableObjectIntMap mutableObjectIntMap = this.intMap;
        Object[] objArr = mutableObjectIntMap.keys;
        long[] jArr = mutableObjectIntMap.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        mutableScatterSet.add(objArr[(i << 3) + i3]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final String toString() {
        return this.intMap.toString();
    }
}
