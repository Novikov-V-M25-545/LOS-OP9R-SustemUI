package com.android.systemui.clock.data.repository;

import android.app.PendingIntent;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockRepository {
    public final ClockRepository$nextAlarmCallback$1 nextAlarmCallback;
    public PendingIntent nextAlarmIntent;

    public ClockRepository(NextAlarmControllerImpl nextAlarmControllerImpl) {
        ClockRepository$nextAlarmCallback$1 clockRepository$nextAlarmCallback$1 = new ClockRepository$nextAlarmCallback$1();
        clockRepository$nextAlarmCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.nextAlarmCallback = clockRepository$nextAlarmCallback$1;
        nextAlarmControllerImpl.addCallback(clockRepository$nextAlarmCallback$1);
    }
}
