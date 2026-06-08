package com.android.systemui;

import android.view.accessibility.AccessibilityManager;
import com.android.systemui.LauncherProxyService;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ LauncherProxyService$1$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                LauncherProxyService.this.mScreenPinningRequest.showPrompt(this.f$1, false);
                break;
            case 1:
                LauncherProxyService.AnonymousClass1 anonymousClass1 = this.f$0;
                int i = this.f$1;
                LauncherProxyService launcherProxyService = LauncherProxyService.this;
                for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                    ((LauncherProxyService.LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).onPrioritizedRotation(i);
                }
                break;
            default:
                AccessibilityManager.getInstance(LauncherProxyService.this.mContext).notifyAccessibilityButtonClicked(this.f$1);
                break;
        }
    }
}
