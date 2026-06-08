package com.android.systemui.doze;

import android.app.AlarmManager;
import com.android.systemui.doze.DozeMachine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozePauser$$ExternalSyntheticLambda0 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ DozePauser f$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        this.f$0.mMachine.requestState(DozeMachine.State.DOZE_AOD_PAUSED);
    }
}
