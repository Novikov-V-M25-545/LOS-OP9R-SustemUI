package com.android.systemui.util.leak;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WeakIdentityHashMap {
    public HashMap mMap;
    public ReferenceQueue mRefQueue;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CmpWeakReference extends WeakReference {
        public int mHashCode;

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            T t = get();
            return t != 0 && (obj instanceof CmpWeakReference) && ((CmpWeakReference) obj).get() == t;
        }

        public final int hashCode() {
            return this.mHashCode;
        }
    }
}
