package com.android.systemui.statusbar.policy.domain.interactor;

import android.app.AlarmManager;
import com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NextAlarmInteractor$isAlarmSet$1$callback$1 implements NextAlarmController$NextAlarmChangeCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback
    public final void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(alarmClockInfo != null));
    }
}
