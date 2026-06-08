package com.android.wm.shell.activityembedding;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ActivityEmbeddingAnimationRunner$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ List f$0;
    public /* synthetic */ ValueAnimator f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        List<ActivityEmbeddingAnimationAdapter> list = this.f$0;
        ValueAnimator valueAnimator2 = this.f$1;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        for (ActivityEmbeddingAnimationAdapter activityEmbeddingAnimationAdapter : list) {
            long currentPlayTime = valueAnimator2.getCurrentPlayTime();
            activityEmbeddingAnimationAdapter.mTransformation.clear();
            Animation animation = activityEmbeddingAnimationAdapter.mAnimation;
            animation.getTransformation(Math.min(currentPlayTime, animation.getDuration()), activityEmbeddingAnimationAdapter.mTransformation);
            activityEmbeddingAnimationAdapter.onAnimationUpdateInner(transaction);
        }
        transaction.apply();
    }
}
