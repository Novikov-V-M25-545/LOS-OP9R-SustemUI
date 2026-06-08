package com.android.systemui.navigationbar.views;

import android.view.Display;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.navigationbar.views.buttons.NavBarButtonClickLogger$$ExternalSyntheticLambda0;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NavigationBar f$0;

    public /* synthetic */ NavigationBar$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int displayId;
        int i = this.$r8$classId;
        NavigationBar navigationBar = this.f$0;
        switch (i) {
            case 0:
                LogBuffer logBuffer = navigationBar.mNavBarButtonClickLogger.buffer;
                logBuffer.commit(logBuffer.obtain("NavBarButtonClick", LogLevel.DEBUG, new NavBarButtonClickLogger$$ExternalSyntheticLambda0(4), null));
                if (LatencyTracker.isEnabled(navigationBar.mContext)) {
                    LatencyTracker.getInstance(navigationBar.mContext).onActionStart(1);
                }
                ((Optional) navigationBar.mCentralSurfacesOptionalLazy.get()).ifPresent(new NavigationBar$$ExternalSyntheticLambda13(1));
                navigationBar.mCommandQueue.toggleRecentApps();
                break;
            case 1:
                LogBuffer logBuffer2 = navigationBar.mNavBarButtonClickLogger.buffer;
                logBuffer2.commit(logBuffer2.obtain("NavBarButtonClick", LogLevel.DEBUG, new NavBarButtonClickLogger$$ExternalSyntheticLambda0(3), null));
                Display display = view.getDisplay();
                AccessibilityManager accessibilityManager = navigationBar.mAccessibilityManager;
                if (display != null) {
                    displayId = display.getDisplayId();
                } else {
                    navigationBar.mDisplayTracker.getClass();
                    displayId = 0;
                }
                accessibilityManager.notifyAccessibilityButtonClicked(displayId);
                break;
            default:
                navigationBar.onImeSwitcherClick(view);
                break;
        }
    }
}
