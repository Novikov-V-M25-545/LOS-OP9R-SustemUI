package com.android.systemui.util.leak;

import android.os.SystemClock;
import com.android.systemui.util.leak.WeakIdentityHashMap;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TrackedCollections {
    public WeakIdentityHashMap mCollections;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CollectionState {
        public int halfwayCount;
        public int lastCount;
        public long startUptime;
        public String tag;

        public static float ratePerHour(int i, int i2, long j, long j2) {
            if (j >= j2 || i < 0 || i2 < 0) {
                return Float.NaN;
            }
            return ((i2 - i) / (j2 - j)) * 60.0f * 60000.0f;
        }

        public final void dump(PrintWriter printWriter) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            String str = this.tag;
            long j = this.startUptime;
            printWriter.format("%s: %.2f (start-30min) / %.2f (30min-now) / %.2f (start-now) (growth rate in #/hour); %d (current size)", str, Float.valueOf(ratePerHour(0, this.halfwayCount, j, j + 1800000)), Float.valueOf(ratePerHour(this.halfwayCount, this.lastCount, this.startUptime + 1800000, jUptimeMillis)), Float.valueOf(ratePerHour(0, this.lastCount, this.startUptime, jUptimeMillis)), Integer.valueOf(this.lastCount));
        }
    }

    public final synchronized void dump(PrintWriter printWriter, Predicate predicate) {
        for (Map.Entry entry : this.mCollections.mMap.entrySet()) {
            Collection collection = (Collection) ((WeakReference) entry.getKey()).get();
            if (collection != null && predicate.test(collection)) {
                ((CollectionState) entry.getValue()).dump(printWriter);
                printWriter.println();
            }
        }
    }

    public final synchronized void track(Collection collection, String str) {
        try {
            WeakIdentityHashMap weakIdentityHashMap = this.mCollections;
            while (true) {
                Reference referencePoll = weakIdentityHashMap.mRefQueue.poll();
                if (referencePoll == null) {
                    break;
                } else {
                    weakIdentityHashMap.mMap.remove(referencePoll);
                }
            }
            HashMap map = weakIdentityHashMap.mMap;
            WeakIdentityHashMap.CmpWeakReference cmpWeakReference = new WeakIdentityHashMap.CmpWeakReference(collection);
            cmpWeakReference.mHashCode = System.identityHashCode(collection);
            VarHandle.storeStoreFence();
            CollectionState collectionState = (CollectionState) map.get(cmpWeakReference);
            if (collectionState == null) {
                collectionState = new CollectionState();
                collectionState.halfwayCount = -1;
                collectionState.lastCount = -1;
                collectionState.tag = str;
                collectionState.startUptime = SystemClock.uptimeMillis();
                WeakIdentityHashMap weakIdentityHashMap2 = this.mCollections;
                while (true) {
                    Reference referencePoll2 = weakIdentityHashMap2.mRefQueue.poll();
                    if (referencePoll2 == null) {
                        break;
                    } else {
                        weakIdentityHashMap2.mMap.remove(referencePoll2);
                    }
                }
                HashMap map2 = weakIdentityHashMap2.mMap;
                WeakIdentityHashMap.CmpWeakReference cmpWeakReference2 = new WeakIdentityHashMap.CmpWeakReference(collection, weakIdentityHashMap2.mRefQueue);
                cmpWeakReference2.mHashCode = System.identityHashCode(collection);
                VarHandle.storeStoreFence();
                map2.put(cmpWeakReference2, collectionState);
            }
            if (collectionState.halfwayCount == -1 && SystemClock.uptimeMillis() - collectionState.startUptime > 1800000) {
                collectionState.halfwayCount = collectionState.lastCount;
            }
            collectionState.lastCount = collection.size();
            SystemClock.uptimeMillis();
        } catch (Throwable th) {
            throw th;
        }
    }
}
