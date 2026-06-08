package com.android.systemui.accessibility.floatingmenu;

import android.animation.ObjectAnimator;
import android.graphics.drawable.GradientDrawable;
import android.util.ArrayMap;
import android.util.Log;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.bubbles.DismissCircleView;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DragToInteractView extends FrameLayout {
    public static final String TAG = Reflection.getOrCreateKotlinClass(DragToInteractView.class).getSimpleName();
    public DragToInteractView$GRADIENT_ALPHA$1 GRADIENT_ALPHA;
    public long INTERACT_SCRIM_FADE_MS;
    public Config config;
    public GradientDrawable gradientDrawable;
    public ArrayMap interactMap;
    public boolean isShowing;
    public PhysicsAnimator.SpringConfig spring;
    public WindowManager wm;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Config {
        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Config);
        }

        public final int hashCode() {
            return Integer.hashCode(R.drawable.pip_ic_close_white) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.drawable.dismiss_circle_background, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(android.R.color.system_neutral1_900, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.dimen.floating_dismiss_gradient_height, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.dimen.floating_dismiss_bottom_margin, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(R.dimen.dismiss_target_x_size, Integer.hashCode(R.dimen.dismiss_circle_size) * 31, 31), 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(R.dimen.dismiss_circle_size, R.dimen.dismiss_target_x_size, "Config(targetSizeResId=", ", iconSizeResId=", ", bottomMarginResId=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, R.dimen.floating_dismiss_bottom_margin, ", floatingGradientHeightResId=", R.dimen.floating_dismiss_gradient_height, ", floatingGradientColorResId=17170472, backgroundResId=");
            return ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m(sbM, R.drawable.dismiss_circle_background, ", iconResId=", R.drawable.pip_ic_close_white, ")");
        }
    }

    public final void addCircle(Config config, int i, int i2, LinearLayout linearLayout) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dismiss_circle_size);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize, 0.0f);
        layoutParams.gravity = 81;
        DismissCircleView dismissCircleView = new DismissCircleView(getContext());
        dismissCircleView.setId(i);
        dismissCircleView.mBackgroundResId = R.drawable.dismiss_circle_background;
        dismissCircleView.mIconSizeResId = R.dimen.dismiss_target_x_size;
        dismissCircleView.setBackground(dismissCircleView.getContext().getDrawable(R.drawable.dismiss_circle_background));
        dismissCircleView.mIconView.setImageDrawable(dismissCircleView.getContext().getDrawable(i2));
        int dimensionPixelSize2 = dismissCircleView.getResources().getDimensionPixelSize(dismissCircleView.mIconSizeResId);
        dismissCircleView.mIconView.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2, 17));
        dismissCircleView.setLayoutParams(layoutParams);
        dismissCircleView.setTranslationY(getResources().getDimensionPixelSize(R.dimen.floating_dismiss_gradient_height));
        this.interactMap.put(Integer.valueOf(dismissCircleView.getId()), new Pair(dismissCircleView, PhysicsAnimator.Companion.getInstance(dismissCircleView)));
        linearLayout.addView(dismissCircleView);
        addSpace(linearLayout);
    }

    public final void addSpace(LinearLayout linearLayout) {
        Space space = new Space(getContext());
        space.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        linearLayout.addView(space);
        linearLayout.setWeightSum(linearLayout.getWeightSum() + 1.0f);
    }

    public final void hide() {
        if (this.isShowing) {
            GradientDrawable gradientDrawable = this.gradientDrawable;
            if (gradientDrawable == null) {
                Log.e(TAG, "The view isn't ready. Should be called after `setup`");
            }
            if (gradientDrawable == null) {
                return;
            }
            this.isShowing = false;
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(gradientDrawable, this.GRADIENT_ALPHA, gradientDrawable.getAlpha(), 0);
            objectAnimatorOfInt.setDuration(this.INTERACT_SCRIM_FADE_MS);
            objectAnimatorOfInt.start();
            Iterator it = this.interactMap.entrySet().iterator();
            while (it.hasNext()) {
                PhysicsAnimator physicsAnimator = (PhysicsAnimator) ((Pair) ((Map.Entry) it.next()).getValue()).getSecond();
                physicsAnimator.spring(DynamicAnimation.TRANSLATION_Y, getHeight(), 0.0f, this.spring);
                DragToInteractView$$ExternalSyntheticLambda0 dragToInteractView$$ExternalSyntheticLambda0 = new DragToInteractView$$ExternalSyntheticLambda0();
                dragToInteractView$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                physicsAnimator.withEndActions(dragToInteractView$$ExternalSyntheticLambda0);
                physicsAnimator.start();
            }
        }
    }

    public final void updatePadding() {
        Config config = this.config;
        if (config == null) {
            Log.e(TAG, "The view isn't ready. Should be called after `setup`");
        }
        if (config == null) {
            return;
        }
        setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.floating_dismiss_bottom_margin) + this.wm.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars()).bottom);
    }
}
