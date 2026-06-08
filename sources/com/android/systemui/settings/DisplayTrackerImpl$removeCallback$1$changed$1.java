package com.android.systemui.settings;

import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayTrackerImpl$removeCallback$1$changed$1 implements Predicate {
    public /* synthetic */ DisplayTracker.Callback $callback;
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DisplayTracker.Callback callback = this.$callback;
                DisplayTracker.Callback callback2 = (DisplayTracker.Callback) ((DisplayTrackerImpl.DisplayTrackerDataItem) obj).callback.get();
                if (callback2 != null) {
                    return callback2.equals(callback);
                }
                return true;
            default:
                DisplayTracker.Callback callback3 = this.$callback;
                DisplayTracker.Callback callback4 = (DisplayTracker.Callback) ((DisplayTrackerImpl.DisplayTrackerDataItem) obj).callback.get();
                if (callback4 != null) {
                    return callback4.equals(callback3);
                }
                return true;
        }
    }
}
