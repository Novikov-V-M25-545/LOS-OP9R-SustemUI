package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.wmshell.WMShell;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenTransitions$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ SplitScreenTransitions$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                WMShell wMShell = ((SplitScreenTransitions) obj).mSplitInvocationListener.this$0;
                SysUiState flag = wMShell.mSysUiState.setFlag(4096L, true);
                wMShell.mDisplayTracker.getClass();
                ((SysUiStateImpl) flag).commitUpdate();
                break;
            case 1:
                ((SplitScreenTransitions) obj).onFinish(null);
                break;
            case 2:
                ((SplitScreenTransitions) obj).onFinish(null);
                break;
            default:
                ((Animator) obj).end();
                break;
        }
    }
}
