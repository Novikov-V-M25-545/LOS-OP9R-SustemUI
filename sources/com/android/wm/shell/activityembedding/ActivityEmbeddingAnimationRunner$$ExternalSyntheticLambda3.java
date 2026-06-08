package com.android.wm.shell.activityembedding;

import android.os.IBinder;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ ActivityEmbeddingAnimationRunner f$0;
    public /* synthetic */ IBinder f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ActivityEmbeddingAnimationRunner activityEmbeddingAnimationRunner = this.f$0;
        Transitions.TransitionFinishCallback transitionFinishCallback = (Transitions.TransitionFinishCallback) activityEmbeddingAnimationRunner.mController.mTransitionCallbacks.remove(this.f$1);
        if (transitionFinishCallback == null) {
            throw new IllegalStateException("No finish callback found");
        }
        transitionFinishCallback.onTransitionFinished(null);
    }
}
