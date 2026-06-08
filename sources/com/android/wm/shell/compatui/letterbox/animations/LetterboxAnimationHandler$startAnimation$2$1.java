package com.android.wm.shell.compatui.letterbox.animations;

import android.animation.TimeInterpolator;
import android.view.animation.PathInterpolator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LetterboxAnimationHandler$startAnimation$2$1 implements TimeInterpolator {
    public static final LetterboxAnimationHandler$startAnimation$2$1 INSTANCE = new LetterboxAnimationHandler$startAnimation$2$1();

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return ((PathInterpolator) LetterboxAnimationHandler.ANIMATION_INTERPOLATOR).getInterpolation(f);
    }
}
