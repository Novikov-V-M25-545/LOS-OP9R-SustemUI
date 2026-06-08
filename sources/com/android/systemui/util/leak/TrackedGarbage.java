package com.android.systemui.util.leak;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TrackedGarbage {
    public HashSet mGarbage;
    public ReferenceQueue mRefQueue;
    public TrackedCollections mTrackedCollections;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LeakReference extends WeakReference {
        public Class clazz;
        public long createdUptimeMillis;
    }
}
