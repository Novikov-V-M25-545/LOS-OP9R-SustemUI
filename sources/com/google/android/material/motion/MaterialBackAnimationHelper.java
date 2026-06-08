package com.google.android.material.motion;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MaterialBackAnimationHelper {
    public final TimeInterpolator progressInterpolator = new PathInterpolator(0.1f, 0.1f, 0.0f, 1.0f);
    public final View view;

    public MaterialBackAnimationHelper(View view) {
        this.view = view;
        Context context = view.getContext();
        MotionUtils.resolveThemeDuration(R.attr.motionDurationMedium2, 300, context);
        MotionUtils.resolveThemeDuration(R.attr.motionDurationShort3, 150, context);
        MotionUtils.resolveThemeDuration(R.attr.motionDurationShort2, 100, context);
    }
}
