package com.android.systemui.statusbar.events;

import android.graphics.Rect;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyDotViewControllerImpl$insetsChangedListener$1 implements StatusBarContentInsetsChangedListener {
    public /* synthetic */ PrivacyDotViewControllerImpl this$0;

    @Override // com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener
    public final void onStatusBarContentInsetsChanged() {
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = this.this$0;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) privacyDotViewControllerImpl.contentInsetsProvider;
        List listAsList = Arrays.asList(statusBarContentInsetsProviderImpl.getStatusBarContentAreaForRotation(3), statusBarContentInsetsProviderImpl.getStatusBarContentAreaForRotation(0), statusBarContentInsetsProviderImpl.getStatusBarContentAreaForRotation(1), statusBarContentInsetsProviderImpl.getStatusBarContentAreaForRotation(2));
        synchronized (privacyDotViewControllerImpl.lock) {
            privacyDotViewControllerImpl.setNextViewState(ViewState.copy$default(privacyDotViewControllerImpl.nextViewState, false, false, false, false, (Rect) listAsList.get(1), (Rect) listAsList.get(2), (Rect) listAsList.get(3), (Rect) listAsList.get(0), false, 0, 0, null, null, null, 64575));
        }
    }
}
