package com.android.systemui.shade;

import com.android.systemui.LauncherProxyService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationsQSContainerController$taskbarVisibilityListener$1 implements LauncherProxyService.LauncherProxyListener {
    public /* synthetic */ NotificationsQSContainerController this$0;

    @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
    public final void onTaskbarStatusUpdated$1(boolean z, boolean z2) {
        this.this$0.taskbarVisible = z;
    }
}
