package com.android.systemui.settings;

import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayTrackerImpl$onDisplayChanged$$inlined$notifySubscribers$1 implements Runnable {
    public /* synthetic */ DisplayTrackerImpl.DisplayTrackerDataItem $it;

    @Override // java.lang.Runnable
    public final void run() {
        DisplayTracker.Callback callback = (DisplayTracker.Callback) this.$it.callback.get();
        if (callback != null) {
            callback.onDisplayChanged();
        }
    }
}
