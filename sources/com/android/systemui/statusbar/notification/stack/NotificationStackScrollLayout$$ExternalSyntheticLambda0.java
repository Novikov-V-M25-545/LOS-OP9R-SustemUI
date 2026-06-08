package com.android.systemui.statusbar.notification.stack;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda0 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ NotificationStackScrollLayout f$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        int i = NotificationStackScrollLayout.$r8$clinit;
        notificationStackScrollLayout.updateViewShadows();
        return true;
    }
}
