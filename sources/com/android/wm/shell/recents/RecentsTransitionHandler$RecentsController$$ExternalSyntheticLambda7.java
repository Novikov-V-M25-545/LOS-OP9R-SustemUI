package com.android.wm.shell.recents;

import android.os.IBinder;
import com.android.wm.shell.recents.RecentsTransitionHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ RecentsTransitionHandler.RecentsController f$0;
    public /* synthetic */ IBinder f$1;

    @Override // java.lang.Runnable
    public final void run() {
        RecentsTransitionHandler.RecentsController recentsController = this.f$0;
        if (recentsController.mTransition != this.f$1 || recentsController.mFinishCB == null) {
            return;
        }
        recentsController.finishInner(true, false, null, "cancel-timeout");
    }
}
