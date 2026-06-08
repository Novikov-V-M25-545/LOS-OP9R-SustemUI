package com.android.systemui;

import android.view.KeyEvent;
import android.view.accessibility.AccessibilityManager;
import com.android.systemui.LauncherProxyService;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$1$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LauncherProxyService.AnonymousClass1 f$0;

    public /* synthetic */ LauncherProxyService$1$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        LauncherProxyService.AnonymousClass1 anonymousClass1 = this.f$0;
        switch (i) {
            case 0:
                LauncherProxyService.this.mCommandQueue.toggleNotificationsPanel();
                break;
            case 1:
                LauncherProxyService.this.mCommandQueue.toggleQuickSettingsPanel();
                break;
            case 2:
                LauncherProxyService launcherProxyService = LauncherProxyService.this;
                for (int size = ((ArrayList) launcherProxyService.mConnectionCallbacks).size() - 1; size >= 0; size--) {
                    ((LauncherProxyService.LauncherProxyListener) ((ArrayList) launcherProxyService.mConnectionCallbacks).get(size)).getClass();
                }
                break;
            case 3:
                LauncherProxyService.this.mCommandQueue.handleSystemKey(new KeyEvent(0, 281));
                break;
            case 4:
                AccessibilityManager accessibilityManager = AccessibilityManager.getInstance(LauncherProxyService.this.mContext);
                LauncherProxyService.this.mDisplayTracker.getClass();
                accessibilityManager.notifyAccessibilityButtonLongClicked(0);
                break;
            default:
                for (int size2 = ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).size() - 1; size2 >= 0; size2--) {
                    ((LauncherProxyService.LauncherProxyListener) ((ArrayList) LauncherProxyService.this.mConnectionCallbacks).get(size2)).onOverviewShown();
                }
                break;
        }
    }
}
