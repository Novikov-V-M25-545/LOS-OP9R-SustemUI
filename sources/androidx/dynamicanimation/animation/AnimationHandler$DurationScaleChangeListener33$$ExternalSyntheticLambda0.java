package androidx.dynamicanimation.animation;

import android.animation.ValueAnimator;
import androidx.dynamicanimation.animation.AnimationHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnimationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0 implements ValueAnimator.DurationScaleChangeListener {
    public /* synthetic */ AnimationHandler.FrameCallbackScheduler16 f$0;

    @Override // android.animation.ValueAnimator.DurationScaleChangeListener
    public final void onChanged(float f) {
        ((AnimationHandler) this.f$0.mLooper).mDurationScale = f;
    }
}
