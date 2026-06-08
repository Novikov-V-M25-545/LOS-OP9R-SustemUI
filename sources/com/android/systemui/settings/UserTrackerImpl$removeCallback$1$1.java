package com.android.systemui.settings;

import com.android.systemui.settings.UserTracker;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserTrackerImpl$removeCallback$1$1 implements Predicate {
    public /* synthetic */ UserTracker.Callback $callback;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        UserTracker.Callback callback = this.$callback;
        UserTracker.Callback callback2 = (UserTracker.Callback) ((DataItem) obj).callback.get();
        if (callback2 != null) {
            return callback2.equals(callback);
        }
        return true;
    }
}
