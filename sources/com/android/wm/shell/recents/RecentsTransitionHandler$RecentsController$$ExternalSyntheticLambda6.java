package com.android.wm.shell.recents;

import android.os.IBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda6 implements IBinder.DeathRecipient {
    public /* synthetic */ RecentsTransitionHandler.RecentsController f$0;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        RecentsTransitionHandler.RecentsController recentsController = this.f$0;
        ShellExecutor shellExecutor = RecentsTransitionHandler.this.mExecutor;
        RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(2);
        recentsTransitionHandler$$ExternalSyntheticLambda0.f$0 = recentsController;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(recentsTransitionHandler$$ExternalSyntheticLambda0);
    }
}
