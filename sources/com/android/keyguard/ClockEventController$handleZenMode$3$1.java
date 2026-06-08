package com.android.keyguard;

import com.android.systemui.plugins.keyguard.data.model.AlarmData;
import com.android.systemui.plugins.keyguard.data.model.ZenData;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockEventController$handleZenMode$3$1 implements Runnable {
    public /* synthetic */ Object $data;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClockEventController this$0;

    public /* synthetic */ ClockEventController$handleZenMode$3$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ClockController clockController = this.this$0.clock;
                if (clockController != null) {
                    clockController.getEvents().onZenDataChanged((ZenData) this.$data);
                }
                break;
            default:
                ClockController clockController2 = this.this$0.clock;
                if (clockController2 != null) {
                    clockController2.getEvents().onAlarmDataChanged((AlarmData) this.$data);
                }
                break;
        }
    }
}
