package com.android.keyguard;

import android.app.AlarmManager;
import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockEventController$zenModeCallback$1 implements ZenModeController.Callback {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public final void onNextAlarmChanged() {
        ClockEventController clockEventController = this.this$0;
        ZenModeControllerImpl zenModeControllerImpl = (ZenModeControllerImpl) clockEventController.zenModeController;
        AlarmManager.AlarmClockInfo nextAlarmClock = zenModeControllerImpl.mAlarmManager.getNextAlarmClock(zenModeControllerImpl.mUserId);
        long triggerTime = nextAlarmClock != null ? nextAlarmClock.getTriggerTime() : 0L;
        AlarmData alarmData = new AlarmData(triggerTime > 0 ? Long.valueOf(triggerTime) : null, "status_bar_alarm");
        DelayableExecutor delayableExecutor = clockEventController.mainExecutor;
        ClockEventController$handleZenMode$3$1 clockEventController$handleZenMode$3$1 = new ClockEventController$handleZenMode$3$1(1);
        clockEventController$handleZenMode$3$1.this$0 = clockEventController;
        clockEventController$handleZenMode$3$1.$data = alarmData;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(clockEventController$handleZenMode$3$1);
        clockEventController.alarmData = alarmData;
    }
}
