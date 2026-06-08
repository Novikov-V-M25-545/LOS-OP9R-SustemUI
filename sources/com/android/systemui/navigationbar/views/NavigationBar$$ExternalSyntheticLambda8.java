package com.android.systemui.navigationbar.views;

import android.view.Display;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda8 implements View.OnLongClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NavigationBar f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int displayId;
        int i = this.$r8$classId;
        NavigationBar navigationBar = this.f$0;
        switch (i) {
            case 0:
                navigationBar.getClass();
                Display display = view.getDisplay();
                AccessibilityManager accessibilityManager = navigationBar.mAccessibilityManager;
                if (display != null) {
                    displayId = display.getDisplayId();
                } else {
                    navigationBar.mDisplayTracker.getClass();
                    displayId = 0;
                }
                accessibilityManager.notifyAccessibilityButtonLongClicked(displayId);
                return true;
            case 1:
                return navigationBar.onImeSwitcherLongClick(view);
            case 2:
                return navigationBar.onLongPressNavigationButtons(view, R.id.recent_apps);
            case 3:
                return navigationBar.onLongPressNavigationButtons(view, R.id.home);
            default:
                return navigationBar.onHomeLongClick(view);
        }
    }
}
