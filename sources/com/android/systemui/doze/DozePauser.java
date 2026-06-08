package com.android.systemui.doze;

import com.android.systemui.doze.DozeMachine;
import com.android.systemui.util.AlarmTimeout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozePauser implements DozeMachine.Part {
    public DozeMachine mMachine;
    public AlarmTimeout mPauseTimeout;
    public AlwaysOnDisplayPolicy mPolicy;

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void setDozeMachine(DozeMachine dozeMachine) {
        this.mMachine = dozeMachine;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        AlarmTimeout alarmTimeout = this.mPauseTimeout;
        if (state2.ordinal() != 13) {
            alarmTimeout.cancel();
        } else {
            alarmTimeout.schedule(1, this.mPolicy.proxScreenOffDelayMs);
        }
    }
}
