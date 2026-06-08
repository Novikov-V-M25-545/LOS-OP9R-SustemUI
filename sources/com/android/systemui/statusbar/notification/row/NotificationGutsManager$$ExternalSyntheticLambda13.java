package com.android.systemui.statusbar.notification.row;

import android.os.Handler;
import android.view.View;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationGutsManager$$ExternalSyntheticLambda13 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationGutsManager f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ NotificationMenuRowPlugin.MenuItem f$4;

    public /* synthetic */ NotificationGutsManager$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NotificationGutsManager notificationGutsManager = this.f$0;
                View view = this.f$1;
                int i = this.f$2;
                int i2 = this.f$3;
                NotificationMenuRowPlugin.MenuItem menuItem = this.f$4;
                Handler handler = notificationGutsManager.mMainHandler;
                NotificationGutsManager$$ExternalSyntheticLambda13 notificationGutsManager$$ExternalSyntheticLambda13 = new NotificationGutsManager$$ExternalSyntheticLambda13(1);
                notificationGutsManager$$ExternalSyntheticLambda13.f$0 = notificationGutsManager;
                notificationGutsManager$$ExternalSyntheticLambda13.f$1 = view;
                notificationGutsManager$$ExternalSyntheticLambda13.f$2 = i;
                notificationGutsManager$$ExternalSyntheticLambda13.f$3 = i2;
                notificationGutsManager$$ExternalSyntheticLambda13.f$4 = menuItem;
                VarHandle.storeStoreFence();
                handler.post(notificationGutsManager$$ExternalSyntheticLambda13);
                break;
            default:
                this.f$0.openGutsInternal(this.f$1, this.f$2, this.f$3, this.f$4);
                break;
        }
    }
}
