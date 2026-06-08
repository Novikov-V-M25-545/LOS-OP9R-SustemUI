package com.android.wm.shell.splitscreen;

import android.os.Bundle;
import android.window.RemoteTransition;
import com.android.wm.shell.splitscreen.SplitScreenController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ SplitScreenController.SplitScreenImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Bundle f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ RemoteTransition f$7;

    @Override // java.lang.Runnable
    public final void run() {
        SplitScreenController.SplitScreenImpl splitScreenImpl = this.f$0;
        splitScreenImpl.this$0.mStageCoordinator.startTasks(this.f$1, this.f$2, this.f$3, null, this.f$5, this.f$6, this.f$7, null);
    }
}
