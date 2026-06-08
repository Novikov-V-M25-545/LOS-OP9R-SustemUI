package com.android.systemui.shade;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda7 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ NotificationPanelViewController f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        notificationPanelViewController.getClass();
        Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
        notificationPanelViewController.mDisplayTopInset = insetsIgnoringVisibility.top;
        int i = insetsIgnoringVisibility.right;
        notificationPanelViewController.mDisplayRightInset = i;
        int i2 = insetsIgnoringVisibility.left;
        notificationPanelViewController.mDisplayLeftInset = i2;
        QuickSettingsControllerImpl quickSettingsControllerImpl = notificationPanelViewController.mQsController;
        quickSettingsControllerImpl.mDisplayLeftInset = i2;
        quickSettingsControllerImpl.mDisplayRightInset = i;
        notificationPanelViewController.mNavigationBarBottomHeight = windowInsets.getStableInsetBottom();
        notificationPanelViewController.updateMaxHeadsUpTranslation();
        return windowInsets;
    }
}
