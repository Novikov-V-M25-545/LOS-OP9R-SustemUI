package com.android.systemui.settings;

import android.os.Trace;
import com.android.systemui.settings.UserTracker;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserTrackerImpl$handleProfilesChanged$$inlined$notifySubscribers$1 implements Runnable {
    public /* synthetic */ UserTracker.Callback $callback;
    public /* synthetic */ List $profiles$inlined;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        UserTracker.Callback callback = this.$callback;
        if (Trace.isTagEnabled(4096L)) {
            str = "UserTrackerImpl::" + callback;
        } else {
            str = null;
        }
        boolean z = str != null;
        if (z) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        try {
            this.$profiles$inlined.getClass();
            callback.onProfilesChanged(this.$profiles$inlined);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }
}
