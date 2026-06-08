package com.android.systemui.shade;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationShadeWindowControllerImpl f$0;

    public /* synthetic */ NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = this.f$0;
        Boolean bool = (Boolean) obj;
        switch (i) {
            case 0:
                notificationShadeWindowControllerImpl.onShadeOrQsExpanded(bool);
                break;
            case 1:
                NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                notificationShadeWindowState.qsExpanded = bool.booleanValue();
                notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                break;
            case 2:
                notificationShadeWindowControllerImpl.onCommunalVisibleChanged(bool);
                break;
            case 3:
                notificationShadeWindowControllerImpl.onIsOnOrGoingToDreamChanged(bool);
                break;
            default:
                boolean zBooleanValue = bool.booleanValue();
                NotificationShadeWindowState notificationShadeWindowState2 = notificationShadeWindowControllerImpl.mCurrentState;
                notificationShadeWindowState2.keyguardOccluded = zBooleanValue;
                notificationShadeWindowControllerImpl.apply(notificationShadeWindowState2);
                break;
        }
    }
}
