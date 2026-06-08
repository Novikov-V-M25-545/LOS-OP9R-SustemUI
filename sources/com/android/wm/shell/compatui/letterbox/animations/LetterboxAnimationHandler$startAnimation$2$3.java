package com.android.wm.shell.compatui.letterbox.animations;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.compatui.letterbox.LetterboxKey;
import com.android.wm.shell.compatui.letterbox.MixedLetterboxController;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxAnimationHandler$startAnimation$2$3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ MixedLetterboxController $controller;
    public /* synthetic */ TransitionInfo $info;
    public /* synthetic */ LetterboxKey $key;
    public /* synthetic */ Rect $taskBounds;
    public /* synthetic */ SurfaceControl.Transaction $tx;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Rect rect = (Rect) valueAnimator.getAnimatedValue();
        Iterator it = this.$info.getChanges().iterator();
        while (it.hasNext()) {
            this.$tx.setPosition(((TransitionInfo.Change) it.next()).getLeash(), rect.left, rect.top);
        }
        this.$controller.updateLetterboxSurfaceBounds(this.$key, this.$tx, this.$taskBounds, rect);
        this.$tx.apply();
    }
}
