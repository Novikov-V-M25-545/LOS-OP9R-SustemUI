package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.window.StatusBarWindowStateListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda5 implements StatusBarWindowStateListener {
    public /* synthetic */ CentralSurfacesImpl f$0;

    @Override // com.android.systemui.statusbar.window.StatusBarWindowStateListener
    public final void onStatusBarWindowStateChanged(int i) {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        centralSurfacesImpl.getClass();
        StatusBarConnectedDisplays.assertInLegacyMode();
        centralSurfacesImpl.mStatusBarWindowState = i;
        centralSurfacesImpl.updateBubblesVisibility();
    }
}
