package com.android.wm.shell.freeform;

import android.os.IBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FreeformTaskTransitionHandler$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FreeformTaskTransitionHandler f$0;
    public /* synthetic */ ArrayList f$1;
    public /* synthetic */ IBinder f$2;
    public /* synthetic */ Transitions.TransitionFinishCallback f$3;

    public /* synthetic */ FreeformTaskTransitionHandler$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FreeformTaskTransitionHandler freeformTaskTransitionHandler = this.f$0;
                ArrayList arrayList = this.f$1;
                IBinder iBinder = this.f$2;
                Transitions.TransitionFinishCallback transitionFinishCallback = this.f$3;
                ShellExecutor shellExecutor = freeformTaskTransitionHandler.mMainExecutor;
                FreeformTaskTransitionHandler$$ExternalSyntheticLambda1 freeformTaskTransitionHandler$$ExternalSyntheticLambda1 = new FreeformTaskTransitionHandler$$ExternalSyntheticLambda1(1);
                freeformTaskTransitionHandler$$ExternalSyntheticLambda1.f$0 = freeformTaskTransitionHandler;
                freeformTaskTransitionHandler$$ExternalSyntheticLambda1.f$1 = arrayList;
                freeformTaskTransitionHandler$$ExternalSyntheticLambda1.f$2 = iBinder;
                freeformTaskTransitionHandler$$ExternalSyntheticLambda1.f$3 = transitionFinishCallback;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(freeformTaskTransitionHandler$$ExternalSyntheticLambda1);
                break;
            default:
                FreeformTaskTransitionHandler freeformTaskTransitionHandler2 = this.f$0;
                ArrayList arrayList2 = this.f$1;
                IBinder iBinder2 = this.f$2;
                Transitions.TransitionFinishCallback transitionFinishCallback2 = this.f$3;
                if (arrayList2.isEmpty()) {
                    freeformTaskTransitionHandler2.mAnimations.remove(iBinder2);
                    transitionFinishCallback2.onTransitionFinished(null);
                    break;
                }
                break;
        }
    }
}
