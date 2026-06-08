package com.android.systemui.qs.tiles;

import android.app.AlarmManager;
import com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AlarmTile$callback$1 implements NextAlarmController$NextAlarmChangeCallback {
    public /* synthetic */ AlarmTile this$0;

    @Override // com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback
    public final void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) {
        AlarmTile alarmTile = this.this$0;
        alarmTile.lastAlarmInfo = alarmClockInfo;
        alarmTile.refreshState(null);
    }
}
