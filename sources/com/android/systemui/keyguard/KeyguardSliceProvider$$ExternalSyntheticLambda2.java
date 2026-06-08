package com.android.systemui.keyguard;

import android.app.AlarmManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSliceProvider$$ExternalSyntheticLambda2 implements AlarmManager.OnAlarmListener {
    public /* synthetic */ KeyguardSliceProvider f$0;

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        KeyguardSliceProvider keyguardSliceProvider = this.f$0;
        Object obj = KeyguardSliceProvider.sInstanceLock;
        keyguardSliceProvider.updateNextAlarm();
    }
}
