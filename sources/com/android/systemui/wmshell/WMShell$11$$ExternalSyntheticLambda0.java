package com.android.systemui.wmshell;

import android.view.KeyEvent;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.wmshell.WMShell;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WMShell$11$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ WMShell$11$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                WMShell wMShell = ((WMShell.AnonymousClass11) obj).this$0;
                SysUiState flag = wMShell.mSysUiState.setFlag(65536L, false);
                wMShell.mDisplayTracker.getClass();
                ((SysUiStateImpl) flag).commitUpdate();
                break;
            case 1:
                WMShell wMShell2 = ((WMShell.AnonymousClass11) obj).this$0;
                SysUiState flag2 = wMShell2.mSysUiState.setFlag(65536L, true);
                wMShell2.mDisplayTracker.getClass();
                ((SysUiStateImpl) flag2).commitUpdate();
                break;
            case 2:
                WMShell wMShell3 = ((WMShell.AnonymousClass11) obj).this$0;
                SysUiState flag3 = wMShell3.mSysUiState.setFlag(65536L, true);
                wMShell3.mDisplayTracker.getClass();
                ((SysUiStateImpl) flag3).commitUpdate();
                break;
            default:
                ((WMShell.AnonymousClass10) obj).this$0.mCommandQueue.handleSystemKey(new KeyEvent(0, 281));
                break;
        }
    }
}
