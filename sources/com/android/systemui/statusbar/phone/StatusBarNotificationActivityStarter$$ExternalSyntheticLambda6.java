package com.android.systemui.statusbar.phone;

import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.statusbar.notification.collection.NotifCollection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarNotificationActivityStarter$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StatusBarNotificationActivityStarter f$0;
    public /* synthetic */ NotifCollection.FutureDismissal f$1;

    public /* synthetic */ StatusBarNotificationActivityStarter$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StatusBarNotificationActivityStarter statusBarNotificationActivityStarter = this.f$0;
                NotifCollection.FutureDismissal futureDismissal = this.f$1;
                if (!statusBarNotificationActivityStarter.mPresenter.isCollapsing()) {
                    futureDismissal.run();
                } else {
                    ((BaseShadeControllerImpl) statusBarNotificationActivityStarter.mShadeController).postCollapseActions.add(futureDismissal);
                }
                break;
            default:
                StatusBarNotificationActivityStarter statusBarNotificationActivityStarter2 = this.f$0;
                NotifCollection.FutureDismissal futureDismissal2 = this.f$1;
                if (!statusBarNotificationActivityStarter2.mPresenter.isCollapsing()) {
                    futureDismissal2.run();
                } else {
                    ((BaseShadeControllerImpl) statusBarNotificationActivityStarter2.mShadeController).postCollapseActions.add(futureDismissal2);
                }
                break;
        }
    }
}
