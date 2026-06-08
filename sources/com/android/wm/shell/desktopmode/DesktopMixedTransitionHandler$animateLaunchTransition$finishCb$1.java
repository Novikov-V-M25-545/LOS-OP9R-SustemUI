package com.android.wm.shell.desktopmode;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1 implements Transitions.TransitionFinishCallback {
    public /* synthetic */ Ref$ObjectRef $combinedWct;
    public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$IntRef $subAnimationCount;
    public /* synthetic */ DesktopMixedTransitionHandler this$0;

    public /* synthetic */ DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
    public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
        switch (this.$r8$classId) {
            case 0:
                Ref$IntRef ref$IntRef = this.$subAnimationCount;
                ref$IntRef.element--;
                Ref$ObjectRef ref$ObjectRef = this.$combinedWct;
                WindowContainerTransaction windowContainerTransactionMerge = DesktopMixedTransitionHandler.merge((WindowContainerTransaction) ref$ObjectRef.element, windowContainerTransaction);
                ref$ObjectRef.element = windowContainerTransactionMerge;
                if (ref$IntRef.element <= 0) {
                    this.$finishCallback.onTransitionFinished(windowContainerTransactionMerge);
                    break;
                }
                break;
            case 1:
                Ref$IntRef ref$IntRef2 = this.$subAnimationCount;
                ref$IntRef2.element--;
                Ref$ObjectRef ref$ObjectRef2 = this.$combinedWct;
                WindowContainerTransaction windowContainerTransactionMerge2 = DesktopMixedTransitionHandler.merge((WindowContainerTransaction) ref$ObjectRef2.element, windowContainerTransaction);
                ref$ObjectRef2.element = windowContainerTransactionMerge2;
                if (ref$IntRef2.element <= 0) {
                    this.$finishCallback.onTransitionFinished(windowContainerTransactionMerge2);
                    break;
                }
                break;
            default:
                Ref$IntRef ref$IntRef3 = this.$subAnimationCount;
                ref$IntRef3.element--;
                Ref$ObjectRef ref$ObjectRef3 = this.$combinedWct;
                WindowContainerTransaction windowContainerTransactionMerge3 = DesktopMixedTransitionHandler.merge((WindowContainerTransaction) ref$ObjectRef3.element, windowContainerTransaction);
                ref$ObjectRef3.element = windowContainerTransactionMerge3;
                if (ref$IntRef3.element <= 0) {
                    this.$finishCallback.onTransitionFinished(windowContainerTransactionMerge3);
                    break;
                }
                break;
        }
    }
}
