package com.android.wm.shell.transition;

import android.os.IBinder;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$$ExternalSyntheticLambda7 implements Transitions.TransitionFinishCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transitions f$0;
    public /* synthetic */ IBinder f$1;

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.onFinish(this.f$1, windowContainerTransaction);
                break;
            default:
                this.f$0.onFinish(this.f$1, windowContainerTransaction);
                break;
        }
    }
}
