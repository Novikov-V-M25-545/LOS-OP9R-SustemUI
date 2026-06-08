package com.android.systemui.classifier;

import com.android.systemui.util.time.SystemClock;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.DelayQueue;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class HistoryTracker_Factory implements Provider {
    public static HistoryTracker newInstance(SystemClock systemClock) {
        HistoryTracker historyTracker = new HistoryTracker();
        historyTracker.mResults = new DelayQueue();
        historyTracker.mBeliefListeners = Collections.newSetFromMap(new ConcurrentHashMap());
        historyTracker.mSystemClock = systemClock;
        VarHandle.storeStoreFence();
        return historyTracker;
    }
}
