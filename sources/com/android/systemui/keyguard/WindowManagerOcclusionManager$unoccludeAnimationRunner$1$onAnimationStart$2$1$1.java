package com.android.systemui.keyguard;

import android.animation.ValueAnimator;
import android.view.RemoteAnimationTarget;
import android.view.SyncRtSurfaceTransactionApplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationStart$2$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SyncRtSurfaceTransactionApplier $applier;
    public /* synthetic */ RemoteAnimationTarget $target;
    public /* synthetic */ WindowManagerOcclusionManager$unoccludeAnimationRunner$1 this$0;
    public /* synthetic */ WindowManagerOcclusionManager this$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.unoccludeMatrix.setTranslate(0.0f, (1.0f - fFloatValue) * this.$target.screenSpaceBounds.height() * 0.1f);
        this.$applier.scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(this.$target.leash).withAlpha(fFloatValue).withMatrix(this.this$0.unoccludeMatrix).withCornerRadius(this.this$1.windowCornerRadius).build()});
    }
}
