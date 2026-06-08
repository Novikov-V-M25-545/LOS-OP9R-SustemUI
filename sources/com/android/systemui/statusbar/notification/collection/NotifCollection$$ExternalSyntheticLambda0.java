package com.android.systemui.statusbar.notification.collection;

import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotifCollection f$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotifCollection notifCollection = this.f$0;
        ShadeListBuilder.AnonymousClass1 anonymousClass1 = notifCollection.mBuildListener;
        if (anonymousClass1 != null) {
            anonymousClass1.onBuildList(notifCollection.mReadOnlyNotificationSet, "asynchronousUpdate");
        }
    }
}
