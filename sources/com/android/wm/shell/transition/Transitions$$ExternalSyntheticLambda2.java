package com.android.wm.shell.transition;

import android.os.IBinder;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$$ExternalSyntheticLambda2 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ Transitions f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ IBinder f$2;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        this.f$0.onMerged(this.f$1, this.f$2);
    }
}
