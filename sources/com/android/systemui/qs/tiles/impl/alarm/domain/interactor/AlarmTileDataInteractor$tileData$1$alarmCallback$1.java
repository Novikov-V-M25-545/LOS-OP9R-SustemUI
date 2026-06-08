package com.android.systemui.qs.tiles.impl.alarm.domain.interactor;

import android.app.AlarmManager;
import com.android.systemui.qs.tiles.impl.alarm.domain.model.AlarmTileModel;
import com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AlarmTileDataInteractor$tileData$1$alarmCallback$1 implements NextAlarmController$NextAlarmChangeCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ AlarmTileDataInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.NextAlarmController$NextAlarmChangeCallback
    public final void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) {
        Object obj;
        if (alarmClockInfo == null) {
            obj = AlarmTileModel.NoAlarmSet.INSTANCE;
        } else {
            boolean zIs24HourFormat = this.this$0.dateFormatUtil.is24HourFormat();
            AlarmTileModel.NextAlarmSet nextAlarmSet = new AlarmTileModel.NextAlarmSet();
            nextAlarmSet.is24HourFormat = zIs24HourFormat;
            nextAlarmSet.alarmClockInfo = alarmClockInfo;
            VarHandle.storeStoreFence();
            obj = nextAlarmSet;
        }
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(obj);
    }
}
