package com.android.systemui.unfold;

import android.util.Log;
import com.android.internal.util.FrameworkStatsLog;
import com.android.systemui.statusbar.policy.CallbackController;
import com.android.systemui.unfold.updates.FoldStateProvider;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FoldStateLoggingProviderImpl implements FoldStateProvider.FoldUpdatesListener, CallbackController {
    public Long actionStartMillis;
    public SystemClock clock;
    public FoldStateProvider foldStateProvider;
    public Integer lastState;
    public List outputListeners;

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.outputListeners.add((FoldStateLogger) obj);
    }

    public final void dispatchState(int i) {
        ((SystemClockImpl) this.clock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        Integer num = this.lastState;
        Long l = this.actionStartMillis;
        if (num != null && num.intValue() != i && l != null) {
            long jLongValue = jElapsedRealtime - l.longValue();
            int iIntValue = num.intValue();
            Iterator it = this.outputListeners.iterator();
            while (it.hasNext()) {
                ((FoldStateLogger) it.next()).getClass();
                FrameworkStatsLog.write(414, iIntValue, i, jLongValue);
            }
        }
        this.actionStartMillis = null;
        this.lastState = Integer.valueOf(i);
    }

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onFoldUpdate(int i) {
        ((SystemClockImpl) this.clock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
        if (i == 0) {
            this.lastState = 2;
            this.actionStartMillis = Long.valueOf(jElapsedRealtime);
            return;
        }
        if (i == 1) {
            this.actionStartMillis = Long.valueOf(jElapsedRealtime);
            return;
        }
        if (i == 2) {
            dispatchState(3);
        } else if (i == 3) {
            dispatchState(1);
        } else {
            if (i != 4) {
                return;
            }
            dispatchState(2);
        }
    }

    @Override // com.android.systemui.unfold.updates.FoldStateProvider.FoldUpdatesListener
    public final void onUnfoldedScreenAvailable() {
        Log.d("FoldStateLoggingProviderImpl", "Unfolded screen available");
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.outputListeners.remove((FoldStateLogger) obj);
    }
}
