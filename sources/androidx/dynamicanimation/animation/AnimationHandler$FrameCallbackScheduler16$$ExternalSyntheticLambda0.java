package androidx.dynamicanimation.animation;

import android.view.Choreographer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0 implements Choreographer.FrameCallback {
    public /* synthetic */ Runnable f$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f$0.run();
    }
}
