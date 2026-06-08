package com.android.systemui.media.controls.ui.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda11;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda3;
import kotlin.Triple;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class MetadataAnimationHandler extends AnimatorListenerAdapter {
    public Animator enterAnimator;
    public Animator exitAnimator;
    public MediaControlPanel$$ExternalSyntheticLambda3 postEnterUpdate;
    public MediaControlPanel$$ExternalSyntheticLambda11 postExitUpdate;
    public Triple targetData;

    public final boolean isRunning() {
        return this.enterAnimator.isRunning() || this.exitAnimator.isRunning();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (animator == this.exitAnimator) {
            MediaControlPanel$$ExternalSyntheticLambda11 mediaControlPanel$$ExternalSyntheticLambda11 = this.postExitUpdate;
            if (mediaControlPanel$$ExternalSyntheticLambda11 != null) {
                mediaControlPanel$$ExternalSyntheticLambda11.invoke();
            }
            this.postExitUpdate = null;
            this.enterAnimator.start();
        }
        if (animator == this.enterAnimator) {
            if (this.postExitUpdate != null) {
                this.exitAnimator.start();
                return;
            }
            MediaControlPanel$$ExternalSyntheticLambda3 mediaControlPanel$$ExternalSyntheticLambda3 = this.postEnterUpdate;
            if (mediaControlPanel$$ExternalSyntheticLambda3 != null) {
                mediaControlPanel$$ExternalSyntheticLambda3.invoke();
            }
            this.postEnterUpdate = null;
        }
    }
}
