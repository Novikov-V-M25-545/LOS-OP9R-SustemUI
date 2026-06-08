package com.android.systemui.media.controls.ui.controller;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.util.MathUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaHierarchyManager$animator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fLerp;
        this.this$0.updateTargetState();
        float animatedFraction = this.$this_apply.getAnimatedFraction();
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        if (mediaHierarchyManager.isCrossFadeAnimatorRunning) {
            mediaHierarchyManager.animationCrossFadeProgress = MathUtils.lerp(mediaHierarchyManager.animationStartCrossFadeProgress, 1.0f, this.$this_apply.getAnimatedFraction());
            float f = this.this$0.animationCrossFadeProgress;
            float f2 = f < 0.5f ? 0.0f : 1.0f;
            fLerp = f <= 0.5f ? 1.0f - (f / 0.5f) : (f - 0.5f) / 0.5f;
            animatedFraction = f2;
        } else {
            fLerp = MathUtils.lerp(mediaHierarchyManager.animationStartAlpha, 1.0f, this.$this_apply.getAnimatedFraction());
        }
        MediaHierarchyManager mediaHierarchyManager2 = this.this$0;
        MediaHierarchyManager.interpolateBounds(mediaHierarchyManager2.animationStartBounds, mediaHierarchyManager2.targetBounds, animatedFraction, mediaHierarchyManager2.currentBounds);
        MediaHierarchyManager mediaHierarchyManager3 = this.this$0;
        Rect rect = mediaHierarchyManager3.currentClipping;
        if (mediaHierarchyManager3.animationStartClipping.isEmpty()) {
            rect.set(mediaHierarchyManager3.targetClipping);
        } else if (mediaHierarchyManager3.targetClipping.isEmpty()) {
            rect.set(mediaHierarchyManager3.animationStartClipping);
        } else {
            rect.setIntersect(mediaHierarchyManager3.animationStartClipping, mediaHierarchyManager3.targetClipping);
        }
        MediaHierarchyManager mediaHierarchyManager4 = this.this$0;
        MediaHierarchyManager.applyState$default(mediaHierarchyManager4, mediaHierarchyManager4.currentBounds, fLerp, mediaHierarchyManager4.currentClipping, 4);
    }
}
