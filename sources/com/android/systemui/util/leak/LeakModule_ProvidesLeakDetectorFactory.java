package com.android.systemui.util.leak;

import com.android.systemui.dump.DumpManager;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.lang.ref.ReferenceQueue;
import java.util.HashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LeakModule_ProvidesLeakDetectorFactory implements Provider {
    public static LeakDetector providesLeakDetector(LeakModule leakModule, DumpManager dumpManager, TrackedCollections trackedCollections) {
        leakModule.getClass();
        TrackedGarbage trackedGarbage = new TrackedGarbage();
        trackedGarbage.mGarbage = new HashSet();
        trackedGarbage.mRefQueue = new ReferenceQueue();
        trackedGarbage.mTrackedCollections = trackedCollections;
        VarHandle.storeStoreFence();
        TrackedObjects trackedObjects = new TrackedObjects();
        new WeakHashMap();
        return new LeakDetector(trackedCollections, trackedGarbage, trackedObjects, dumpManager);
    }
}
