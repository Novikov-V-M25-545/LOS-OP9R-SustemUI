package com.android.systemui.wmshell;

import com.android.systemui.model.SysUiState;
import com.android.wm.shell.pip.Pip;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WMShell$$ExternalSyntheticLambda1 implements SysUiState.SysUiStateCallback {
    public /* synthetic */ WMShell f$0;
    public /* synthetic */ Pip f$1;

    @Override // com.android.systemui.model.SysUiState.SysUiStateCallback
    public final void onSystemUiStateChanged(int i, long j) {
        this.f$1.onSystemUiStateChanged(j, (8440396 & j) == 0);
    }
}
