package androidx.constraintlayout.core;

import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Pools$SimplePool {
    public final Object[] mPool = new Object[LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT];
    public int mPoolSize;

    public final void release(ArrayRow arrayRow) {
        int i = this.mPoolSize;
        Object[] objArr = this.mPool;
        if (i < objArr.length) {
            objArr[i] = arrayRow;
            this.mPoolSize = i + 1;
        }
    }
}
