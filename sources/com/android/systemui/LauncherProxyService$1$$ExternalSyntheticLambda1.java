package com.android.systemui;

import android.os.Bundle;
import com.android.systemui.LauncherProxyService;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                LauncherProxyService.AnonymousClass1 anonymousClass1 = this.f$0;
                Bundle bundle = (Bundle) this.f$1;
                LauncherProxyService launcherProxyService = anonymousClass1.this$0;
                for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                    ((LauncherProxyService.LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).startAssistant(bundle);
                }
                break;
            default:
                LauncherProxyService.AnonymousClass1 anonymousClass12 = this.f$0;
                int[] iArr = (int[]) this.f$1;
                LauncherProxyService launcherProxyService2 = anonymousClass12.this$0;
                for (int size2 = ((ArrayList) launcherProxyService2.mConnectionCallbacks).size() - 1; size2 >= 0; size2--) {
                    ((LauncherProxyService.LauncherProxyListener) ((ArrayList) launcherProxyService2.mConnectionCallbacks).get(size2)).setAssistantOverridesRequested(iArr);
                }
                break;
        }
    }
}
