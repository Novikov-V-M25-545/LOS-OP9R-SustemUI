package com.android.systemui.keyguard;

import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.android.systemui.util.time.impl.SystemClockImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardViewMediator f$0;

    public /* synthetic */ KeyguardViewMediator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyguardViewMediator keyguardViewMediator = this.f$0;
        switch (i) {
            case 0:
                keyguardViewMediator.dismiss(null, null);
                break;
            case 1:
                PowerManager powerManager = keyguardViewMediator.mPM;
                ((SystemClockImpl) keyguardViewMediator.mSystemClock).getClass();
                powerManager.userActivity(SystemClock.uptimeMillis(), false);
                break;
            default:
                keyguardViewMediator.getClass();
                try {
                    if (keyguardViewMediator.mActivityTaskManagerService.getLockTaskModeState() == 2) {
                        keyguardViewMediator.mActivityTaskManagerService.rebuildSystemLockTaskPinnedMode();
                    }
                } catch (RemoteException e) {
                    Log.e("KeyguardViewMediator", "Failed to rebuild lock task pinned mode", e);
                }
                break;
        }
    }
}
