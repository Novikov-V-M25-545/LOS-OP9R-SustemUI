package androidx.core.animation;

import android.view.Choreographer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimationHandler {
    public static final ThreadLocal sAnimationHandler = new ThreadLocal();
    public ArrayList mAnimationCallbacks;
    public boolean mListDirty;
    public FrameCallbackProvider16 mProvider;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface AnimationFrameCallback {
        boolean doAnimationFrame(long j);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FrameCallbackProvider16 implements Choreographer.FrameCallback {
        public /* synthetic */ AnimationHandler this$0;

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            AnimationHandler animationHandler = this.this$0;
            long j2 = j / 1000000;
            for (int i = 0; i < animationHandler.mAnimationCallbacks.size(); i++) {
                AnimationFrameCallback animationFrameCallback = (AnimationFrameCallback) animationHandler.mAnimationCallbacks.get(i);
                if (animationFrameCallback != null) {
                    animationFrameCallback.doAnimationFrame(j2);
                }
            }
            if (animationHandler.mListDirty) {
                for (int size = animationHandler.mAnimationCallbacks.size() - 1; size >= 0; size--) {
                    if (animationHandler.mAnimationCallbacks.get(size) == null) {
                        animationHandler.mAnimationCallbacks.remove(size);
                    }
                }
                animationHandler.mListDirty = false;
            }
            if (animationHandler.mAnimationCallbacks.size() > 0) {
                FrameCallbackProvider16 frameCallbackProvider16 = animationHandler.mProvider;
                frameCallbackProvider16.getClass();
                Choreographer.getInstance().postFrameCallback(frameCallbackProvider16);
            }
        }
    }

    public static AnimationHandler getInstance() {
        ThreadLocal threadLocal = sAnimationHandler;
        if (threadLocal.get() == null) {
            AnimationHandler animationHandler = new AnimationHandler();
            animationHandler.mAnimationCallbacks = new ArrayList();
            animationHandler.mListDirty = false;
            FrameCallbackProvider16 frameCallbackProvider16 = new FrameCallbackProvider16();
            frameCallbackProvider16.this$0 = animationHandler;
            VarHandle.storeStoreFence();
            animationHandler.mProvider = frameCallbackProvider16;
            VarHandle.storeStoreFence();
            threadLocal.set(animationHandler);
        }
        return (AnimationHandler) threadLocal.get();
    }
}
