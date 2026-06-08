package com.android.systemui.flags;

import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.time.impl.SystemClockImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RestartDozeListener$maybeRestartSleep$1 implements Runnable {
    public /* synthetic */ RestartDozeListener this$0;

    @Override // java.lang.Runnable
    public final void run() {
        SecureSettings secureSettings = this.this$0.settings;
        if (secureSettings.getBoolForUser(secureSettings.getUserId(), "restart_nap_after_start", false)) {
            Log.d("RestartDozeListener", "Restarting sleep state");
            RestartDozeListener restartDozeListener = this.this$0;
            PowerManager powerManager = restartDozeListener.powerManager;
            ((SystemClockImpl) restartDozeListener.systemClock).getClass();
            powerManager.wakeUp(SystemClock.uptimeMillis(), 2, "RestartDozeListener");
            RestartDozeListener restartDozeListener2 = this.this$0;
            PowerManager powerManager2 = restartDozeListener2.powerManager;
            ((SystemClockImpl) restartDozeListener2.systemClock).getClass();
            powerManager2.goToSleep(SystemClock.uptimeMillis());
        }
    }
}
