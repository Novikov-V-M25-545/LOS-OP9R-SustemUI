package com.android.wm.shell.shared.bubbles;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DismissView extends FrameLayout {
    public static final String TAG = Reflection.getOrCreateKotlinClass(DismissView.class).getSimpleName();
    public final long DISMISS_SCRIM_FADE_MS;
    public final DismissView$GRADIENT_ALPHA$1 GRADIENT_ALPHA;
    public final PhysicsAnimator animator;
    public final DismissCircleView circle;
    public Config config;
    public GradientDrawable gradientDrawable;
    public boolean isShowing;
    public final PhysicsAnimator.SpringConfig spring;
    public final WindowManager wm;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Config {
        public boolean applyMarginOverNavBarInset;
        public int backgroundResId;
        public int bottomMarginResId;
        public int dismissViewResId;
        public int floatingGradientColorResId;
        public int floatingGradientHeightResId;
        public int iconResId;
        public int iconSizeResId;
        public int targetSizeResId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return this.dismissViewResId == config.dismissViewResId && this.targetSizeResId == config.targetSizeResId && this.iconSizeResId == config.iconSizeResId && this.bottomMarginResId == config.bottomMarginResId && this.floatingGradientHeightResId == config.floatingGradientHeightResId && this.floatingGradientColorResId == config.floatingGradientColorResId && this.backgroundResId == config.backgroundResId && this.iconResId == config.iconResId && this.applyMarginOverNavBarInset == config.applyMarginOverNavBarInset;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.applyMarginOverNavBarInset) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.iconResId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.backgroundResId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.floatingGradientColorResId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.floatingGradientHeightResId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.bottomMarginResId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.iconSizeResId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.targetSizeResId, Integer.hashCode(this.dismissViewResId) * 31, 31), 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            int i = this.dismissViewResId;
            int i2 = this.targetSizeResId;
            int i3 = this.iconSizeResId;
            int i4 = this.bottomMarginResId;
            int i5 = this.floatingGradientHeightResId;
            int i6 = this.floatingGradientColorResId;
            int i7 = this.backgroundResId;
            int i8 = this.iconResId;
            boolean z = this.applyMarginOverNavBarInset;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "Config(dismissViewResId=", ", targetSizeResId=", ", iconSizeResId=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, i3, ", bottomMarginResId=", i4, ", floatingGradientHeightResId=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, i5, ", floatingGradientColorResId=", i6, ", backgroundResId=");
            ViewPager$$ExternalSyntheticOutline0.m(sbM, i7, ", iconResId=", i8, ", applyMarginOverNavBarInset=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z, ")");
        }
    }

    public DismissView(Context context) {
        super(context);
        DismissCircleView dismissCircleView = new DismissCircleView(context);
        this.circle = dismissCircleView;
        this.animator = PhysicsAnimator.Companion.getInstance(dismissCircleView);
        this.spring = new PhysicsAnimator.SpringConfig(200.0f, 0.75f);
        this.DISMISS_SCRIM_FADE_MS = 200L;
        this.wm = (WindowManager) context.getSystemService("window");
        this.GRADIENT_ALPHA = new DismissView$GRADIENT_ALPHA$1("alpha");
        setClipToPadding(false);
        setClipChildren(false);
        setVisibility(4);
        addView(dismissCircleView);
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
            objectAnimatorOfInt.setDuration(this.DISMISS_SCRIM_FADE_MS);
            objectAnimatorOfInt.start();
            PhysicsAnimator physicsAnimator = this.animator;
            physicsAnimator.spring(DynamicAnimation.TRANSLATION_Y, getHeight(), 0.0f, this.spring);
            DismissView$$ExternalSyntheticLambda0 dismissView$$ExternalSyntheticLambda0 = new DismissView$$ExternalSyntheticLambda0();
            dismissView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            physicsAnimator.withEndActions(dismissView$$ExternalSyntheticLambda0);
            physicsAnimator.start();
        }
    }

    public final boolean show() {
        if (!this.isShowing) {
            GradientDrawable gradientDrawable = this.gradientDrawable;
            if (gradientDrawable == null) {
                Log.e(TAG, "The view isn't ready. Should be called after `setup`");
            }
            if (gradientDrawable != null) {
                this.isShowing = true;
                setVisibility(0);
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(gradientDrawable, this.GRADIENT_ALPHA, gradientDrawable.getAlpha(), 255);
                objectAnimatorOfInt.setDuration(this.DISMISS_SCRIM_FADE_MS);
                objectAnimatorOfInt.start();
                this.animator.cancel();
                PhysicsAnimator physicsAnimator = this.animator;
                physicsAnimator.spring(DynamicAnimation.TRANSLATION_Y, 0.0f, 0.0f, this.spring);
                physicsAnimator.start();
                return true;
            }
        }
        return false;
    }

    public final void updatePadding() {
        Config config = this.config;
        if (config == null) {
            Log.e(TAG, "The view isn't ready. Should be called after `setup`");
        }
        if (config == null) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(config.bottomMarginResId);
        if (config.applyMarginOverNavBarInset) {
            setPadding(0, 0, 0, this.wm.getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars()).bottom + dimensionPixelSize);
        } else {
            setPadding(0, 0, 0, dimensionPixelSize);
        }
    }

    public final void updateResources() {
        Config config = this.config;
        if (config == null) {
            Log.e(TAG, "The view isn't ready. Should be called after `setup`");
        }
        if (config == null) {
            return;
        }
        updatePadding();
        getLayoutParams().height = getResources().getDimensionPixelSize(config.floatingGradientHeightResId);
        int dimensionPixelSize = getResources().getDimensionPixelSize(config.targetSizeResId);
        this.circle.getLayoutParams().width = dimensionPixelSize;
        this.circle.getLayoutParams().height = dimensionPixelSize;
        this.circle.requestLayout();
    }
}
