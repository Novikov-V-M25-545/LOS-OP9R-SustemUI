package com.android.wm.shell.pip;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskOrganizer$$ExternalSyntheticLambda9 implements Consumer {
    public /* synthetic */ PipTaskOrganizer f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ WindowContainerTransaction f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PipTaskOrganizer pipTaskOrganizer = this.f$0;
        boolean z = this.f$1;
        ((SplitScreenController) obj).moveToStage(pipTaskOrganizer.mTaskInfo.taskId, !z ? 1 : 0, this.f$2);
    }
}
