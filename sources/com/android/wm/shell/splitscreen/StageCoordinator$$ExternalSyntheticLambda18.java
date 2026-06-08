package com.android.wm.shell.splitscreen;

import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.wmshell.WMShell;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda18 implements Runnable {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        StageCoordinator stageCoordinator = this.f$0;
        boolean z = this.f$1;
        WMShell wMShell = stageCoordinator.mSplitInvocationListener.this$0;
        SysUiState flag = wMShell.mSysUiState.setFlag(4096L, z);
        wMShell.mDisplayTracker.getClass();
        ((SysUiStateImpl) flag).commitUpdate();
    }
}
