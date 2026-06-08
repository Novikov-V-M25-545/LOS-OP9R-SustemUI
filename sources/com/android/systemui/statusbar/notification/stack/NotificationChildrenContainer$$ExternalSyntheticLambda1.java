package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationChildrenContainer$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ NotificationChildrenContainer f$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationChildrenContainer notificationChildrenContainer = this.f$0;
        NotificationChildrenContainer.AnonymousClass1 anonymousClass1 = NotificationChildrenContainer.ALPHA_FADE_IN;
        notificationChildrenContainer.updateHeaderVisibility(false);
    }
}
