package com.android.systemui;

import com.android.systemui.LauncherProxyService;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda11 implements Runnable {
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ long f$3;

    @Override // java.lang.Runnable
    public final void run() {
        LauncherProxyService.AnonymousClass1 anonymousClass1 = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        long j = this.f$3;
        LauncherProxyService launcherProxyService = LauncherProxyService.this;
        for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
            ((LauncherProxyService.LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).animateNavBarLongPress(z, z2, j);
        }
    }
}
