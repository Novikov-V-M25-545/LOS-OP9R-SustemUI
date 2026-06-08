package com.android.systemui.util.leak;

import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TrackedCollections_Factory implements Provider {
    public static TrackedCollections newInstance() {
        TrackedCollections trackedCollections = new TrackedCollections();
        WeakIdentityHashMap weakIdentityHashMap = new WeakIdentityHashMap();
        weakIdentityHashMap.mMap = new HashMap();
        weakIdentityHashMap.mRefQueue = new ReferenceQueue();
        VarHandle.storeStoreFence();
        trackedCollections.mCollections = weakIdentityHashMap;
        VarHandle.storeStoreFence();
        return trackedCollections;
    }
}
