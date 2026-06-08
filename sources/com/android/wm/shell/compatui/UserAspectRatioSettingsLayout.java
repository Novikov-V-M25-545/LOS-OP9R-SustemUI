package com.android.wm.shell.compatui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.animation.view.LaunchableLinearLayout;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class UserAspectRatioSettingsLayout extends LaunchableLinearLayout {
    public static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    public static final Interpolator PATH_INTERPOLATOR = new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);
    public UserAspectRatioSettingsWindowManager mWindowManager;

    public UserAspectRatioSettingsLayout(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        ImageButton imageButton = (ImageButton) findViewById(R.id.user_aspect_ratio_settings_button);
        UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0 userAspectRatioSettingsLayout$$ExternalSyntheticLambda0 = new UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0(0);
        userAspectRatioSettingsLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(userAspectRatioSettingsLayout$$ExternalSyntheticLambda0);
        UserAspectRatioSettingsLayout$$ExternalSyntheticLambda1 userAspectRatioSettingsLayout$$ExternalSyntheticLambda1 = new UserAspectRatioSettingsLayout$$ExternalSyntheticLambda1();
        userAspectRatioSettingsLayout$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnLongClickListener(userAspectRatioSettingsLayout$$ExternalSyntheticLambda1);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.user_aspect_ratio_settings_hint);
        ((TextView) linearLayout.findViewById(R.id.compat_mode_hint_text)).setText(R.string.user_aspect_ratio_settings_button_hint);
        UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0 userAspectRatioSettingsLayout$$ExternalSyntheticLambda02 = new UserAspectRatioSettingsLayout$$ExternalSyntheticLambda0(1);
        userAspectRatioSettingsLayout$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(userAspectRatioSettingsLayout$$ExternalSyntheticLambda02);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager = this.mWindowManager;
        WindowManager.LayoutParams windowLayoutParams = userAspectRatioSettingsWindowManager.getWindowLayoutParams();
        SurfaceControlViewHost surfaceControlViewHost = userAspectRatioSettingsWindowManager.mViewHost;
        if (surfaceControlViewHost == null) {
            return;
        }
        surfaceControlViewHost.relayout(windowLayoutParams);
        userAspectRatioSettingsWindowManager.updateSurfacePosition();
    }

    public final void setViewVisibility(int i, boolean z) {
        final View viewFindViewById = findViewById(i);
        if (viewFindViewById.getVisibility() == (z ? 0 : 8)) {
            return;
        }
        if (!z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(LINEAR_INTERPOLATOR);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.compatui.UserAspectRatioSettingsLayout.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    viewFindViewById.setVisibility(8);
                    UserAspectRatioSettingsLayout.this.mWindowManager.release();
                }
            });
            objectAnimatorOfFloat.start();
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(167L);
        objectAnimatorOfFloat2.setInterpolator(LINEAR_INTERPOLATOR);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewFindViewById, "scaleY", 0.8f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewFindViewById, "scaleX", 0.8f, 1.0f);
        objectAnimatorOfFloat4.setDuration(300L);
        Interpolator interpolator = PATH_INTERPOLATOR;
        objectAnimatorOfFloat4.setInterpolator(interpolator);
        objectAnimatorOfFloat3.setDuration(300L);
        objectAnimatorOfFloat3.setInterpolator(interpolator);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.compatui.UserAspectRatioSettingsLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                viewFindViewById.setVisibility(0);
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.start();
    }

    public UserAspectRatioSettingsLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public UserAspectRatioSettingsLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public UserAspectRatioSettingsLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
