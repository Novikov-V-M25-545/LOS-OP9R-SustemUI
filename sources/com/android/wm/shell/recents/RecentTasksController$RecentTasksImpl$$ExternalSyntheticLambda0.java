package com.android.wm.shell.recents;

import com.android.systemui.wmshell.WMShell$$ExternalSyntheticLambda2;
import com.android.wm.shell.recents.RecentTasksController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RecentTasksController.RecentTasksImpl f$0;
    public /* synthetic */ Executor f$1;
    public /* synthetic */ WMShell$$ExternalSyntheticLambda2 f$2;

    @Override // java.lang.Runnable
    public final void run() {
        RecentTasksController.RecentTasksImpl recentTasksImpl = this.f$0;
        Executor executor = this.f$1;
        WMShell$$ExternalSyntheticLambda2 wMShell$$ExternalSyntheticLambda2 = this.f$2;
        RecentsTransitionHandler recentsTransitionHandler = recentTasksImpl.this$0.mTransitionHandler;
        if (recentsTransitionHandler == null) {
            return;
        }
        RecentTasksController.RecentTasksImpl.AnonymousClass1 anonymousClass1 = new RecentTasksController.RecentTasksImpl.AnonymousClass1();
        anonymousClass1.val$executor = executor;
        anonymousClass1.val$listener = wMShell$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        recentsTransitionHandler.mStateListeners.add(anonymousClass1);
    }
}
