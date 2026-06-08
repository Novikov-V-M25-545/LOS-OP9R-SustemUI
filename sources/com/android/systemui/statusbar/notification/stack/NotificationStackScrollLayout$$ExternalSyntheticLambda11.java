package com.android.systemui.statusbar.notification.stack;

import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda11 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayout f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        ArrayList arrayList = this.f$1;
        int i = this.f$2;
        int i2 = NotificationStackScrollLayout.$r8$clinit;
        notificationStackScrollLayout.onClearAllAnimationsEnd(i, arrayList);
    }
}
