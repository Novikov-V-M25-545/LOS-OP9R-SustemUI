package com.android.systemui.statusbar.phone;

import android.view.View;
import android.view.WindowInsets;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardStatusBarViewController$$ExternalSyntheticLambda0 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ KeyguardStatusBarViewController f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        return ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).updateWindowInsets(windowInsets, (StatusBarContentInsetsProvider) keyguardStatusBarViewController.mInsetsProviderStore.forDisplay(keyguardStatusBarViewController.mContext.getDisplayId()));
    }
}
