package com.android.systemui.util.leak;

import android.os.Build;
import android.os.SystemClock;
import android.util.ArrayMap;
import android.util.IndentingPrintWriter;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.leak.TrackedGarbage;
import com.android.systemui.util.leak.TrackedObjects;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.Reference;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class LeakDetector implements Dumpable {
    public static final boolean ENABLED = Build.IS_DEBUGGABLE;
    public final TrackedCollections mTrackedCollections;
    public final TrackedGarbage mTrackedGarbage;

    public LeakDetector(TrackedCollections trackedCollections, TrackedGarbage trackedGarbage, TrackedObjects trackedObjects, DumpManager dumpManager) {
        this.mTrackedCollections = trackedCollections;
        this.mTrackedGarbage = trackedGarbage;
        dumpManager.registerDumpable(getClass().getSimpleName(), this);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("SYSUI LEAK DETECTOR");
        indentingPrintWriter.increaseIndent();
        if (this.mTrackedCollections == null || this.mTrackedGarbage == null) {
            indentingPrintWriter.println("disabled");
        } else {
            indentingPrintWriter.println("TrackedCollections:");
            indentingPrintWriter.increaseIndent();
            final int i = 0;
            this.mTrackedCollections.dump(indentingPrintWriter, new Predicate() { // from class: com.android.systemui.util.leak.LeakDetector$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    Collection collection = (Collection) obj;
                    switch (i) {
                        case 0:
                            boolean z = LeakDetector.ENABLED;
                            return !(collection instanceof TrackedObjects.TrackedClass);
                        default:
                            return collection instanceof TrackedObjects.TrackedClass;
                    }
                }
            });
            indentingPrintWriter.decreaseIndent();
            indentingPrintWriter.println();
            indentingPrintWriter.println("TrackedObjects:");
            indentingPrintWriter.increaseIndent();
            final int i2 = 1;
            this.mTrackedCollections.dump(indentingPrintWriter, new Predicate() { // from class: com.android.systemui.util.leak.LeakDetector$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    Collection collection = (Collection) obj;
                    switch (i2) {
                        case 0:
                            boolean z = LeakDetector.ENABLED;
                            return !(collection instanceof TrackedObjects.TrackedClass);
                        default:
                            return collection instanceof TrackedObjects.TrackedClass;
                    }
                }
            });
            indentingPrintWriter.decreaseIndent();
            indentingPrintWriter.println();
            indentingPrintWriter.print("TrackedGarbage:");
            indentingPrintWriter.increaseIndent();
            TrackedGarbage trackedGarbage = this.mTrackedGarbage;
            synchronized (trackedGarbage) {
                while (true) {
                    try {
                        Reference referencePoll = trackedGarbage.mRefQueue.poll();
                        if (referencePoll == null) {
                            break;
                        } else {
                            trackedGarbage.mGarbage.remove(referencePoll);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                ArrayMap arrayMap = new ArrayMap();
                ArrayMap arrayMap2 = new ArrayMap();
                for (TrackedGarbage.LeakReference leakReference : trackedGarbage.mGarbage) {
                    Class cls = leakReference.clazz;
                    arrayMap.put(cls, Integer.valueOf(((Integer) arrayMap.getOrDefault(cls, 0)).intValue() + 1));
                    if (leakReference.createdUptimeMillis + 60000 < jUptimeMillis) {
                        Class cls2 = leakReference.clazz;
                        arrayMap2.put(cls2, Integer.valueOf(((Integer) arrayMap2.getOrDefault(cls2, 0)).intValue() + 1));
                    }
                }
                for (Map.Entry entry : arrayMap.entrySet()) {
                    indentingPrintWriter.print(((Class) entry.getKey()).getName());
                    indentingPrintWriter.print(": ");
                    indentingPrintWriter.print(entry.getValue());
                    indentingPrintWriter.print(" total, ");
                    indentingPrintWriter.print(arrayMap2.getOrDefault(entry.getKey(), 0));
                    indentingPrintWriter.print(" old");
                    indentingPrintWriter.println();
                }
            }
            indentingPrintWriter.decreaseIndent();
        }
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.println();
    }

    public final void trackGarbage(Object obj) {
        TrackedGarbage trackedGarbage = this.mTrackedGarbage;
        if (trackedGarbage != null) {
            synchronized (trackedGarbage) {
                while (true) {
                    Reference referencePoll = trackedGarbage.mRefQueue.poll();
                    if (referencePoll != null) {
                        trackedGarbage.mGarbage.remove(referencePoll);
                    } else {
                        HashSet hashSet = trackedGarbage.mGarbage;
                        TrackedGarbage.LeakReference leakReference = new TrackedGarbage.LeakReference(obj, trackedGarbage.mRefQueue);
                        leakReference.clazz = obj.getClass();
                        leakReference.createdUptimeMillis = SystemClock.uptimeMillis();
                        VarHandle.storeStoreFence();
                        hashSet.add(leakReference);
                        trackedGarbage.mTrackedCollections.track(trackedGarbage.mGarbage, "Garbage");
                    }
                }
            }
        }
    }
}
