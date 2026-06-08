package com.android.launcher3.icons.cache;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CacheLookupFlag {
    public static final CacheLookupFlag DEFAULT_LOOKUP_FLAG = null;
    public static final CacheLookupFlag[] flagCache;
    public final int flag;

    static {
        CacheLookupFlag[] cacheLookupFlagArr = new CacheLookupFlag[16];
        for (int i = 0; i < 16; i++) {
            cacheLookupFlagArr[i] = new CacheLookupFlag(i);
        }
        flagCache = cacheLookupFlagArr;
        new CacheLookupFlag(0);
    }

    public CacheLookupFlag(int i) {
        this.flag = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CacheLookupFlag) && this.flag == ((CacheLookupFlag) obj).flag;
    }

    public final int hashCode() {
        return Integer.hashCode(this.flag);
    }

    public final String toString() {
        return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.flag, "CacheLookupFlag(flag=", ")");
    }
}
