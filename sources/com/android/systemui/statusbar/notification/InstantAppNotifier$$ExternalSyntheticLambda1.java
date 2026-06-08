package com.android.systemui.statusbar.notification;

import android.app.NotificationManager;
import android.os.UserHandle;
import android.util.Pair;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InstantAppNotifier$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ InstantAppNotifier f$0;
    public /* synthetic */ NotificationManager f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        InstantAppNotifier instantAppNotifier = this.f$0;
        NotificationManager notificationManager = this.f$1;
        Pair pair = (Pair) obj;
        instantAppNotifier.mCurrentNotifs.remove(pair);
        notificationManager.cancelAsUser((String) pair.first, 7, new UserHandle(((Integer) pair.second).intValue()));
    }
}
