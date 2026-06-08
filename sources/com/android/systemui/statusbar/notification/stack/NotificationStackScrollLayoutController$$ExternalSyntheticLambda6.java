package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.phone.KeyguardBypassController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$$ExternalSyntheticLambda6 implements KeyguardBypassController.OnBypassStateChangedListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Dumpable f$0;

    public /* synthetic */ NotificationStackScrollLayoutController$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.statusbar.phone.KeyguardBypassController.OnBypassStateChangedListener
    public final void onBypassStateChanged(boolean z) {
        int i = this.$r8$classId;
        Dumpable dumpable = this.f$0;
        switch (i) {
            case 0:
                ((NotificationStackScrollLayoutController) dumpable).mNotificationRoundnessManager.mRoundForPulsingViews = !z;
                break;
            default:
                ((NotificationStackScrollLayout) dumpable).mKeyguardBypassEnabled = z;
                break;
        }
    }
}
