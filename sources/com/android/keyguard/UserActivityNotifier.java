package com.android.keyguard;

import android.os.PowerManager;
import android.os.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserActivityNotifier {
    public final PowerManager powerManager;
    public final Executor uiBgExecutor;

    public UserActivityNotifier(Executor executor, PowerManager powerManager) {
        this.uiBgExecutor = executor;
        this.powerManager = powerManager;
    }

    public static void notifyUserActivity$default(UserActivityNotifier userActivityNotifier, long j, int i) {
        if ((i & 1) != 0) {
            j = SystemClock.uptimeMillis();
        }
        int i2 = (i & 2) != 0 ? 0 : 2;
        Executor executor = userActivityNotifier.uiBgExecutor;
        UserActivityNotifier$notifyUserActivity$1 userActivityNotifier$notifyUserActivity$1 = new UserActivityNotifier$notifyUserActivity$1();
        userActivityNotifier$notifyUserActivity$1.this$0 = userActivityNotifier;
        userActivityNotifier$notifyUserActivity$1.$timeOfActivity = j;
        userActivityNotifier$notifyUserActivity$1.$event = i2;
        VarHandle.storeStoreFence();
        executor.execute(userActivityNotifier$notifyUserActivity$1);
    }
}
