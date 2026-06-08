package com.android.systemui.keyguard.ui.binder;

import android.graphics.Matrix;
import android.util.Log;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSurfaceBehindParamsApplier$applyToSurfaceBehind$1$1 implements Runnable {
    public /* synthetic */ RemoteAnimationTarget $target;
    public /* synthetic */ KeyguardSurfaceBehindParamsApplier this$0;

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier = this.this$0;
        if (keyguardSurfaceBehindParamsApplier.surfaceBehind == null) {
            Log.d("KeyguardUnlock", "Attempting to modify params of surface that isn't animating. Ignoring.");
            this.this$0.matrix.set(Matrix.IDENTITY_MATRIX);
            return;
        }
        float f2 = this.$target.screenSpaceBounds.left;
        if (keyguardSurfaceBehindParamsApplier.translateYSpring.mRunning) {
            f = keyguardSurfaceBehindParamsApplier.animatedTranslationY.mValue;
        } else {
            keyguardSurfaceBehindParamsApplier.viewParams.getClass();
            f = 0.0f;
        }
        float f3 = r1.top + f;
        float fClamp = Math.clamp(1.0f - (f / keyguardSurfaceBehindParamsApplier.animatingFromTranslationY), 0.0f, 1.0f);
        float f4 = ((Math.abs(fClamp) <= Float.MAX_VALUE ? fClamp : 1.0f) * 0.050000012f) + 0.95f;
        float f5 = this.this$0.alphaAnimator.isRunning() ? this.this$0.animatedAlpha : this.this$0.viewParams.alpha;
        this.this$0.matrix.setScale(f4, f4, this.$target.screenSpaceBounds.width() / 2.0f, this.$target.screenSpaceBounds.height() * 0.66f);
        this.this$0.matrix.postTranslate(f2, f3);
        View view = this.this$0.keyguardViewController.getViewRootImpl().getView();
        if ((view != null && view.getVisibility() == 0) || !this.$target.leash.isValid()) {
            new SyncRtSurfaceTransactionApplier(this.this$0.keyguardViewController.getViewRootImpl().getView()).scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(this.$target.leash).withMatrix(this.this$0.matrix).withAlpha(f5).withCornerRadius(this.this$0.roundedCornerRadius).build()});
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        RemoteAnimationTarget remoteAnimationTarget = this.$target;
        KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier2 = this.this$0;
        transaction.setMatrix(remoteAnimationTarget.leash, keyguardSurfaceBehindParamsApplier2.matrix, keyguardSurfaceBehindParamsApplier2.tmpFloat);
        transaction.setAlpha(remoteAnimationTarget.leash, f5);
        transaction.setCornerRadius(remoteAnimationTarget.leash, keyguardSurfaceBehindParamsApplier2.roundedCornerRadius);
        transaction.apply();
    }
}
