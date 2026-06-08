package com.android.wm.shell.windowdecor;

import android.view.SurfaceControl;
import android.window.WindowContainerTransaction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WindowDecoration$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowDecoration f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ WindowDecoration$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                WindowDecoration windowDecoration = this.f$0;
                windowDecoration.mTransitions.startTransition(6, (WindowContainerTransaction) this.f$1, null);
                return;
            default:
                WindowDecoration windowDecoration2 = this.f$0;
                SurfaceControl[] surfaceControlArr = (SurfaceControl[]) this.f$1;
                synchronized (windowDecoration2.mTaskOrganizer) {
                    try {
                        if (surfaceControlArr[0].isValid()) {
                            windowDecoration2.mTaskOrganizer.setExcludeLayersFromTaskSnapshot(windowDecoration2.mTaskInfo.token, surfaceControlArr);
                            return;
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
