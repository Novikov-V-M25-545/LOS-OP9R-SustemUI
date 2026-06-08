package com.android.systemui.power;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.power.PowerNotificationWarnings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PowerNotificationWarnings$$ExternalSyntheticLambda4 implements ActivityStarter.Callback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PowerNotificationWarnings$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.plugins.ActivityStarter.Callback
    public final void onActivityStarted(int i) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((PowerNotificationWarnings) obj).mUsbHighTempDialog = null;
                break;
            case 1:
                ((PowerNotificationWarnings.AnonymousClass1) obj).this$0.mHighTempDialog = null;
                break;
            default:
                ((PowerNotificationWarnings.AnonymousClass1) obj).this$0.mThermalShutdownDialog = null;
                break;
        }
    }
}
