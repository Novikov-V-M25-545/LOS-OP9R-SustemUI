package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarRemoteInputCallback$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ StatusBarRemoteInputCallback f$0;
    public /* synthetic */ NotificationStackScrollLayout f$1;

    @Override // java.lang.Runnable
    public final void run() {
        StatusBarRemoteInputCallback statusBarRemoteInputCallback = this.f$0;
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$1;
        statusBarRemoteInputCallback.mPendingWorkRemoteInputView.callOnClick();
        statusBarRemoteInputCallback.mPendingWorkRemoteInputView = null;
        notificationStackScrollLayout.mFinishScrollingCallback = null;
    }
}
