package com.android.wm.shell.recents;

import com.android.internal.os.IResultReceiver;
import com.android.wm.shell.recents.RecentsTransitionHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ RecentsTransitionHandler.RecentsController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ IResultReceiver f$3;

    @Override // java.lang.Runnable
    public final void run() {
        RecentsTransitionHandler.RecentsController recentsController = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        IResultReceiver iResultReceiver = this.f$3;
        int i = RecentsTransitionHandler.RecentsController.$r8$clinit;
        recentsController.finishInner(z, z2, iResultReceiver, "requested");
    }
}
