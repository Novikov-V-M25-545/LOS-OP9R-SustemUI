package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.view.Choreographer;
import androidx.collection.SimpleArrayMap;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationHandler {
    public static final ThreadLocal sAnimatorHandler = new ThreadLocal();
    public final AnimationCallbackDispatcher mCallbackDispatcher;
    public float mDurationScale;
    public FrameCallbackScheduler16 mDurationScaleChangeListener;
    public boolean mListDirty;
    public final AnimationHandler$$ExternalSyntheticLambda0 mRunnable;
    public final FrameCallbackScheduler mScheduler;
    public final SimpleArrayMap mDelayedCallbackStartTime = new SimpleArrayMap(null);
    public final ArrayList mAnimationCallbacks = new ArrayList();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimationCallbackDispatcher {
        public /* synthetic */ AnimationHandler this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FrameCallbackScheduler16 implements FrameCallbackScheduler {
        public Object mChoreographer;
        public Object mLooper;

        @Override // androidx.dynamicanimation.animation.FrameCallbackScheduler
        public boolean isCurrentThread() {
            return Thread.currentThread() == ((Looper) this.mLooper).getThread();
        }

        @Override // androidx.dynamicanimation.animation.FrameCallbackScheduler
        public void postFrameCallback(Runnable runnable) {
            Choreographer choreographer = (Choreographer) this.mChoreographer;
            AnimationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0 animationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0 = new AnimationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0();
            animationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0.f$0 = runnable;
            VarHandle.storeStoreFence();
            choreographer.postFrameCallback(animationHandler$FrameCallbackScheduler16$$ExternalSyntheticLambda0);
        }
    }

    public AnimationHandler(FrameCallbackScheduler frameCallbackScheduler) {
        AnimationCallbackDispatcher animationCallbackDispatcher = new AnimationCallbackDispatcher();
        animationCallbackDispatcher.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallbackDispatcher = animationCallbackDispatcher;
        AnimationHandler$$ExternalSyntheticLambda0 animationHandler$$ExternalSyntheticLambda0 = new AnimationHandler$$ExternalSyntheticLambda0();
        animationHandler$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRunnable = animationHandler$$ExternalSyntheticLambda0;
        this.mListDirty = false;
        this.mDurationScale = 1.0f;
        this.mScheduler = frameCallbackScheduler;
    }
}
