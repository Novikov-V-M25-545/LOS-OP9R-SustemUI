package com.android.wm.shell.recents;

import android.app.IApplicationThread;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.window.WindowContainerTransaction;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ PendingIntent f$0;
    public /* synthetic */ Intent f$1;
    public /* synthetic */ Bundle f$2;
    public /* synthetic */ WindowContainerTransaction f$3;
    public /* synthetic */ IApplicationThread f$4;
    public /* synthetic */ IRecentsAnimationRunner f$5;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((RecentTasksController) obj).mTransitionHandler.startRecentsTransition(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5);
    }
}
