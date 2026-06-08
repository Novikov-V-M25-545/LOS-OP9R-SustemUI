package com.android.systemui;

import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.statusbar.phone.StatusBarWindowCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LauncherProxyService$$ExternalSyntheticLambda3 implements StatusBarWindowCallback {
    public /* synthetic */ LauncherProxyService f$0;

    @Override // com.android.systemui.statusbar.phone.StatusBarWindowCallback
    public final void onStateChanged(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        LauncherProxyService launcherProxyService = this.f$0;
        boolean z9 = false;
        SysUiState flag = launcherProxyService.mDefaultDisplaySysUIState.setFlag(64L, z && !z2);
        if (z && z2) {
            z9 = true;
        }
        SysUiState flag2 = flag.setFlag(512L, z9).setFlag(2147483648L, z3).setFlag(8L, z4).setFlag(2097152L, z5).setFlag(134217728L, z7).setFlag(34359738368L, z8);
        launcherProxyService.mContext.getDisplayId();
        ((SysUiStateImpl) flag2).commitUpdate();
    }
}
