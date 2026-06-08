package com.android.systemui.shade;

import android.app.AlarmManager;
import com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeHeaderController$nextAlarmCallback$1 implements NextAlarmController$NextAlarmChangeCallback {
    public /* synthetic */ ShadeHeaderController this$0;

    @Override // com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback
    public final void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) {
        this.this$0.nextAlarmIntent = alarmClockInfo != null ? alarmClockInfo.getShowIntent() : null;
    }
}
